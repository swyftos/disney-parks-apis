package com.inmobile.auth.api;

import com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions;
import com.inmobile.auth.webauthn.PublicKeyCredentialRequestOptions$$serializer;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeResponse.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeResponse$Data$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeResponse.Data> {
    public static final AFAAuthenticationChallengeResponse$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ЯЯ042FЯЯЯЯ, reason: contains not printable characters */
    public static int f391042F = 0;

    /* JADX INFO: renamed from: ѩ04690469ѩ046904690469, reason: contains not printable characters */
    public static int f39204690469046904690469 = 4;

    /* JADX INFO: renamed from: ѩ0469ѩ0469046904690469, reason: contains not printable characters */
    public static int f39304690469046904690469 = 2;

    /* JADX INFO: renamed from: ѩѩ04690469046904690469, reason: contains not printable characters */
    public static int f39404690469046904690469 = 1;

    static {
        AFAAuthenticationChallengeResponse$Data$$serializer aFAAuthenticationChallengeResponse$Data$$serializer = new AFAAuthenticationChallengeResponse$Data$$serializer();
        INSTANCE = aFAAuthenticationChallengeResponse$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFAAuthenticationChallengeResponse.Data", aFAAuthenticationChallengeResponse$Data$$serializer, 2);
        int i = f39204690469046904690469;
        if ((i * (m52970469046904690469() + i)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = m5295042F();
            f391042F = m5295042F();
            int i2 = f39204690469046904690469;
            if ((i2 * (f39404690469046904690469 + i2)) % m5296042F() != 0) {
                f39204690469046904690469 = 87;
                f391042F = m5295042F();
            }
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", true);
        pluginGeneratedSerialDescriptor.addElement("getCredOptions", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationChallengeResponse$Data$$serializer() {
    }

    /* JADX INFO: renamed from: Я042F042FЯЯЯЯ, reason: contains not printable characters */
    public static int m5294042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: Я042FЯЯЯЯЯ, reason: contains not printable characters */
    public static int m5295042F() {
        return 33;
    }

    /* JADX INFO: renamed from: ЯЯЯ042FЯЯЯ, reason: contains not printable characters */
    public static int m5296042F() {
        return 2;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469046904690469, reason: contains not printable characters */
    public static int m52970469046904690469() {
        return 1;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE);
        int i = f39204690469046904690469;
        if (((f39404690469046904690469 + i) * i) % f39304690469046904690469 != m5294042F042F()) {
            int i2 = f39204690469046904690469;
            if ((i2 * (f39404690469046904690469 + i2)) % f39304690469046904690469 != 0) {
                f39204690469046904690469 = 16;
                f391042F = m5295042F();
            }
            f39204690469046904690469 = 83;
            f391042F = m5295042F();
        }
        return new KSerializer[]{nullable, PublicKeyCredentialRequestOptions$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFAAuthenticationChallengeResponse.Data deserialize(Decoder decoder) {
        Object objDecodeNullableSerializableElement;
        Object objDecodeSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            int i2 = f39204690469046904690469;
            if ((i2 * (f39404690469046904690469 + i2)) % m5296042F() != 0) {
                f39204690469046904690469 = m5295042F();
                f391042F = 9;
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, stringSerializer, null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE, null);
            i = 3;
        } else {
            objDecodeNullableSerializableElement = null;
            Object objDecodeSerializableElement2 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int i4 = f39204690469046904690469;
                    if ((i4 * (f39404690469046904690469 + i4)) % f39304690469046904690469 != 0) {
                        f39204690469046904690469 = m5295042F();
                        f391042F = m5295042F();
                    }
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, objDecodeNullableSerializableElement);
                    i3 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE, objDecodeSerializableElement2);
                    i3 |= 2;
                }
            }
            objDecodeSerializableElement = objDecodeSerializableElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationChallengeResponse.Data(i, (String) objDecodeNullableSerializableElement, (PublicKeyCredentialRequestOptions) objDecodeSerializableElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        if (((m5295042F() + f39404690469046904690469) * m5295042F()) % f39304690469046904690469 != f391042F) {
            f39204690469046904690469 = m5295042F();
            int iM5295042F = m5295042F();
            int i = f39204690469046904690469;
            if ((i * (m52970469046904690469() + i)) % f39304690469046904690469 != 0) {
                f39204690469046904690469 = 51;
                f391042F = m5295042F();
            }
            f391042F = iM5295042F;
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f39204690469046904690469;
        int i2 = f39404690469046904690469;
        int i3 = f39304690469046904690469;
        if (((i + i2) * i) % i3 != f391042F) {
            if (((i2 + i) * i) % i3 != m5294042F042F()) {
                f39204690469046904690469 = m5295042F();
                f391042F = m5295042F();
            }
            f39204690469046904690469 = m5295042F();
            f391042F = 53;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAAuthenticationChallengeResponse.Data value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        int i = f39204690469046904690469;
        if ((i * (f39404690469046904690469 + i)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = m5295042F();
            f391042F = 49;
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        int i2 = f39204690469046904690469;
        if ((i2 * (f39404690469046904690469 + i2)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = m5295042F();
            f391042F = m5295042F();
        }
        AFAAuthenticationChallengeResponse.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f39204690469046904690469;
        if (((f39404690469046904690469 + i) * i) % m5296042F() != f391042F) {
            f39204690469046904690469 = 36;
            f391042F = 77;
        }
        int i2 = f39204690469046904690469;
        if ((i2 * (f39404690469046904690469 + i2)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = 19;
            f391042F = 49;
        }
        serialize(encoder, (AFAAuthenticationChallengeResponse.Data) obj);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f39204690469046904690469;
        if ((i * (m52970469046904690469() + i)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = 39;
            f39304690469046904690469 = 40;
        }
        int i2 = f39204690469046904690469;
        if ((i2 * (f39404690469046904690469 + i2)) % f39304690469046904690469 != 0) {
            f39204690469046904690469 = m5295042F();
            f39404690469046904690469 = 83;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
