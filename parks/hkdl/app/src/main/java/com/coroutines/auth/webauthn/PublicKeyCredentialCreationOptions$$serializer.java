package com.coroutines.auth.webauthn;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.coroutines.auth.api.BytesAsBase64Serializer;
import com.launchdarkly.sdk.EvaluationDetail;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialCreationOptions;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", MMEConstants.EMPTY, "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", MMEConstants.EMPTY, "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
public final class PublicKeyCredentialCreationOptions$$serializer implements GeneratedSerializer<PublicKeyCredentialCreationOptions> {
    public static final PublicKeyCredentialCreationOptions$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: в0432в0432вв0432, reason: contains not printable characters */
    public static int f570043204320432 = 1;

    /* JADX INFO: renamed from: в0432вв0432в0432, reason: contains not printable characters */
    public static int f571043204320432 = 0;

    /* JADX INFO: renamed from: ввв0432вв0432, reason: contains not printable characters */
    public static int f57204320432 = 72;

    /* JADX INFO: renamed from: вввв0432в0432, reason: contains not printable characters */
    public static int f57304320432 = 2;

    static {
        PublicKeyCredentialCreationOptions$$serializer publicKeyCredentialCreationOptions$$serializer = new PublicKeyCredentialCreationOptions$$serializer();
        INSTANCE = publicKeyCredentialCreationOptions$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialCreationOptions", publicKeyCredentialCreationOptions$$serializer, 9);
        if (((f57204320432 + m641043204320432()) * f57204320432) % f57304320432 != m6390432043204320432()) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = m6380432043204320432();
        }
        pluginGeneratedSerialDescriptor.addElement("rp", false);
        pluginGeneratedSerialDescriptor.addElement("user", false);
        pluginGeneratedSerialDescriptor.addElement("challenge", false);
        pluginGeneratedSerialDescriptor.addElement("pubKeyCredParams", false);
        pluginGeneratedSerialDescriptor.addElement("timeout", true);
        int i = f57204320432;
        if ((i * (f570043204320432 + i)) % m640043204320432() != 0) {
            f57204320432 = 52;
            f571043204320432 = m6380432043204320432();
        }
        pluginGeneratedSerialDescriptor.addElement("excludeCredentials", true);
        pluginGeneratedSerialDescriptor.addElement("authenticatorSelection", true);
        pluginGeneratedSerialDescriptor.addElement("attestation", true);
        pluginGeneratedSerialDescriptor.addElement("extensions", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialCreationOptions$$serializer() {
    }

    /* JADX INFO: renamed from: в043204320432вв0432, reason: contains not printable characters */
    public static int m6380432043204320432() {
        return 53;
    }

    /* JADX INFO: renamed from: в04320432в0432в0432, reason: contains not printable characters */
    public static int m6390432043204320432() {
        return 0;
    }

    /* JADX INFO: renamed from: вв04320432вв0432, reason: contains not printable characters */
    public static int m640043204320432() {
        return 2;
    }

    /* JADX INFO: renamed from: вв0432в0432в0432, reason: contains not printable characters */
    public static int m641043204320432() {
        return 1;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?> arrayListSerializer = new ArrayListSerializer<>(PublicKeyCredentialParameters$$serializer.INSTANCE);
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE);
        int i = f57204320432;
        if ((i * (f570043204320432 + i)) % f57304320432 != 0) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = m6380432043204320432();
        }
        ArrayListSerializer arrayListSerializer2 = new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE);
        int i2 = f57204320432;
        if ((i2 * (m641043204320432() + i2)) % f57304320432 != 0) {
            f57204320432 = 54;
            f571043204320432 = 97;
        }
        return new KSerializer[]{PublicKeyCredentialRpEntity$$serializer.INSTANCE, PublicKeyCredentialUserEntity$$serializer.INSTANCE, BytesAsBase64Serializer.INSTANCE, arrayListSerializer, nullable, BuiltinSerializersKt.getNullable(arrayListSerializer2), BuiltinSerializersKt.getNullable(AuthenticatorSelectionCriteria$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(JsonObjectSerializer.INSTANCE)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public PublicKeyCredentialCreationOptions deserialize(Decoder decoder) throws UnknownFieldException {
        int i;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object objDecodeSerializableElement2;
        Object objDecodeSerializableElement3;
        Object objDecodeSerializableElement4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i2 = 7;
        Object objDecodeSerializableElement5 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            int i3 = f57204320432;
            if ((i3 * (f570043204320432 + i3)) % f57304320432 != 0) {
                f57204320432 = m6380432043204320432();
                f571043204320432 = m6380432043204320432();
            }
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, PublicKeyCredentialRpEntity$$serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialUserEntity$$serializer.INSTANCE, (Object) null);
            int i4 = f57204320432;
            if (((f570043204320432 + i4) * i4) % f57304320432 != f571043204320432) {
                f57204320432 = m6380432043204320432();
                f571043204320432 = 51;
            }
            objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, BytesAsBase64Serializer.INSTANCE, (Object) null);
            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, new ArrayListSerializer(PublicKeyCredentialParameters$$serializer.INSTANCE), (Object) null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, LongSerializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), (Object) null);
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, AuthenticatorSelectionCriteria$$serializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, StringSerializer.INSTANCE, (Object) null);
            JsonObjectSerializer jsonObjectSerializer = JsonObjectSerializer.INSTANCE;
            int i5 = f57204320432;
            if (((f570043204320432 + i5) * i5) % f57304320432 != f571043204320432) {
                f57204320432 = 64;
                f571043204320432 = m6380432043204320432();
            }
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, jsonObjectSerializer, (Object) null);
            i = 511;
        } else {
            boolean z = true;
            int i6 = 0;
            Object objDecodeNullableSerializableElement6 = null;
            Object objDecodeNullableSerializableElement7 = null;
            Object objDecodeNullableSerializableElement8 = null;
            Object objDecodeNullableSerializableElement9 = null;
            Object objDecodeNullableSerializableElement10 = null;
            Object objDecodeSerializableElement6 = null;
            Object objDecodeSerializableElement7 = null;
            Object objDecodeSerializableElement8 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case EvaluationDetail.NO_VARIATION /* -1 */:
                        z = false;
                        break;
                    case InMobileRootLogCallback.f2004420442 /* 0 */:
                        objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, PublicKeyCredentialRpEntity$$serializer.INSTANCE, objDecodeSerializableElement5);
                        i6 |= 1;
                        break;
                    case 1:
                        objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialUserEntity$$serializer.INSTANCE, objDecodeSerializableElement6);
                        i6 |= 2;
                        break;
                    case InMobileRootLogCallback.f210442 /* 2 */:
                        objDecodeSerializableElement8 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement8);
                        i6 |= 4;
                        break;
                    case 3:
                        objDecodeSerializableElement7 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 3, new ArrayListSerializer(PublicKeyCredentialParameters$$serializer.INSTANCE), objDecodeSerializableElement7);
                        i6 |= 8;
                        break;
                    case 4:
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, LongSerializer.INSTANCE, objDecodeNullableSerializableElement8);
                        i6 |= 16;
                        break;
                    case 5:
                        objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), objDecodeNullableSerializableElement6);
                        i6 |= 32;
                        i2 = 7;
                        continue;
                    case 6:
                        objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, AuthenticatorSelectionCriteria$$serializer.INSTANCE, objDecodeNullableSerializableElement10);
                        i6 |= 64;
                        break;
                    case 7:
                        objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, i2, StringSerializer.INSTANCE, objDecodeNullableSerializableElement7);
                        i6 |= 128;
                        break;
                    case 8:
                        objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, JsonObjectSerializer.INSTANCE, objDecodeNullableSerializableElement9);
                        i6 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 7;
            }
            Object obj = objDecodeSerializableElement5;
            i = i6;
            objDecodeSerializableElement = obj;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement6;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement7;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement8;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement9;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement10;
            objDecodeSerializableElement2 = objDecodeSerializableElement6;
            objDecodeSerializableElement3 = objDecodeSerializableElement7;
            objDecodeSerializableElement4 = objDecodeSerializableElement8;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialCreationOptions(i, (PublicKeyCredentialRpEntity) objDecodeSerializableElement, (PublicKeyCredentialUserEntity) objDecodeSerializableElement2, (byte[]) objDecodeSerializableElement4, (List) objDecodeSerializableElement3, (Long) objDecodeNullableSerializableElement3, (List) objDecodeNullableSerializableElement, (AuthenticatorSelectionCriteria) objDecodeNullableSerializableElement5, (String) objDecodeNullableSerializableElement2, (JsonObject) objDecodeNullableSerializableElement4, (SerializationConstructorMarker) null);
    }

    public SerialDescriptor getDescriptor() {
        int i = f57204320432;
        if (((f570043204320432 + i) * i) % f57304320432 != f571043204320432) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = 95;
        }
        if (((f57204320432 + m641043204320432()) * f57204320432) % f57304320432 != f571043204320432) {
            f57204320432 = 62;
            f571043204320432 = m6380432043204320432();
        }
        return descriptor;
    }

    public void serialize(Encoder encoder, PublicKeyCredentialCreationOptions value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int i = f57204320432;
        if (((f570043204320432 + i) * i) % f57304320432 != f571043204320432) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = 10;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        if (((m6380432043204320432() + m641043204320432()) * m6380432043204320432()) % f57304320432 != f571043204320432) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = m6380432043204320432();
        }
        PublicKeyCredentialCreationOptions.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f57204320432;
        if ((i * (f570043204320432 + i)) % m640043204320432() != 0) {
            f57204320432 = 41;
            int iM6380432043204320432 = m6380432043204320432();
            f570043204320432 = iM6380432043204320432;
            int i2 = f57204320432;
            if ((i2 * (iM6380432043204320432 + i2)) % f57304320432 != 0) {
                f57204320432 = 65;
                f570043204320432 = 32;
            }
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m642deserialize(Decoder decoder) throws UnknownFieldException {
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsDeserialize = deserialize(decoder);
        if (((f57204320432 + m641043204320432()) * f57204320432) % m640043204320432() != f571043204320432) {
            int i = f57204320432;
            if ((i * (m641043204320432() + i)) % f57304320432 != 0) {
                f57204320432 = m6380432043204320432();
                f571043204320432 = 74;
            }
            f57204320432 = 50;
            f571043204320432 = 2;
        }
        return publicKeyCredentialCreationOptionsDeserialize;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f57204320432;
        if ((i * (m641043204320432() + i)) % f57304320432 != 0) {
            f57204320432 = 26;
            f571043204320432 = m6380432043204320432();
        }
        if (((m6380432043204320432() + f570043204320432) * m6380432043204320432()) % f57304320432 != f571043204320432) {
            f57204320432 = m6380432043204320432();
            f571043204320432 = m6380432043204320432();
        }
        serialize(encoder, (PublicKeyCredentialCreationOptions) obj);
    }
}
