package com.coroutines.auth.api;

import com.coroutines.auth.webauthn.PublicKeyCredentialRequestOptions;
import com.coroutines.auth.webauthn.PublicKeyCredentialRequestOptions$$serializer;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFAAuthenticationChallengeResponse.Data.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFAAuthenticationChallengeResponse$Data;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFAAuthenticationChallengeResponse$Data$$serializer implements GeneratedSerializer<AFAAuthenticationChallengeResponse.Data> {

    @NotNull
    public static final AFAAuthenticationChallengeResponse$Data$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ЯЯ042FЯЯЯЯ, reason: contains not printable characters */
    public static int f360042F = 0;

    /* JADX INFO: renamed from: ѩ04690469ѩ046904690469, reason: contains not printable characters */
    public static int f36104690469046904690469 = 4;

    /* JADX INFO: renamed from: ѩ0469ѩ0469046904690469, reason: contains not printable characters */
    public static int f36204690469046904690469 = 2;

    /* JADX INFO: renamed from: ѩѩ04690469046904690469, reason: contains not printable characters */
    public static int f36304690469046904690469 = 1;

    static {
        AFAAuthenticationChallengeResponse$Data$$serializer aFAAuthenticationChallengeResponse$Data$$serializer = new AFAAuthenticationChallengeResponse$Data$$serializer();
        INSTANCE = aFAAuthenticationChallengeResponse$Data$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.api.AFAAuthenticationChallengeResponse.Data", aFAAuthenticationChallengeResponse$Data$$serializer, 2);
        int i = f36104690469046904690469;
        if ((i * (m7700469046904690469() + i)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = m768042F();
            f360042F = m768042F();
            int i2 = f36104690469046904690469;
            if ((i2 * (f36304690469046904690469 + i2)) % m769042F() != 0) {
                f36104690469046904690469 = 87;
                f360042F = m768042F();
            }
        }
        pluginGeneratedSerialDescriptor.addElement("userAccountId", true);
        pluginGeneratedSerialDescriptor.addElement("getCredOptions", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private AFAAuthenticationChallengeResponse$Data$$serializer() {
    }

    /* JADX INFO: renamed from: Я042F042FЯЯЯЯ, reason: contains not printable characters */
    public static int m767042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: Я042FЯЯЯЯЯ, reason: contains not printable characters */
    public static int m768042F() {
        return 33;
    }

    /* JADX INFO: renamed from: ЯЯЯ042FЯЯЯ, reason: contains not printable characters */
    public static int m769042F() {
        return 2;
    }

    /* JADX INFO: renamed from: ѩѩѩ0469046904690469, reason: contains not printable characters */
    public static int m7700469046904690469() {
        return 1;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE);
        int i = f36104690469046904690469;
        if (((f36304690469046904690469 + i) * i) % f36204690469046904690469 != m767042F042F()) {
            int i2 = f36104690469046904690469;
            if ((i2 * (f36304690469046904690469 + i2)) % f36204690469046904690469 != 0) {
                f36104690469046904690469 = 16;
                f360042F = m768042F();
            }
            f36104690469046904690469 = 83;
            f360042F = m768042F();
        }
        return new KSerializer[]{nullable, PublicKeyCredentialRequestOptions$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFAAuthenticationChallengeResponse.Data deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeNullableSerializableElement;
        Object objDecodeSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            int i2 = f36104690469046904690469;
            if ((i2 * (f36304690469046904690469 + i2)) % m769042F() != 0) {
                f36104690469046904690469 = m768042F();
                f360042F = 9;
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, stringSerializer, (Object) null);
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, PublicKeyCredentialRequestOptions$$serializer.INSTANCE, (Object) null);
            i = 3;
        } else {
            objDecodeNullableSerializableElement = null;
            Object objDecodeSerializableElement2 = null;
            int i3 = 0;
            boolean z = true;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    int i4 = f36104690469046904690469;
                    if ((i4 * (f36304690469046904690469 + i4)) % f36204690469046904690469 != 0) {
                        f36104690469046904690469 = m768042F();
                        f360042F = m768042F();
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

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f36104690469046904690469;
        int i2 = f36304690469046904690469;
        int i3 = f36204690469046904690469;
        if (((i + i2) * i) % i3 != f360042F) {
            if (((i2 + i) * i) % i3 != m767042F042F()) {
                f36104690469046904690469 = m768042F();
                f360042F = m768042F();
            }
            f36104690469046904690469 = m768042F();
            f360042F = 53;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFAAuthenticationChallengeResponse.Data value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        int i = f36104690469046904690469;
        if ((i * (f36304690469046904690469 + i)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = m768042F();
            f360042F = 49;
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        int i2 = f36104690469046904690469;
        if ((i2 * (f36304690469046904690469 + i2)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = m768042F();
            f360042F = m768042F();
        }
        AFAAuthenticationChallengeResponse.Data.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        int i = f36104690469046904690469;
        if ((i * (m7700469046904690469() + i)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = 39;
            f36204690469046904690469 = 40;
        }
        int i2 = f36104690469046904690469;
        if ((i2 * (f36304690469046904690469 + i2)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = m768042F();
            f36304690469046904690469 = 83;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m771deserialize(Decoder decoder) {
        if (((m768042F() + f36304690469046904690469) * m768042F()) % f36204690469046904690469 != f360042F) {
            f36104690469046904690469 = m768042F();
            int iM768042F = m768042F();
            int i = f36104690469046904690469;
            if ((i * (m7700469046904690469() + i)) % f36204690469046904690469 != 0) {
                f36104690469046904690469 = 51;
                f360042F = m768042F();
            }
            f360042F = iM768042F;
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f36104690469046904690469;
        if (((f36304690469046904690469 + i) * i) % m769042F() != f360042F) {
            f36104690469046904690469 = 36;
            f360042F = 77;
        }
        int i2 = f36104690469046904690469;
        if ((i2 * (f36304690469046904690469 + i2)) % f36204690469046904690469 != 0) {
            f36104690469046904690469 = 19;
            f360042F = 49;
        }
        serialize(encoder, (AFAAuthenticationChallengeResponse.Data) obj);
    }
}
