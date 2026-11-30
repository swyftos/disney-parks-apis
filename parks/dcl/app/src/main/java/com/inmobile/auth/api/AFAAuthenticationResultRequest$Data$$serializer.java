package com.inmobile.auth.api;

import com.inmobile.auth.webauthn.PublicKeyCredentialForAssertion;
import com.inmobile.auth.webauthn.PublicKeyCredentialForAssertion$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationResultRequest.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationResultRequest$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationResultRequest$Data$$serializer implements GeneratedSerializer<AFAAuthenticationResultRequest.Data> {
    public static final AFAAuthenticationResultRequest$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Я042F042F042FЯЯ042F, reason: contains not printable characters */
    public static int f415042F042F042F042F = 6;

    /* JADX INFO: renamed from: Я042FЯЯ042FЯ042F, reason: contains not printable characters */
    public static int f416042F042F042F = 1;

    /* JADX INFO: renamed from: ЯЯ042FЯ042FЯ042F, reason: contains not printable characters */
    public static int f417042F042F042F = 2;

    /* JADX INFO: renamed from: ЯЯЯЯ042FЯ042F, reason: contains not printable characters */
    public static int f418042F042F;

    static {
        AFAAuthenticationResultRequest$Data$$serializer aFAAuthenticationResultRequest$Data$$serializer = new AFAAuthenticationResultRequest$Data$$serializer();
        INSTANCE = aFAAuthenticationResultRequest$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFAAuthenticationResultRequest.Data", aFAAuthenticationResultRequest$Data$$serializer, 3);
        if (((m5312042F042F042F042F() + f416042F042F042F) * m5312042F042F042F042F()) % f417042F042F042F != f418042F042F) {
            f415042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = m5312042F042F042F042F();
            int i = f415042F042F042F042F;
            if ((i * (f416042F042F042F + i)) % f417042F042F042F != 0) {
                f415042F042F042F042F = 30;
                f418042F042F = m5312042F042F042F042F();
            }
        }
        pluginGeneratedSerialDescriptor.addElement("afaToken", false);
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        pluginGeneratedSerialDescriptor.addElement("getCredResult", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationResultRequest$Data$$serializer() {
    }

    /* JADX INFO: renamed from: Я042F042FЯ042FЯ042F, reason: contains not printable characters */
    public static int m5312042F042F042F042F() {
        return 83;
    }

    /* JADX INFO: renamed from: Я042FЯ042F042FЯ042F, reason: contains not printable characters */
    public static int m5313042F042F042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: ЯЯЯ042F042FЯ042F, reason: contains not printable characters */
    public static int m5314042F042F042F() {
        return 0;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        int i = f415042F042F042F042F;
        if (((f416042F042F042F + i) * i) % f417042F042F042F != f418042F042F) {
            f415042F042F042F042F = m5312042F042F042F042F();
            int iM5312042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = iM5312042F042F042F042F;
            int i2 = f415042F042F042F042F;
            if (((f416042F042F042F + i2) * i2) % f417042F042F042F != iM5312042F042F042F042F) {
                f415042F042F042F042F = 14;
                f418042F042F = m5312042F042F042F042F();
            }
        }
        return new KSerializer[]{StringSerializer.INSTANCE, BytesAsBase64Serializer.INSTANCE, PublicKeyCredentialForAssertion$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFAAuthenticationResultRequest.Data deserialize(Decoder decoder) {
        int i;
        Object objDecodeSerializableElement;
        Object objDecodeSerializableElement2;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            int i2 = f415042F042F042F042F;
            i = 7;
            if (((f416042F042F042F + i2) * i2) % f417042F042F042F != f418042F042F) {
                f415042F042F042F042F = 7;
                f418042F042F = 35;
            }
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, null);
            int i3 = f415042F042F042F042F;
            if ((i3 * (f416042F042F042F + i3)) % f417042F042F042F != 0) {
                f415042F042F042F042F = 59;
                f418042F042F = m5312042F042F042F042F();
            }
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, PublicKeyCredentialForAssertion$$serializer.INSTANCE, null);
            str = strDecodeStringElement;
        } else {
            boolean z = true;
            i = 0;
            Object objDecodeSerializableElement4 = null;
            String strDecodeStringElement2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement3);
                    i |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, PublicKeyCredentialForAssertion$$serializer.INSTANCE, objDecodeSerializableElement4);
                    i |= 4;
                }
            }
            objDecodeSerializableElement = objDecodeSerializableElement4;
            objDecodeSerializableElement2 = objDecodeSerializableElement3;
            str = strDecodeStringElement2;
        }
        int i4 = i;
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationResultRequest.Data(i4, str, (byte[]) objDecodeSerializableElement2, (PublicKeyCredentialForAssertion) objDecodeSerializableElement, null);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i = f415042F042F042F042F;
        if (((f416042F042F042F + i) * i) % f417042F042F042F != f418042F042F) {
            f415042F042F042F042F = 30;
            f418042F042F = 40;
            if (((m5312042F042F042F042F() + f416042F042F042F) * m5312042F042F042F042F()) % m5313042F042F042F042F() != f418042F042F) {
                f415042F042F042F042F = 90;
                f418042F042F = m5312042F042F042F042F();
            }
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f415042F042F042F042F;
        if (((f416042F042F042F + i) * i) % f417042F042F042F != m5314042F042F042F()) {
            f415042F042F042F042F = 99;
            f418042F042F = 23;
        }
        int i2 = f415042F042F042F042F;
        if ((i2 * (f416042F042F042F + i2)) % f417042F042F042F != 0) {
            f415042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = 54;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAAuthenticationResultRequest.Data value) {
        int i = f415042F042F042F042F;
        if ((i * (f416042F042F042F + i)) % f417042F042F042F != 0) {
            f415042F042F042F042F = 89;
            f418042F042F = 96;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        if (((m5312042F042F042F042F() + f416042F042F042F) * m5312042F042F042F042F()) % m5313042F042F042F042F() != f418042F042F) {
            f415042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = m5312042F042F042F042F();
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAAuthenticationResultRequest.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f415042F042F042F042F;
        if ((i * (f416042F042F042F + i)) % f417042F042F042F != 0) {
            f415042F042F042F042F = 46;
            f418042F042F = m5312042F042F042F042F();
        }
        serialize(encoder, (AFAAuthenticationResultRequest.Data) obj);
        int i2 = f415042F042F042F042F;
        if (((f416042F042F042F + i2) * i2) % f417042F042F042F != f418042F042F) {
            f415042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = m5312042F042F042F042F();
        }
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f415042F042F042F042F;
        if (((f416042F042F042F + i) * i) % f417042F042F042F != f418042F042F) {
            f415042F042F042F042F = m5312042F042F042F042F();
            int iM5312042F042F042F042F = m5312042F042F042F042F();
            f418042F042F = iM5312042F042F042F042F;
            int i2 = f415042F042F042F042F;
            if (((f416042F042F042F + i2) * i2) % f417042F042F042F != iM5312042F042F042F042F) {
                f415042F042F042F042F = 29;
                f418042F042F = 35;
            }
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
