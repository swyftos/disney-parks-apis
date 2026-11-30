package com.coroutines.auth.webauthn;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/AuthenticatorSelectionCriteria.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/AuthenticatorSelectionCriteria;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AuthenticatorSelectionCriteria$$serializer implements GeneratedSerializer<AuthenticatorSelectionCriteria> {

    @NotNull
    public static final AuthenticatorSelectionCriteria$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Ќ040C040C040CЌ040C040C, reason: contains not printable characters */
    public static int f586040C040C040C040C040C = 1;

    /* JADX INFO: renamed from: Ќ040CЌ040CЌ040C040C, reason: contains not printable characters */
    public static int f587040C040C040C040C = 21;

    /* JADX INFO: renamed from: ЌЌ040C040CЌ040C040C, reason: contains not printable characters */
    public static int f588040C040C040C040C = 0;

    /* JADX INFO: renamed from: ЌЌЌЌ040C040C040C, reason: contains not printable characters */
    public static int f589040C040C040C = 2;

    static {
        AuthenticatorSelectionCriteria$$serializer authenticatorSelectionCriteria$$serializer = new AuthenticatorSelectionCriteria$$serializer();
        INSTANCE = authenticatorSelectionCriteria$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.AuthenticatorSelectionCriteria", authenticatorSelectionCriteria$$serializer, 4);
        int i = f587040C040C040C040C;
        if ((i * (f586040C040C040C040C040C + i)) % f589040C040C040C != 0) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = m1055040C040C040C040C();
        }
        pluginGeneratedSerialDescriptor.addElement("authenticatorAttachment", false);
        pluginGeneratedSerialDescriptor.addElement("residentKey", true);
        pluginGeneratedSerialDescriptor.addElement("requireResidentKey", true);
        pluginGeneratedSerialDescriptor.addElement("userVerification", true);
        descriptor = pluginGeneratedSerialDescriptor;
        int i2 = f587040C040C040C040C;
        if ((i2 * (f586040C040C040C040C040C + i2)) % f589040C040C040C != 0) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = 37;
        }
    }

    private AuthenticatorSelectionCriteria$$serializer() {
    }

    /* JADX INFO: renamed from: Ќ040C040CЌ040C040C040C, reason: contains not printable characters */
    public static int m1054040C040C040C040C040C() {
        return 2;
    }

    /* JADX INFO: renamed from: Ќ040CЌЌ040C040C040C, reason: contains not printable characters */
    public static int m1055040C040C040C040C() {
        return 6;
    }

    /* JADX INFO: renamed from: ЌЌ040CЌ040C040C040C, reason: contains not printable characters */
    public static int m1056040C040C040C040C() {
        return 1;
    }

    /* JADX INFO: renamed from: ЌЌЌ040C040C040C040C, reason: contains not printable characters */
    public static int m1057040C040C040C040C() {
        return 0;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int i = f587040C040C040C040C;
        if ((i * (f586040C040C040C040C040C + i)) % f589040C040C040C != 0) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = m1055040C040C040C040C();
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(stringSerializer)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AuthenticatorSelectionCriteria deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        boolean zDecodeBooleanElement;
        int i;
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, stringSerializer, (Object) null);
            int i2 = f587040C040C040C040C;
            if (((f586040C040C040C040C040C + i2) * i2) % f589040C040C040C != m1057040C040C040C040C()) {
                f587040C040C040C040C = m1055040C040C040C040C();
                f588040C040C040C040C = 58;
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, stringSerializer, (Object) null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 2);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, stringSerializer, (Object) null);
            zDecodeBooleanElement = zDecodeBooleanElement2;
            i = 15;
        } else {
            boolean z = true;
            int i3 = 0;
            Object objDecodeNullableSerializableElement4 = null;
            Object objDecodeNullableSerializableElement5 = null;
            Object objDecodeNullableSerializableElement6 = null;
            zDecodeBooleanElement = false;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, objDecodeNullableSerializableElement6);
                    i3 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement4);
                    i3 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 2);
                    i3 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, StringSerializer.INSTANCE, objDecodeNullableSerializableElement5);
                    i3 |= 8;
                    int i4 = f587040C040C040C040C;
                    if (((f586040C040C040C040C040C + i4) * i4) % f589040C040C040C != m1057040C040C040C040C()) {
                        f587040C040C040C040C = m1055040C040C040C040C();
                        f588040C040C040C040C = 11;
                    }
                }
            }
            i = i3;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement4;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement5;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement6;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AuthenticatorSelectionCriteria(i, (String) objDecodeNullableSerializableElement3, (String) objDecodeNullableSerializableElement, zDecodeBooleanElement, (String) objDecodeNullableSerializableElement2, (SerializationConstructorMarker) null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f587040C040C040C040C;
        if (((f586040C040C040C040C040C + i) * i) % f589040C040C040C != f588040C040C040C040C) {
            int iM1055040C040C040C040C = m1055040C040C040C040C();
            f587040C040C040C040C = iM1055040C040C040C040C;
            f588040C040C040C040C = 15;
            if (((f586040C040C040C040C040C + iM1055040C040C040C040C) * iM1055040C040C040C040C) % f589040C040C040C != 15) {
                f587040C040C040C040C = 5;
                f588040C040C040C040C = m1055040C040C040C040C();
            }
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AuthenticatorSelectionCriteria value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = f587040C040C040C040C;
        if ((i * (f586040C040C040C040C040C + i)) % m1054040C040C040C040C040C() != 0) {
            f587040C040C040C040C = 66;
            f588040C040C040C040C = 19;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AuthenticatorSelectionCriteria.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f587040C040C040C040C;
        int i2 = f586040C040C040C040C040C + i;
        if (((m1055040C040C040C040C() + m1056040C040C040C040C()) * m1055040C040C040C040C()) % m1054040C040C040C040C040C() != f588040C040C040C040C) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = 51;
        }
        if ((i2 * i) % f589040C040C040C != f588040C040C040C040C) {
            f587040C040C040C040C = 16;
            f588040C040C040C040C = m1055040C040C040C040C();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1058deserialize(Decoder decoder) throws UnknownFieldException {
        AuthenticatorSelectionCriteria authenticatorSelectionCriteriaDeserialize = deserialize(decoder);
        int i = f587040C040C040C040C;
        if ((i * (f586040C040C040C040C040C + i)) % f589040C040C040C != 0) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = 43;
            if (((m1055040C040C040C040C() + f586040C040C040C040C040C) * m1055040C040C040C040C()) % f589040C040C040C != f588040C040C040C040C) {
                f587040C040C040C040C = 63;
                f588040C040C040C040C = 79;
            }
        }
        return authenticatorSelectionCriteriaDeserialize;
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        serialize(encoder, (AuthenticatorSelectionCriteria) obj);
        int i = f587040C040C040C040C;
        if ((i * (m1056040C040C040C040C() + i)) % f589040C040C040C != 0) {
            f587040C040C040C040C = m1055040C040C040C040C();
            f588040C040C040C040C = m1055040C040C040C040C();
        }
    }
}
