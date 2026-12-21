package com.inmobile.auth.api;

import com.twilio.voice.EventKeys;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationChallengeRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationChallengeRequest;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationChallengeRequest$$serializer implements GeneratedSerializer<AFARegistrationChallengeRequest> {
    public static final AFARegistrationChallengeRequest$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Я042F042FЯ042F042F042F, reason: contains not printable characters */
    public static int f386042F042F042F042F042F = 0;

    /* JADX INFO: renamed from: Я042FЯ042F042F042F042F, reason: contains not printable characters */
    public static int f387042F042F042F042F042F = 2;

    /* JADX INFO: renamed from: ЯЯ042FЯ042F042F042F, reason: contains not printable characters */
    public static int f388042F042F042F042F = 31;

    /* JADX INFO: renamed from: ѽ047Dѽѽѽѽѽ, reason: contains not printable characters */
    public static int f389047D = 1;

    static {
        AFARegistrationChallengeRequest$$serializer aFARegistrationChallengeRequest$$serializer = new AFARegistrationChallengeRequest$$serializer();
        INSTANCE = aFARegistrationChallengeRequest$$serializer;
        int i = f388042F042F042F042F;
        if (((f389047D + i) * i) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            f388042F042F042F042F = 88;
            f386042F042F042F042F042F = 38;
            if (((88 + m487042F042F042F042F()) * f388042F042F042F042F) % f387042F042F042F042F042F != m488047D047D()) {
                f388042F042F042F042F = m486042F042F042F042F042F();
                f386042F042F042F042F042F = m486042F042F042F042F042F();
            }
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_registration_challenge_request", aFARegistrationChallengeRequest$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement(EventKeys.DATA, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFARegistrationChallengeRequest$$serializer() {
    }

    /* JADX INFO: renamed from: ЯЯ042F042F042F042F042F, reason: contains not printable characters */
    public static int m486042F042F042F042F042F() {
        return 87;
    }

    /* JADX INFO: renamed from: ЯЯЯ042F042F042F042F, reason: contains not printable characters */
    public static int m487042F042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽѽѽ, reason: contains not printable characters */
    public static int m488047D047D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѽѽ047Dѽѽѽѽ, reason: contains not printable characters */
    public static int m489047D() {
        return 2;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = {AFARegistrationChallengeRequest$Data$$serializer.INSTANCE};
        int i = f388042F042F042F042F;
        if ((i * (f389047D + i)) % m489047D() != 0) {
            f388042F042F042F042F = m486042F042F042F042F042F();
            f386042F042F042F042F042F = m486042F042F042F042F042F();
        }
        if (((m486042F042F042F042F042F() + f389047D) * m486042F042F042F042F042F()) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            f388042F042F042F042F = 31;
            f386042F042F042F042F042F = 26;
        }
        return kSerializerArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public AFARegistrationChallengeRequest deserialize(Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        int i = f388042F042F042F042F;
        if (((f389047D + i) * i) % m489047D() != m488047D047D()) {
            f388042F042F042F042F = 22;
            f386042F042F042F042F042F = m486042F042F042F042F042F();
        }
        int i2 = f388042F042F042F042F;
        if (((f389047D + i2) * i2) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            f388042F042F042F042F = 17;
            f386042F042F042F042F042F = m486042F042F042F042F042F();
        }
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i3 = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationChallengeRequest$Data$$serializer.INSTANCE, (Object) null);
        } else {
            objDecodeSerializableElement = null;
            boolean z = true;
            int i4 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationChallengeRequest$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    i4 = 1;
                }
            }
            i3 = i4;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationChallengeRequest(i3, (AFARegistrationChallengeRequest.Data) objDecodeSerializableElement, null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m490deserialize(Decoder decoder) {
        int i = f388042F042F042F042F;
        int i2 = f389047D;
        if (((i + i2) * i) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            if ((i * (i2 + i)) % m489047D() != 0) {
                f388042F042F042F042F = 42;
                f386042F042F042F042F042F = m486042F042F042F042F042F();
            }
            f388042F042F042F042F = 18;
            f386042F042F042F042F042F = m486042F042F042F042F042F();
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f388042F042F042F042F;
        int iM487042F042F042F042F = i * (m487042F042F042F042F() + i);
        int i2 = f387042F042F042F042F042F;
        if (iM487042F042F042F042F % i2 != 0) {
            int i3 = f388042F042F042F042F;
            if ((i3 * (f389047D + i3)) % i2 != 0) {
                f388042F042F042F042F = m486042F042F042F042F042F();
                f386042F042F042F042F042F = m486042F042F042F042F042F();
            }
            f388042F042F042F042F = m486042F042F042F042F042F();
            f386042F042F042F042F042F = 6;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(Encoder encoder, AFARegistrationChallengeRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        int i = f388042F042F042F042F;
        if (((f389047D + i) * i) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            int iM486042F042F042F042F042F = m486042F042F042F042F042F();
            f388042F042F042F042F = iM486042F042F042F042F042F;
            if (((iM486042F042F042F042F042F + m487042F042F042F042F()) * f388042F042F042F042F) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
                f388042F042F042F042F = m486042F042F042F042F042F();
                f386042F042F042F042F042F = 5;
            }
            f386042F042F042F042F042F = 84;
        }
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationChallengeRequest.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f388042F042F042F042F;
        if (((f389047D + i) * i) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            f388042F042F042F042F = m486042F042F042F042F042F();
            f386042F042F042F042F042F = 46;
        }
        serialize(encoder, (AFARegistrationChallengeRequest) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        if (((f388042F042F042F042F + m487042F042F042F042F()) * f388042F042F042F042F) % f387042F042F042F042F042F != f386042F042F042F042F042F) {
            f388042F042F042F042F = m486042F042F042F042F042F();
            f386042F042F042F042F042F = 17;
        }
        return kSerializerArrTypeParametersSerializers;
    }
}
