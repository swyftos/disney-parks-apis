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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/api/AFARegistrationResultRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/api/AFARegistrationResultRequest;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class AFARegistrationResultRequest$$serializer implements GeneratedSerializer<AFARegistrationResultRequest> {

    @NotNull
    public static final AFARegistrationResultRequest$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: ю044Eю044E044Eюю, reason: contains not printable characters */
    public static int f474044E044E044E = 1;

    /* JADX INFO: renamed from: ю044Eююю044Eю, reason: contains not printable characters */
    public static int f475044E044E = 2;

    /* JADX INFO: renamed from: юю044Eюю044Eю, reason: contains not printable characters */
    public static int f476044E044E = 0;

    /* JADX INFO: renamed from: ююю044E044Eюю, reason: contains not printable characters */
    public static int f477044E044E = 67;

    static {
        AFARegistrationResultRequest$$serializer aFARegistrationResultRequest$$serializer = new AFARegistrationResultRequest$$serializer();
        INSTANCE = aFARegistrationResultRequest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("afa_registration_result_request", aFARegistrationResultRequest$$serializer, 1);
        if (((m932044E044E044E044E() + f474044E044E044E) * m932044E044E044E044E()) % f475044E044E != f476044E044E) {
            f477044E044E = 11;
            f476044E044E = m932044E044E044E044E();
        }
        pluginGeneratedSerialDescriptor.addElement("data", false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i = f477044E044E;
        if ((i * (f474044E044E044E + i)) % f475044E044E != 0) {
            f477044E044E = m932044E044E044E044E();
            f476044E044E = 71;
        }
    }

    private AFARegistrationResultRequest$$serializer() {
    }

    /* JADX INFO: renamed from: ю044E044E044E044Eюю, reason: contains not printable characters */
    public static int m932044E044E044E044E() {
        return 49;
    }

    /* JADX INFO: renamed from: ю044E044Eюю044Eю, reason: contains not printable characters */
    public static int m933044E044E044E() {
        return 1;
    }

    /* JADX INFO: renamed from: юю044E044E044Eюю, reason: contains not printable characters */
    public static int m934044E044E044E() {
        return 2;
    }

    /* JADX INFO: renamed from: ююююю044Eю, reason: contains not printable characters */
    public static int m935044E() {
        return 0;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int i = f477044E044E;
        if ((i * (f474044E044E044E + i)) % f475044E044E != 0) {
            f477044E044E = m932044E044E044E044E();
            f476044E044E = 91;
        }
        int i2 = f477044E044E;
        if (((f474044E044E044E + i2) * i2) % m934044E044E044E() != m935044E()) {
            f477044E044E = m932044E044E044E044E();
            f476044E044E = 47;
        }
        return new KSerializer[]{AFARegistrationResultRequest$Data$$serializer.INSTANCE};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public AFARegistrationResultRequest deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeSerializableElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        if (((m932044E044E044E044E() + f474044E044E044E) * m932044E044E044E044E()) % f475044E044E != f476044E044E) {
            f477044E044E = 86;
            f476044E044E = m932044E044E044E044E();
        }
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i = 1;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationResultRequest$Data$$serializer.INSTANCE, (Object) null);
        } else {
            objDecodeSerializableElement = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else {
                    if (iDecodeElementIndex != 0) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, AFARegistrationResultRequest$Data$$serializer.INSTANCE, objDecodeSerializableElement);
                    if (((m932044E044E044E044E() + f474044E044E044E) * m932044E044E044E044E()) % f475044E044E != m935044E()) {
                        f477044E044E = m932044E044E044E044E();
                        f476044E044E = m932044E044E044E044E();
                    }
                    i2 = 1;
                }
            }
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new AFARegistrationResultRequest(i, (AFARegistrationResultRequest.Data) objDecodeSerializableElement, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f477044E044E;
        if (((f474044E044E044E + i) * i) % f475044E044E != f476044E044E) {
            if ((i * (m933044E044E044E() + i)) % f475044E044E != 0) {
                f477044E044E = m932044E044E044E044E();
                f476044E044E = 32;
            }
            f477044E044E = 42;
            f476044E044E = m932044E044E044E044E();
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull AFARegistrationResultRequest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int i = f477044E044E;
        int i2 = f474044E044E044E;
        if (((i + i2) * i) % f475044E044E != f476044E044E) {
            f477044E044E = 83;
            f476044E044E = 17;
            if ((83 * (i2 + 83)) % m934044E044E044E() != 0) {
                f477044E044E = 6;
                f476044E044E = m932044E044E044E044E();
            }
        }
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        AFARegistrationResultRequest.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        if (((m932044E044E044E044E() + f474044E044E044E) * m932044E044E044E044E()) % f475044E044E != m935044E()) {
            f477044E044E = m932044E044E044E044E();
            f474044E044E044E = 78;
        }
        int i = f477044E044E;
        if ((i * (f474044E044E044E + i)) % m934044E044E044E() != 0) {
            f477044E044E = 11;
            f474044E044E044E = 33;
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m936deserialize(Decoder decoder) {
        int i = f477044E044E;
        int i2 = f474044E044E044E;
        int i3 = f475044E044E;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f477044E044E = m932044E044E044E044E();
            f476044E044E = m932044E044E044E044E();
        }
        if (i4 != f476044E044E) {
            f477044E044E = 42;
            f476044E044E = m932044E044E044E044E();
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f477044E044E;
        int i2 = f474044E044E044E;
        int i3 = i + i2;
        if (((i2 + i) * i) % m934044E044E044E() != f476044E044E) {
            f477044E044E = 82;
            f476044E044E = 6;
        }
        if ((i3 * f477044E044E) % m934044E044E044E() != f476044E044E) {
            f477044E044E = 38;
            f476044E044E = m932044E044E044E044E();
        }
        serialize(encoder, (AFARegistrationResultRequest) obj);
    }
}
