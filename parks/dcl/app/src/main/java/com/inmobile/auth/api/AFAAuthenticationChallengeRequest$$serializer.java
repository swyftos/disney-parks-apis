package com.inmobile.auth.api;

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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeRequest;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeRequest$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeRequest> {
    public static final AFAAuthenticationChallengeRequest$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Ѝ040DЍ040D040D040D040D, reason: contains not printable characters */
    public static int f356040D040D040D040D040D = 46;

    /* JADX INFO: renamed from: ЍЍ040D040D040D040D040D, reason: contains not printable characters */
    public static int f357040D040D040D040D040D = 0;

    /* JADX INFO: renamed from: ѩ0469ѩѩѩѩѩ, reason: contains not printable characters */
    public static int f3580469 = 1;

    /* JADX INFO: renamed from: ѩѩ0469ѩѩѩѩ, reason: contains not printable characters */
    public static int f3590469 = 2;

    static {
        AFAAuthenticationChallengeRequest$$serializer aFAAuthenticationChallengeRequest$$serializer = new AFAAuthenticationChallengeRequest$$serializer();
        INSTANCE = aFAAuthenticationChallengeRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_authentication_challenge_request", aFAAuthenticationChallengeRequest$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i = f356040D040D040D040D040D;
        int i2 = f3580469;
        if (((i + i2) * i) % f3590469 != 0) {
            if ((i * (i2 + i)) % m52720469() != 0) {
                f356040D040D040D040D040D = 42;
                f357040D040D040D040D040D = m526904690469();
            }
            f356040D040D040D040D040D = 35;
            f357040D040D040D040D040D = 91;
        }
    }

    private AFAAuthenticationChallengeRequest$$serializer() {
    }

    /* JADX INFO: renamed from: ѩ04690469ѩѩѩѩ, reason: contains not printable characters */
    public static int m526904690469() {
        return 73;
    }

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩѩѩ, reason: contains not printable characters */
    public static int m527004690469() {
        return 0;
    }

    /* JADX INFO: renamed from: ѩѩ04690469ѩѩѩ, reason: contains not printable characters */
    public static int m527104690469() {
        return 1;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469ѩѩѩ, reason: contains not printable characters */
    public static int m52720469() {
        return 2;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        int i = f356040D040D040D040D040D;
        if (((f3580469 + i) * i) % m52720469() != f357040D040D040D040D040D) {
            int i2 = f356040D040D040D040D040D;
            if (((f3580469 + i2) * i2) % f3590469 != m527004690469()) {
                f356040D040D040D040D040D = 19;
                f357040D040D040D040D040D = m526904690469();
            }
            f356040D040D040D040D040D = m526904690469();
            f357040D040D040D040D040D = m526904690469();
        }
        return new KSerializer[]{AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public AFAAuthenticationChallengeRequest deserialize(Decoder decoder) {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        SerializationConstructorMarker serializationConstructorMarker = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE, null);
        } else {
            boolean z = true;
            int i2 = 0;
            objDecodeSerializableElement = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int iM526904690469 = m526904690469();
                    if ((iM526904690469 * (f3580469 + iM526904690469)) % f3590469 != 0) {
                        f356040D040D040D040D040D = m526904690469();
                        f357040D040D040D040D040D = 20;
                    }
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFAAuthenticationChallengeRequest$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    int i3 = f356040D040D040D040D040D;
                    if ((i3 * (f3580469 + i3)) % f3590469 != 0) {
                        f356040D040D040D040D040D = m526904690469();
                        f357040D040D040D040D040D = 94;
                    }
                    i2 = 1;
                }
            }
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFAAuthenticationChallengeRequest(i, (AFAAuthenticationChallengeRequest.Data) objDecodeSerializableElement, serializationConstructorMarker);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i = f356040D040D040D040D040D;
        if (((f3580469 + i) * i) % f3590469 != f357040D040D040D040D040D) {
            f356040D040D040D040D040D = m526904690469();
            f357040D040D040D040D040D = m526904690469();
        }
        return deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public void serialize(Encoder encoder, AFAAuthenticationChallengeRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        int i = f356040D040D040D040D040D;
        if (((f3580469 + i) * i) % f3590469 != m527004690469()) {
            f356040D040D040D040D040D = m526904690469();
            f357040D040D040D040D040D = 57;
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFAAuthenticationChallengeRequest.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int i2 = f356040D040D040D040D040D;
        if (((f3580469 + i2) * i2) % f3590469 != f357040D040D040D040D040D) {
            f356040D040D040D040D040D = 78;
            f357040D040D040D040D040D = m526904690469();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int iM527104690469 = f356040D040D040D040D040D + m527104690469();
        int i = f356040D040D040D040D040D;
        int i2 = iM527104690469 * i;
        int i3 = f3590469;
        if (((f3580469 + i) * i) % i3 != f357040D040D040D040D040D) {
            f356040D040D040D040D040D = m526904690469();
            f357040D040D040D040D040D = m526904690469();
        }
        if (i2 % i3 != f357040D040D040D040D040D) {
            f356040D040D040D040D040D = m526904690469();
            f357040D040D040D040D040D = 35;
        }
        serialize(encoder, (AFAAuthenticationChallengeRequest) obj);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f356040D040D040D040D040D;
        if (((f3580469 + i) * i) % f3590469 != f357040D040D040D040D040D) {
            f356040D040D040D040D040D = 56;
            f357040D040D040D040D040D = 91;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
