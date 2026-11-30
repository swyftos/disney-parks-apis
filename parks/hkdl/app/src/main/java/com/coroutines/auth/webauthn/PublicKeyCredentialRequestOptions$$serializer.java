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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRequestOptions;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", MMEConstants.EMPTY, "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", MMEConstants.EMPTY, "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = MMEConstants.EMPTY, imports = {}))
public final class PublicKeyCredentialRequestOptions$$serializer implements GeneratedSerializer<PublicKeyCredentialRequestOptions> {
    public static final PublicKeyCredentialRequestOptions$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: г0433г043304330433г, reason: contains not printable characters */
    public static int f6280433043304330433 = 0;

    /* JADX INFO: renamed from: г0433гггг0433, reason: contains not printable characters */
    public static int f62904330433 = 2;

    /* JADX INFO: renamed from: гг0433043304330433г, reason: contains not printable characters */
    public static int f6300433043304330433 = 1;

    /* JADX INFO: renamed from: ггг043304330433г, reason: contains not printable characters */
    public static int f631043304330433 = 48;

    static {
        PublicKeyCredentialRequestOptions$$serializer publicKeyCredentialRequestOptions$$serializer = new PublicKeyCredentialRequestOptions$$serializer();
        INSTANCE = publicKeyCredentialRequestOptions$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions", publicKeyCredentialRequestOptions$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("challenge", false);
        pluginGeneratedSerialDescriptor.addElement("timeout", true);
        int i = f631043304330433;
        if ((i * (m70704330433() + i)) % f62904330433 != 0) {
            f631043304330433 = 91;
            f6280433043304330433 = m7080433();
        }
        pluginGeneratedSerialDescriptor.addElement("rpId", true);
        pluginGeneratedSerialDescriptor.addElement("allowCredentials", true);
        int i2 = f631043304330433;
        if ((i2 * (f6300433043304330433 + i2)) % f62904330433 != 0) {
            f631043304330433 = 3;
            f6280433043304330433 = m7080433();
        }
        pluginGeneratedSerialDescriptor.addElement("userVerification", true);
        pluginGeneratedSerialDescriptor.addElement("inputs", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialRequestOptions$$serializer() {
    }

    /* JADX INFO: renamed from: г04330433043304330433г, reason: contains not printable characters */
    public static int m70504330433043304330433() {
        return 2;
    }

    /* JADX INFO: renamed from: г04330433ггг0433, reason: contains not printable characters */
    public static int m706043304330433() {
        return 0;
    }

    /* JADX INFO: renamed from: гг0433ггг0433, reason: contains not printable characters */
    public static int m70704330433() {
        return 1;
    }

    /* JADX INFO: renamed from: гггггг0433, reason: contains not printable characters */
    public static int m7080433() {
        return 73;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = new KSerializer[6];
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        int i = f631043304330433;
        if (((f6300433043304330433 + i) * i) % m70504330433043304330433() != f6280433043304330433) {
            f631043304330433 = 22;
            f6280433043304330433 = 44;
        }
        kSerializerArr[0] = bytesAsBase64Serializer;
        kSerializerArr[1] = BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE);
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        kSerializerArr[2] = BuiltinSerializersKt.getNullable(stringSerializer);
        kSerializerArr[3] = BuiltinSerializersKt.getNullable(new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE));
        kSerializerArr[4] = BuiltinSerializersKt.getNullable(stringSerializer);
        kSerializerArr[5] = BuiltinSerializersKt.getNullable(JsonObjectSerializer.INSTANCE);
        int i2 = f631043304330433;
        if ((i2 * (f6300433043304330433 + i2)) % f62904330433 != 0) {
            f631043304330433 = m7080433();
            f6280433043304330433 = 2;
        }
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public PublicKeyCredentialRequestOptions deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i2 = 5;
        Object objDecodeNullableSerializableElement6 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, (Object) null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, IntSerializer.INSTANCE, (Object) null);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), (Object) null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, stringSerializer, (Object) null);
            if (((f631043304330433 + m70704330433()) * f631043304330433) % f62904330433 != f6280433043304330433) {
                f631043304330433 = 52;
                f6280433043304330433 = m7080433();
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, JsonObjectSerializer.INSTANCE, (Object) null);
            i = 63;
        } else {
            int i3 = 0;
            boolean z = true;
            Object objDecodeNullableSerializableElement7 = null;
            Object objDecodeNullableSerializableElement8 = null;
            Object objDecodeSerializableElement2 = null;
            Object objDecodeNullableSerializableElement9 = null;
            Object objDecodeNullableSerializableElement10 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case EvaluationDetail.NO_VARIATION /* -1 */:
                        z = false;
                        continue;
                    case InMobileRootLogCallback.f2004420442 /* 0 */:
                        objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement2);
                        i3 |= 1;
                        break;
                    case 1:
                        objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, IntSerializer.INSTANCE, objDecodeNullableSerializableElement9);
                        i3 |= 2;
                        break;
                    case InMobileRootLogCallback.f210442 /* 2 */:
                        StringSerializer stringSerializer2 = StringSerializer.INSTANCE;
                        int i4 = f631043304330433;
                        if ((i4 * (i4 + f6300433043304330433)) % f62904330433 != 0) {
                            f631043304330433 = 63;
                            f6280433043304330433 = 95;
                        }
                        objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, stringSerializer2, objDecodeNullableSerializableElement6);
                        i3 |= 4;
                        break;
                    case 3:
                        objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, new ArrayListSerializer(PublicKeyCredentialDescriptor$$serializer.INSTANCE), objDecodeNullableSerializableElement10);
                        i3 |= 8;
                        break;
                    case 4:
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, objDecodeNullableSerializableElement8);
                        i3 |= 16;
                        continue;
                    case 5:
                        objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, i2, JsonObjectSerializer.INSTANCE, objDecodeNullableSerializableElement7);
                        i3 |= 32;
                        continue;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 5;
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement7;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement6;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement8;
            objDecodeSerializableElement = objDecodeSerializableElement2;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement9;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement10;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialRequestOptions(i, (byte[]) objDecodeSerializableElement, (Integer) objDecodeNullableSerializableElement4, (String) objDecodeNullableSerializableElement2, (List) objDecodeNullableSerializableElement5, (String) objDecodeNullableSerializableElement3, (JsonObject) objDecodeNullableSerializableElement, (SerializationConstructorMarker) null);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int iM7080433 = m7080433();
        int i = f6300433043304330433;
        int i2 = iM7080433 + i;
        int i3 = f631043304330433;
        if ((i3 * (i + i3)) % f62904330433 != 0) {
            f631043304330433 = m7080433();
            f6280433043304330433 = m7080433();
        }
        if ((iM7080433 * i2) % f62904330433 != 0) {
            f631043304330433 = m7080433();
            f6280433043304330433 = 78;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, PublicKeyCredentialRequestOptions value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        int i = f631043304330433;
        int iM70504330433043304330433 = ((f6300433043304330433 + i) * i) % m70504330433043304330433();
        int i2 = f6280433043304330433;
        if (iM70504330433043304330433 != i2) {
            int i3 = f631043304330433;
            if (((f6300433043304330433 + i3) * i3) % f62904330433 != i2) {
                f631043304330433 = m7080433();
                f6280433043304330433 = 65;
            }
            f631043304330433 = m7080433();
            f6280433043304330433 = m7080433();
        }
        PublicKeyCredentialRequestOptions.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f631043304330433;
        if (((f6300433043304330433 + i) * i) % m70504330433043304330433() != f6280433043304330433) {
            f631043304330433 = m7080433();
            f6280433043304330433 = m7080433();
            int iM7080433 = m7080433();
            if ((iM7080433 * (f6300433043304330433 + iM7080433)) % f62904330433 != 0) {
                f631043304330433 = 17;
                f6280433043304330433 = m7080433();
            }
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m709deserialize(Decoder decoder) throws UnknownFieldException {
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptionsDeserialize = deserialize(decoder);
        int i = f631043304330433;
        if (((f6300433043304330433 + i) * i) % f62904330433 != f6280433043304330433) {
            if (((i + m70704330433()) * f631043304330433) % f62904330433 != m706043304330433()) {
                f631043304330433 = 91;
                f6280433043304330433 = m7080433();
            }
            f631043304330433 = 73;
            f6280433043304330433 = m7080433();
        }
        return publicKeyCredentialRequestOptionsDeserialize;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f631043304330433;
        int i2 = f6300433043304330433 + i;
        if (((m70704330433() + i) * i) % f62904330433 != 0) {
            f631043304330433 = m7080433();
            f6280433043304330433 = m7080433();
        }
        if ((i2 * i) % f62904330433 != f6280433043304330433) {
            f631043304330433 = 47;
            f6280433043304330433 = m7080433();
        }
        serialize(encoder, (PublicKeyCredentialRequestOptions) obj);
    }
}
