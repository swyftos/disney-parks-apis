package com.coroutines.auth.api;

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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeResponse$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeResponse> {

    @NotNull
    public static final AFAAuthenticationChallengeResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ѩ04690469ѩ0469ѩ0469, reason: contains not printable characters */
    public static int f3490469046904690469 = 2;

    /* JADX INFO: renamed from: ѩ0469ѩѩ0469ѩ0469, reason: contains not printable characters */
    public static int f350046904690469 = 0;

    /* JADX INFO: renamed from: ѩѩ0469ѩ0469ѩ0469, reason: contains not printable characters */
    public static int f351046904690469 = 1;

    /* JADX INFO: renamed from: ѩѩѩѩ0469ѩ0469, reason: contains not printable characters */
    public static int f35204690469 = 22;

    static {
        AFAAuthenticationChallengeResponse$$serializer aFAAuthenticationChallengeResponse$$serializer = new AFAAuthenticationChallengeResponse$$serializer();
        INSTANCE = aFAAuthenticationChallengeResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_authentication_challenge_response", aFAAuthenticationChallengeResponse$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationChallengeResponse$$serializer() {
    }

    /* JADX INFO: renamed from: ѩ0469046904690469ѩ0469, reason: contains not printable characters */
    public static int m75804690469046904690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩ0469ѩ04690469ѩ0469, reason: contains not printable characters */
    public static int m7590469046904690469() {
        return 2;
    }

    /* JADX INFO: renamed from: ѩѩ046904690469ѩ0469, reason: contains not printable characters */
    public static int m7600469046904690469() {
        return 0;
    }

    /* JADX INFO: renamed from: ѩѩѩ04690469ѩ0469, reason: contains not printable characters */
    public static int m761046904690469() {
        return 24;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFAAuthenticationChallengeResponse deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        int i = f35204690469;
        if (((f351046904690469 + i) * i) % f3490469046904690469 != f350046904690469) {
            f35204690469 = m761046904690469();
            f350046904690469 = 46;
        }
        int i2 = f35204690469;
        if (((f351046904690469 + i2) * i2) % m7590469046904690469() != f350046904690469) {
            f35204690469 = 92;
            f350046904690469 = 60;
        }
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i3 = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE, (Object) null);
        } else {
            objDecodeSerializableElement = null;
            int i4 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeResponse$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    i4 = 1;
                }
            }
            i3 = i4;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationChallengeResponse(i3, (AFAAuthenticationChallengeResponse.Data) objDecodeSerializableElement, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        int i = f35204690469;
        if ((i * (f351046904690469 + i)) % f3490469046904690469 != 0) {
            f35204690469 = 47;
            f350046904690469 = m761046904690469();
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i2 = f35204690469;
        if ((i2 * (f351046904690469 + i2)) % f3490469046904690469 != 0) {
            f35204690469 = m761046904690469();
            f350046904690469 = 99;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFAAuthenticationChallengeResponse value) {
        int i = f35204690469;
        if ((i * (f351046904690469 + i)) % f3490469046904690469 != 0) {
            f35204690469 = m761046904690469();
            f350046904690469 = m761046904690469();
        }
        int i2 = f35204690469;
        if (((f351046904690469 + i2) * i2) % f3490469046904690469 != f350046904690469) {
            f35204690469 = 59;
            f350046904690469 = 17;
        }
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAAuthenticationChallengeResponse.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f35204690469;
        if (((f351046904690469 + i) * i) % f3490469046904690469 != f350046904690469) {
            f35204690469 = 82;
            f350046904690469 = m761046904690469();
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m762deserialize(Decoder decoder) {
        int i = f35204690469;
        if (((f351046904690469 + i) * i) % m7590469046904690469() != f350046904690469) {
            f35204690469 = m761046904690469();
            f350046904690469 = m761046904690469();
            int i2 = f35204690469;
            if ((i2 * (f351046904690469 + i2)) % f3490469046904690469 != 0) {
                f35204690469 = 83;
                f350046904690469 = m761046904690469();
            }
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        if (((f35204690469 + m75804690469046904690469()) * f35204690469) % m7590469046904690469() != f350046904690469) {
            f35204690469 = 89;
            f350046904690469 = m761046904690469();
        }
        serialize(encoder, (AFAAuthenticationChallengeResponse) obj);
        int i = f35204690469;
        if (((f351046904690469 + i) * i) % m7590469046904690469() != m7600469046904690469()) {
            f35204690469 = m761046904690469();
            f350046904690469 = 78;
        }
    }
}
