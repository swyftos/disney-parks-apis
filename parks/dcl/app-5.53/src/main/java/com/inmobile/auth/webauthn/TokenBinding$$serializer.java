package com.inmobile.auth.webauthn;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/TokenBinding.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/TokenBinding;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", EventKeys.VALUE_KEY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class TokenBinding$$serializer implements GeneratedSerializer<TokenBinding> {
    public static final TokenBinding$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: Љ04090409Љ04090409Љ, reason: contains not printable characters */
    public static int f6630409040904090409 = 94;

    /* JADX INFO: renamed from: Љ0409Љ040904090409Љ, reason: contains not printable characters */
    public static int f6640409040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉ0409040904090409Љ, reason: contains not printable characters */
    public static int f6650409040904090409 = 0;

    /* JADX INFO: renamed from: ЉЉЉ040904090409Љ, reason: contains not printable characters */
    public static int f666040904090409 = 1;

    static {
        TokenBinding$$serializer tokenBinding$$serializer = new TokenBinding$$serializer();
        int i = f6630409040904090409;
        if (((f666040904090409 + i) * i) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 3;
        }
        INSTANCE = tokenBinding$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.TokenBinding", tokenBinding$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement(DistributedTracing.NR_ID_ATTRIBUTE, false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i2 = f6630409040904090409;
        if (((f666040904090409 + i2) * i2) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = 50;
            f6650409040904090409 = 40;
        }
    }

    private TokenBinding$$serializer() {
    }

    /* JADX INFO: renamed from: Љ04090409040904090409Љ, reason: contains not printable characters */
    public static int m76104090409040904090409() {
        return 69;
    }

    public KSerializer<?>[] childSerializers() {
        KSerializer<?> kSerializer = StringSerializer.INSTANCE;
        int i = f6630409040904090409;
        if (((f666040904090409 + i) * i) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = m76104090409040904090409();
        }
        return new KSerializer[]{kSerializer, BuiltinSerializersKt.getNullable(kSerializer)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    public TokenBinding deserialize(Decoder decoder) throws UnknownFieldException {
        String strDecodeStringElement;
        Object objDecodeNullableSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, (Object) null);
            int i2 = f6630409040904090409;
            if (((f666040904090409 + i2) * i2) % f6640409040904090409 != f6650409040904090409) {
                f6630409040904090409 = m76104090409040904090409();
                f6650409040904090409 = 83;
            }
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
                    int i4 = f6630409040904090409;
                    if (((f666040904090409 + i4) * i4) % f6640409040904090409 != f6650409040904090409) {
                        f6630409040904090409 = m76104090409040904090409();
                        f6650409040904090409 = 96;
                    }
                } else {
                    if (iDecodeElementIndex != 1) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                    i3 |= 2;
                }
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new TokenBinding(i, strDecodeStringElement, (String) objDecodeNullableSerializableElement, null);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m762deserialize(Decoder decoder) {
        int i = f6630409040904090409;
        if (((f666040904090409 + i) * i) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 50;
        }
        int i2 = f6630409040904090409;
        if (((f666040904090409 + i2) * i2) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 49;
        }
        return deserialize(decoder);
    }

    public SerialDescriptor getDescriptor() {
        int i = f6630409040904090409;
        if ((i * (f666040904090409 + i)) % f6640409040904090409 != 0) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 95;
        }
        if (((m76104090409040904090409() + f666040904090409) * m76104090409040904090409()) % f6640409040904090409 != f6650409040904090409) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 34;
        }
        return descriptor;
    }

    public void serialize(Encoder encoder, TokenBinding value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int i = f6630409040904090409;
        if ((i * (f666040904090409 + i)) % f6640409040904090409 != 0) {
            f6630409040904090409 = 70;
            f6650409040904090409 = m76104090409040904090409();
        }
        Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        TokenBinding.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f6630409040904090409;
        if ((i * (f666040904090409 + i)) % f6640409040904090409 != 0) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = m76104090409040904090409();
        }
        int i2 = f6630409040904090409;
        if ((i2 * (f666040904090409 + i2)) % f6640409040904090409 != 0) {
            f6630409040904090409 = m76104090409040904090409();
            f6650409040904090409 = 9;
        }
        serialize(encoder, (TokenBinding) obj);
    }

    public KSerializer<?>[] typeParametersSerializers() {
        int i = f6630409040904090409;
        if ((i * (f666040904090409 + i)) % f6640409040904090409 != 0) {
            f6630409040904090409 = 6;
            f666040904090409 = 40;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
