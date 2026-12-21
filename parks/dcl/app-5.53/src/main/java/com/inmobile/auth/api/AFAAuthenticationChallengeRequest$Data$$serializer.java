package com.inmobile.auth.api;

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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeRequest.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeRequest$Data$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeRequest.Data> {
    public static final AFAAuthenticationChallengeRequest$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѩ04690469ѩѩ0469ѩ, reason: contains not printable characters */
    public static int f327046904690469 = 24;

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩ0469ѩ, reason: contains not printable characters */
    public static int f328046904690469 = 1;

    /* JADX INFO: renamed from: ѩѩ04690469ѩ0469ѩ, reason: contains not printable characters */
    public static int f329046904690469 = 2;

    /* JADX INFO: renamed from: ѩѩѩ0469ѩ0469ѩ, reason: contains not printable characters */
    public static int f33004690469;

    static {
        AFAAuthenticationChallengeRequest$Data$$serializer aFAAuthenticationChallengeRequest$Data$$serializer = new AFAAuthenticationChallengeRequest$Data$$serializer();
        INSTANCE = aFAAuthenticationChallengeRequest$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFAAuthenticationChallengeRequest.Data", aFAAuthenticationChallengeRequest$Data$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("afaToken", false);
        int i = f327046904690469;
        int i2 = f328046904690469;
        int i3 = (i + i2) * i;
        int i4 = f329046904690469;
        if ((i * (i2 + i)) % m44104690469() != 0) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = m4390469046904690469();
        }
        if (i3 % i4 != 0) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = m4390469046904690469();
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationChallengeRequest$Data$$serializer() {
    }

    /* JADX INFO: renamed from: ѩ046904690469ѩ0469ѩ, reason: contains not printable characters */
    public static int m4390469046904690469() {
        return 56;
    }

    /* JADX INFO: renamed from: ѩ0469ѩѩ04690469ѩ, reason: contains not printable characters */
    public static int m440046904690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩѩѩѩ04690469ѩ, reason: contains not printable characters */
    public static int m44104690469() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        int i = f327046904690469;
        if (((f328046904690469 + i) * i) % f329046904690469 != f33004690469) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = m4390469046904690469();
        }
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(BytesAsBase64Serializer.INSTANCE)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AFAAuthenticationChallengeRequest.Data deserialize(Decoder decoder) throws UnknownFieldException {
        String strDecodeStringElement;
        Object objDecodeNullableSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int i2 = f327046904690469;
        if (((f328046904690469 + i2) * i2) % f329046904690469 != f33004690469) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = 77;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, (Object) null);
            i = 3;
        } else {
            strDecodeStringElement = null;
            Object objDecodeNullableSerializableElement2 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                    i3 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, BytesAsBase64Serializer.INSTANCE, objDecodeNullableSerializableElement2);
                    i3 |= 2;
                    int i4 = f327046904690469;
                    if ((i4 * (f328046904690469 + i4)) % f329046904690469 != 0) {
                        f327046904690469 = 99;
                        f33004690469 = 27;
                    }
                }
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationChallengeRequest.Data(i, strDecodeStringElement, (byte[]) objDecodeNullableSerializableElement, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m442deserialize(Decoder decoder) throws UnknownFieldException {
        AFAAuthenticationChallengeRequest.Data dataDeserialize = deserialize(decoder);
        int i = f327046904690469;
        if (((f328046904690469 + i) * i) % f329046904690469 != f33004690469) {
            if (((m4390469046904690469() + m440046904690469()) * m4390469046904690469()) % f329046904690469 != f33004690469) {
                f327046904690469 = 42;
                f33004690469 = 12;
            }
            f327046904690469 = 51;
            f33004690469 = m4390469046904690469();
        }
        return dataDeserialize;
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f327046904690469;
        int i2 = f328046904690469;
        if (((i + i2) * i) % f329046904690469 != f33004690469) {
            if ((i * (i2 + i)) % m44104690469() != 0) {
                f327046904690469 = m4390469046904690469();
                f33004690469 = 27;
            }
            f327046904690469 = 68;
            f33004690469 = m4390469046904690469();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFAAuthenticationChallengeRequest.Data value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int i = f327046904690469;
        if ((i * (f328046904690469 + i)) % f329046904690469 != 0) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = 73;
        }
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        SerialDescriptor descriptor2 = getDescriptor();
        int i2 = f327046904690469;
        if ((i2 * (f328046904690469 + i2)) % f329046904690469 != 0) {
            f327046904690469 = 32;
            f33004690469 = m4390469046904690469();
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAAuthenticationChallengeRequest.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM4390469046904690469 = (m4390469046904690469() + f328046904690469) * m4390469046904690469();
        int i = f329046904690469;
        int i2 = iM4390469046904690469 % i;
        int i3 = f33004690469;
        if (i2 != i3) {
            int i4 = f327046904690469;
            if (((f328046904690469 + i4) * i4) % i != i3) {
                f327046904690469 = 69;
                f33004690469 = 8;
            }
            f327046904690469 = m4390469046904690469();
            f33004690469 = m4390469046904690469();
        }
        serialize(encoder, (AFAAuthenticationChallengeRequest.Data) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f327046904690469;
        int i2 = f328046904690469;
        int i3 = f329046904690469;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f33004690469;
        if (((i2 + i) * i) % i3 != i5) {
            f327046904690469 = m4390469046904690469();
            f33004690469 = m4390469046904690469();
        }
        if (i4 != i5) {
            f327046904690469 = 65;
            f33004690469 = 18;
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
