package com.coroutines.auth.webauthn;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/auth/webauthn/PublicKeyCredentialRpEntity.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/auth/webauthn/PublicKeyCredentialRpEntity;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class PublicKeyCredentialRpEntity$$serializer implements GeneratedSerializer<PublicKeyCredentialRpEntity> {

    @NotNull
    public static final PublicKeyCredentialRpEntity$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: г0433ггг04330433, reason: contains not printable characters */
    public static int f649043304330433 = 48;

    /* JADX INFO: renamed from: гг04330433г04330433, reason: contains not printable characters */
    public static int f6500433043304330433 = 1;

    /* JADX INFO: renamed from: гг0433гг04330433, reason: contains not printable characters */
    public static int f651043304330433 = 0;

    /* JADX INFO: renamed from: ггг0433г04330433, reason: contains not printable characters */
    public static int f652043304330433 = 2;

    static {
        PublicKeyCredentialRpEntity$$serializer publicKeyCredentialRpEntity$$serializer = new PublicKeyCredentialRpEntity$$serializer();
        INSTANCE = publicKeyCredentialRpEntity$$serializer;
        int i = f649043304330433;
        if (((f6500433043304330433 + i) * i) % f652043304330433 != f651043304330433) {
            f649043304330433 = m10540433043304330433();
            f651043304330433 = m10540433043304330433();
        }
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.auth.webauthn.PublicKeyCredentialRpEntity", publicKeyCredentialRpEntity$$serializer, 2);
        int i2 = f649043304330433;
        if ((i2 * (m10530433043304330433() + i2)) % f652043304330433 != 0) {
            f649043304330433 = 84;
            f651043304330433 = 43;
        }
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement(DistributedTracing.NR_ID_ATTRIBUTE, false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PublicKeyCredentialRpEntity$$serializer() {
    }

    /* JADX INFO: renamed from: г043304330433г04330433, reason: contains not printable characters */
    public static int m105204330433043304330433() {
        return 2;
    }

    /* JADX INFO: renamed from: г04330433гг04330433, reason: contains not printable characters */
    public static int m10530433043304330433() {
        return 1;
    }

    /* JADX INFO: renamed from: г0433г0433г04330433, reason: contains not printable characters */
    public static int m10540433043304330433() {
        return 65;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        int iM10540433043304330433 = m10540433043304330433();
        if ((iM10540433043304330433 * (f6500433043304330433 + iM10540433043304330433)) % f652043304330433 != 0) {
            f649043304330433 = m10540433043304330433();
            f651043304330433 = 78;
        }
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, BuiltinSerializersKt.getNullable(stringSerializer)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public PublicKeyCredentialRpEntity deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        String strDecodeStringElement;
        Object objDecodeNullableSerializableElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
            int i2 = f649043304330433;
            if ((i2 * (f6500433043304330433 + i2)) % f652043304330433 != 0) {
                f649043304330433 = m10540433043304330433();
                f651043304330433 = 87;
            }
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, (Object) null);
            i = 3;
        } else {
            boolean z = true;
            int i3 = 0;
            strDecodeStringElement = null;
            Object objDecodeNullableSerializableElement2 = null;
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
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                    if (((f649043304330433 + m10530433043304330433()) * f649043304330433) % f652043304330433 != f651043304330433) {
                        f649043304330433 = m10540433043304330433();
                        f651043304330433 = m10540433043304330433();
                    }
                    i3 |= 2;
                }
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement2;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new PublicKeyCredentialRpEntity(i, strDecodeStringElement, (String) objDecodeNullableSerializableElement, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        int i = f649043304330433;
        int i2 = f6500433043304330433;
        int i3 = f652043304330433;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f651043304330433;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f649043304330433 = 51;
                f651043304330433 = m10540433043304330433();
            }
            f649043304330433 = m10540433043304330433();
            f651043304330433 = m10540433043304330433();
        }
        return descriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull PublicKeyCredentialRpEntity value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        int iM10540433043304330433 = m10540433043304330433();
        if ((iM10540433043304330433 * (f6500433043304330433 + iM10540433043304330433)) % f652043304330433 != 0) {
            f649043304330433 = 25;
            f651043304330433 = 64;
        }
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        PublicKeyCredentialRpEntity.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int iM10540433043304330434 = m10540433043304330433();
        if ((iM10540433043304330434 * (m10530433043304330433() + iM10540433043304330434)) % f652043304330433 != 0) {
            f649043304330433 = 73;
            f651043304330433 = 94;
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        if (((f649043304330433 + m10530433043304330433()) * f649043304330433) % f652043304330433 != f651043304330433) {
            int iM10540433043304330433 = m10540433043304330433();
            f649043304330433 = iM10540433043304330433;
            if (((f6500433043304330433 + iM10540433043304330433) * iM10540433043304330433) % m105204330433043304330433() != f651043304330433) {
                f649043304330433 = m10540433043304330433();
                f651043304330433 = m10540433043304330433();
            }
            f651043304330433 = m10540433043304330433();
        }
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1055deserialize(Decoder decoder) {
        int iM10530433043304330433 = f649043304330433 + m10530433043304330433();
        int i = f649043304330433;
        int i2 = f652043304330433;
        if ((iM10530433043304330433 * i) % i2 != f651043304330433) {
            if ((i * (f6500433043304330433 + i)) % i2 != 0) {
                f649043304330433 = m10540433043304330433();
                f651043304330433 = m10540433043304330433();
            }
            f649043304330433 = m10540433043304330433();
            f651043304330433 = m10540433043304330433();
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f649043304330433;
        if ((i * (f6500433043304330433 + i)) % f652043304330433 != 0) {
            int iM10540433043304330433 = m10540433043304330433();
            f649043304330433 = iM10540433043304330433;
            if ((iM10540433043304330433 * (f6500433043304330433 + iM10540433043304330433)) % f652043304330433 != 0) {
                f649043304330433 = m10540433043304330433();
                f651043304330433 = m10540433043304330433();
            }
            f651043304330433 = 6;
        }
        serialize(encoder, (PublicKeyCredentialRpEntity) obj);
    }
}
