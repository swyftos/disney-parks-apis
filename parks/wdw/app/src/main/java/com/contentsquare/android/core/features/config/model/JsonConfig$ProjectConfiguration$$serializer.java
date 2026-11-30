package com.contentsquare.android.core.features.config.model;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/contentsquare/android/core/features/config/model/JsonConfig.ProjectConfiguration.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "a", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lkotlinx/serialization/encoding/Encoder;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
public final class JsonConfig$ProjectConfiguration$$serializer implements GeneratedSerializer<JsonConfig.ProjectConfiguration> {

    @NotNull
    public static final JsonConfig$ProjectConfiguration$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        JsonConfig$ProjectConfiguration$$serializer jsonConfig$ProjectConfiguration$$serializer = new JsonConfig$ProjectConfiguration$$serializer();
        INSTANCE = jsonConfig$ProjectConfiguration$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.contentsquare.android.core.features.config.model.JsonConfig.ProjectConfiguration", jsonConfig$ProjectConfiguration$$serializer, 20);
        pluginGeneratedSerialDescriptor.addElement("enabled", false);
        pluginGeneratedSerialDescriptor.addElement("endpoint", false);
        pluginGeneratedSerialDescriptor.addElement("sample", false);
        pluginGeneratedSerialDescriptor.addElement("bucket", false);
        pluginGeneratedSerialDescriptor.addElement("crash_handler", false);
        pluginGeneratedSerialDescriptor.addElement("session_timeout", false);
        pluginGeneratedSerialDescriptor.addElement("opt_out_by_default", false);
        pluginGeneratedSerialDescriptor.addElement("client_mode", false);
        pluginGeneratedSerialDescriptor.addElement("in_app_config", true);
        pluginGeneratedSerialDescriptor.addElement("session_replay", true);
        pluginGeneratedSerialDescriptor.addElement("feature_flags", true);
        pluginGeneratedSerialDescriptor.addElement("encryption_public_key_id", true);
        pluginGeneratedSerialDescriptor.addElement("encryption_public_key", true);
        pluginGeneratedSerialDescriptor.addElement("api_errors", true);
        pluginGeneratedSerialDescriptor.addElement("api_errors_troubleshooting_v2", true);
        pluginGeneratedSerialDescriptor.addElement("webview", true);
        pluginGeneratedSerialDescriptor.addElement("static_resource_manager", true);
        pluginGeneratedSerialDescriptor.addElement("voc", true);
        pluginGeneratedSerialDescriptor.addElement("csProjectId", true);
        pluginGeneratedSerialDescriptor.addElement("optOutByDefault", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private JsonConfig$ProjectConfiguration$$serializer() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonConfig.ProjectConfiguration deserialize(Decoder decoder) throws UnknownFieldException {
        float fDecodeFloatElement;
        Object objDecodeSerializableElement;
        Object objDecodeSerializableElement2;
        Object objDecodeNullableSerializableElement;
        boolean z;
        String str;
        Object objDecodeSerializableElement3;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeSerializableElement4;
        Object objDecodeSerializableElement5;
        Object objDecodeNullableSerializableElement3;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeSerializableElement6;
        Object objDecodeSerializableElement7;
        int i3;
        boolean zDecodeBooleanElement;
        int iDecodeIntElement;
        boolean zDecodeBooleanElement2;
        int i4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        DeserializationStrategy[] deserializationStrategyArr = JsonConfig.ProjectConfiguration.u;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
            float fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 2);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 3);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 4);
            int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 6);
            objDecodeSerializableElement7 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 7, JsonConfig$ClientMode$$serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 8, JsonConfig$InAppConfig$$serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 9, JsonConfig$SessionReplay$$serializer.INSTANCE, (Object) null);
            Object objDecodeSerializableElement8 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 10, deserializationStrategyArr[10], (Object) null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 11, IntSerializer.INSTANCE, (Object) null);
            Object objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 12, StringSerializer.INSTANCE, (Object) null);
            Object objDecodeSerializableElement9 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 13, JsonConfig$ApiErrors$$serializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 14, JsonConfig$ApiErrorsV2$$serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 15, JsonConfig$WebView$$serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 16, JsonConfig$StaticResourceManager$$serializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, JsonConfig$VoiceOfCustomer$$serializer.INSTANCE, (Object) null);
            i3 = iDecodeIntElement2;
            z = zDecodeBooleanElement4;
            fDecodeFloatElement = fDecodeFloatElement2;
            str = strDecodeStringElement;
            i = iDecodeIntElement3;
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 18);
            z2 = zDecodeBooleanElement5;
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 19);
            objDecodeSerializableElement2 = objDecodeSerializableElement9;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement5;
            objDecodeSerializableElement = objDecodeSerializableElement8;
            z3 = zDecodeBooleanElement3;
            i2 = 1048575;
        } else {
            fDecodeFloatElement = 0.0f;
            int i5 = 10;
            boolean z4 = true;
            boolean z10 = false;
            boolean zDecodeBooleanElement6 = false;
            int iDecodeIntElement4 = 0;
            int iDecodeIntElement5 = 0;
            boolean zDecodeBooleanElement7 = false;
            boolean zDecodeBooleanElement8 = false;
            int i10 = 0;
            objDecodeSerializableElement = null;
            Object objDecodeNullableSerializableElement6 = null;
            Object objDecodeSerializableElement10 = null;
            Object objDecodeSerializableElement11 = null;
            Object objDecodeNullableSerializableElement7 = null;
            Object objDecodeSerializableElement12 = null;
            Object objDecodeSerializableElement13 = null;
            Object objDecodeNullableSerializableElement8 = null;
            objDecodeSerializableElement2 = null;
            objDecodeNullableSerializableElement = null;
            String strDecodeStringElement2 = null;
            int iDecodeIntElement6 = 0;
            Object objDecodeSerializableElement14 = null;
            while (z4) {
                DeserializationStrategy[] deserializationStrategyArr2 = deserializationStrategyArr;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 0:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
                        i4 = 1;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 1:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                        zDecodeBooleanElement2 = z10;
                        i4 = 2;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 2:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 2);
                        zDecodeBooleanElement2 = z10;
                        i4 = 4;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 3:
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 3);
                        zDecodeBooleanElement2 = z10;
                        i4 = 8;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 4:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 4);
                        zDecodeBooleanElement2 = z10;
                        i4 = 16;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 5:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                        zDecodeBooleanElement2 = z10;
                        i4 = 32;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 6:
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 6);
                        zDecodeBooleanElement2 = z10;
                        i4 = 64;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 7:
                        zDecodeBooleanElement2 = z10;
                        i4 = 128;
                        objDecodeSerializableElement14 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 7, JsonConfig$ClientMode$$serializer.INSTANCE, objDecodeSerializableElement14);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 8:
                        zDecodeBooleanElement2 = z10;
                        i4 = 256;
                        objDecodeSerializableElement12 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 8, JsonConfig$InAppConfig$$serializer.INSTANCE, objDecodeSerializableElement12);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 9:
                        zDecodeBooleanElement2 = z10;
                        i4 = 512;
                        objDecodeSerializableElement11 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 9, JsonConfig$SessionReplay$$serializer.INSTANCE, objDecodeSerializableElement11);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 10:
                        zDecodeBooleanElement2 = z10;
                        i4 = 1024;
                        objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, i5, deserializationStrategyArr2[i5], objDecodeSerializableElement);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 11:
                        zDecodeBooleanElement2 = z10;
                        i4 = 2048;
                        objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 11, IntSerializer.INSTANCE, objDecodeNullableSerializableElement6);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 12:
                        zDecodeBooleanElement2 = z10;
                        i4 = 4096;
                        objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 12, StringSerializer.INSTANCE, objDecodeNullableSerializableElement);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 13:
                        zDecodeBooleanElement2 = z10;
                        i4 = 8192;
                        objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 13, JsonConfig$ApiErrors$$serializer.INSTANCE, objDecodeSerializableElement2);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 14:
                        zDecodeBooleanElement2 = z10;
                        i4 = 16384;
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 14, JsonConfig$ApiErrorsV2$$serializer.INSTANCE, objDecodeNullableSerializableElement8);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 15:
                        zDecodeBooleanElement2 = z10;
                        i4 = 32768;
                        objDecodeSerializableElement10 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 15, JsonConfig$WebView$$serializer.INSTANCE, objDecodeSerializableElement10);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 16:
                        zDecodeBooleanElement2 = z10;
                        i4 = 65536;
                        objDecodeSerializableElement13 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 16, JsonConfig$StaticResourceManager$$serializer.INSTANCE, objDecodeSerializableElement13);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 17:
                        zDecodeBooleanElement2 = z10;
                        i4 = 131072;
                        objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, JsonConfig$VoiceOfCustomer$$serializer.INSTANCE, objDecodeNullableSerializableElement7);
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 18:
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 18);
                        i4 = 262144;
                        zDecodeBooleanElement2 = z10;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    case 19:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 19);
                        i4 = 524288;
                        zDecodeBooleanElement2 = z10;
                        i10 |= i4;
                        z10 = zDecodeBooleanElement2;
                        deserializationStrategyArr = deserializationStrategyArr2;
                        i5 = 10;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str2 = strDecodeStringElement2;
            z = zDecodeBooleanElement6;
            str = str2;
            objDecodeSerializableElement3 = objDecodeSerializableElement10;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement7;
            objDecodeSerializableElement4 = objDecodeSerializableElement12;
            objDecodeSerializableElement5 = objDecodeSerializableElement13;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement8;
            i = iDecodeIntElement4;
            z2 = zDecodeBooleanElement7;
            i2 = i10;
            z3 = z10;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement6;
            objDecodeSerializableElement6 = objDecodeSerializableElement11;
            objDecodeSerializableElement7 = objDecodeSerializableElement14;
            i3 = iDecodeIntElement6;
            zDecodeBooleanElement = zDecodeBooleanElement8;
            iDecodeIntElement = iDecodeIntElement5;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new JsonConfig.ProjectConfiguration(i2, z3, str, fDecodeFloatElement, i3, z, i, z2, (JsonConfig.ClientMode) objDecodeSerializableElement7, (JsonConfig.InAppConfig) objDecodeSerializableElement4, (JsonConfig.SessionReplay) objDecodeSerializableElement6, (List) objDecodeSerializableElement, (Integer) objDecodeNullableSerializableElement4, (String) objDecodeNullableSerializableElement, (JsonConfig.ApiErrors) objDecodeSerializableElement2, (JsonConfig.ApiErrorsV2) objDecodeNullableSerializableElement3, (JsonConfig.WebView) objDecodeSerializableElement3, (JsonConfig.StaticResourceManager) objDecodeSerializableElement5, (JsonConfig.VoiceOfCustomer) objDecodeNullableSerializableElement2, iDecodeIntElement, zDecodeBooleanElement, null);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, JsonConfig.ProjectConfiguration value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        JsonConfig.ProjectConfiguration.u(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = JsonConfig.ProjectConfiguration.u;
        KSerializer<?> kSerializer = StringSerializer.INSTANCE;
        KSerializer<?> kSerializer2 = IntSerializer.INSTANCE;
        KSerializer<?> kSerializer3 = kSerializerArr[10];
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(kSerializer2);
        KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(kSerializer);
        KSerializer<?> nullable3 = BuiltinSerializersKt.getNullable(JsonConfig$ApiErrorsV2$$serializer.INSTANCE);
        KSerializer<?> nullable4 = BuiltinSerializersKt.getNullable(JsonConfig$VoiceOfCustomer$$serializer.INSTANCE);
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        return new KSerializer[]{booleanSerializer, kSerializer, FloatSerializer.INSTANCE, kSerializer2, booleanSerializer, kSerializer2, booleanSerializer, JsonConfig$ClientMode$$serializer.INSTANCE, JsonConfig$InAppConfig$$serializer.INSTANCE, JsonConfig$SessionReplay$$serializer.INSTANCE, kSerializer3, nullable, nullable2, JsonConfig$ApiErrors$$serializer.INSTANCE, nullable3, JsonConfig$WebView$$serializer.INSTANCE, JsonConfig$StaticResourceManager$$serializer.INSTANCE, nullable4, kSerializer2, booleanSerializer};
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
