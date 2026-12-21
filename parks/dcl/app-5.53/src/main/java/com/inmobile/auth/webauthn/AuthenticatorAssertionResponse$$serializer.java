package com.inmobile.auth.webauthn;

import com.inmobile.auth.api.BytesAsBase64Serializer;
import com.twilio.voice.EventKeys;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/AuthenticatorAssertionResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorAssertionResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AuthenticatorAssertionResponse$$serializer implements GeneratedSerializer<AuthenticatorAssertionResponse> {
    public static final AuthenticatorAssertionResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Ќ040C040CЌ040CЌЌ, reason: contains not printable characters */
    public static int f519040C040C040C = 2;

    /* JADX INFO: renamed from: Ќ040CЌЌ040CЌЌ, reason: contains not printable characters */
    public static int f520040C040C = 0;

    /* JADX INFO: renamed from: ЌЌ040CЌ040CЌЌ, reason: contains not printable characters */
    public static int f521040C040C = 1;

    /* JADX INFO: renamed from: ЌЌЌЌ040CЌЌ, reason: contains not printable characters */
    public static int f522040C = 85;

    static {
        AuthenticatorAssertionResponse$$serializer authenticatorAssertionResponse$$serializer = new AuthenticatorAssertionResponse$$serializer();
        INSTANCE = authenticatorAssertionResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.AuthenticatorAssertionResponse", authenticatorAssertionResponse$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("clientDataJSON", false);
        pluginGeneratedSerialDescriptor.addElement("authenticatorData", false);
        int i = f522040C;
        if (((f521040C040C + i) * i) % f519040C040C040C != m623040C040C040C()) {
            f522040C = 23;
            f520040C040C = m625040C040C();
        }
        pluginGeneratedSerialDescriptor.addElement("signature", false);
        int i2 = f522040C;
        if ((i2 * (f521040C040C + i2)) % f519040C040C040C != 0) {
            f522040C = m625040C040C();
            f520040C040C = m625040C040C();
        }
        pluginGeneratedSerialDescriptor.addElement("userHandle", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AuthenticatorAssertionResponse$$serializer() {
    }

    /* JADX INFO: renamed from: Ќ040C040C040C040CЌЌ, reason: contains not printable characters */
    public static int m622040C040C040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: Ќ040CЌ040C040CЌЌ, reason: contains not printable characters */
    public static int m623040C040C040C() {
        return 0;
    }

    /* JADX INFO: renamed from: ЌЌ040C040C040CЌЌ, reason: contains not printable characters */
    public static int m624040C040C040C() {
        return 2;
    }

    /* JADX INFO: renamed from: ЌЌЌ040C040CЌЌ, reason: contains not printable characters */
    public static int m625040C040C() {
        return 41;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = new KSerializer[4];
        BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
        kSerializerArr[0] = bytesAsBase64Serializer;
        kSerializerArr[1] = bytesAsBase64Serializer;
        int i = f522040C;
        int i2 = f521040C040C;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f519040C040C040C != f520040C040C) {
            f522040C = m625040C040C();
            f520040C040C = m625040C040C();
        }
        if (i3 % f519040C040C040C != m623040C040C040C()) {
            f522040C = m625040C040C();
            f520040C040C = m625040C040C();
        }
        kSerializerArr[2] = bytesAsBase64Serializer;
        kSerializerArr[3] = BuiltinSerializersKt.getNullable(bytesAsBase64Serializer);
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AuthenticatorAssertionResponse deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        int i;
        Object objDecodeSerializableElement2;
        Object objDecodeSerializableElement3;
        Object objDecodeNullableSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        Object objDecodeSerializableElement4 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            BytesAsBase64Serializer bytesAsBase64Serializer = BytesAsBase64Serializer.INSTANCE;
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, bytesAsBase64Serializer, (Object) null);
            objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, bytesAsBase64Serializer, (Object) null);
            Object objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, bytesAsBase64Serializer, (Object) null);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, bytesAsBase64Serializer, (Object) null);
            objDecodeSerializableElement = objDecodeSerializableElement5;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            objDecodeSerializableElement = null;
            Object objDecodeSerializableElement6 = null;
            Object objDecodeNullableSerializableElement2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement4);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement6);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, BytesAsBase64Serializer.INSTANCE, objDecodeSerializableElement);
                    i2 |= 4;
                    int i3 = f522040C;
                    if (((f521040C040C + i3) * i3) % f519040C040C040C != f520040C040C) {
                        f522040C = m625040C040C();
                        f520040C040C = 95;
                    }
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, BytesAsBase64Serializer.INSTANCE, objDecodeNullableSerializableElement2);
                    int i4 = f522040C;
                    if ((i4 * (f521040C040C + i4)) % f519040C040C040C != 0) {
                        f522040C = 39;
                        f520040C040C = m625040C040C();
                    }
                    i2 |= 8;
                }
            }
            i = i2;
            objDecodeSerializableElement2 = objDecodeSerializableElement4;
            objDecodeSerializableElement3 = objDecodeSerializableElement6;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AuthenticatorAssertionResponse(i, (byte[]) objDecodeSerializableElement2, (byte[]) objDecodeSerializableElement3, (byte[]) objDecodeSerializableElement, (byte[]) objDecodeNullableSerializableElement, null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m626deserialize(Decoder decoder) {
        if (((m625040C040C() + m622040C040C040C040C()) * m625040C040C()) % f519040C040C040C != f520040C040C) {
            f522040C = m625040C040C();
            f520040C040C = 85;
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        int i = f522040C;
        if ((i * (f521040C040C + i)) % f519040C040C040C != 0) {
            f522040C = m625040C040C();
            f520040C040C = 6;
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i2 = f522040C;
        if ((i2 * (f521040C040C + i2)) % f519040C040C040C != 0) {
            f522040C = 26;
            f520040C040C = m625040C040C();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AuthenticatorAssertionResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        int i = f522040C;
        int i2 = f521040C040C;
        if ((i * (i + i2)) % f519040C040C040C != 0) {
            f522040C = 7;
            f520040C040C = 48;
            if ((7 * (i2 + 7)) % m624040C040C040C() != 0) {
                f522040C = 6;
                f520040C040C = 39;
            }
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AuthenticatorAssertionResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM625040C040C = m625040C040C();
        if ((iM625040C040C * (f521040C040C + iM625040C040C)) % m624040C040C040C() != 0) {
            f522040C = m625040C040C();
            f520040C040C = 46;
        }
        serialize(encoder, (AuthenticatorAssertionResponse) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
