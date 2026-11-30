package com.coroutines.sse.models;

import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/inmobile/sse/models/RootModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/inmobile/sse/models/RootModel;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class RootModel$$serializer implements GeneratedSerializer<RootModel> {

    @NotNull
    public static final RootModel$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    /* JADX INFO: renamed from: р04400440р0440рр, reason: contains not printable characters */
    public static int f805044004400440 = 92;

    /* JADX INFO: renamed from: р0440р04400440рр, reason: contains not printable characters */
    public static int f806044004400440 = 1;

    /* JADX INFO: renamed from: рр044004400440рр, reason: contains not printable characters */
    public static int f807044004400440 = 2;

    /* JADX INFO: renamed from: ррр04400440рр, reason: contains not printable characters */
    public static int f80804400440;

    static {
        RootModel$$serializer rootModel$$serializer = new RootModel$$serializer();
        INSTANCE = rootModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.inmobile.sse.models.RootModel", rootModel$$serializer, 6);
        if (((f805044004400440 + m12130440()) * f805044004400440) % m121104400440() != f80804400440) {
            f805044004400440 = 52;
            f80804400440 = m12100440044004400440();
        }
        pluginGeneratedSerialDescriptor.addElement("root_status_code", false);
        pluginGeneratedSerialDescriptor.addElement("root_status_reason_code", false);
        pluginGeneratedSerialDescriptor.addElement("sdk_version", false);
        pluginGeneratedSerialDescriptor.addElement("root_version", false);
        pluginGeneratedSerialDescriptor.addElement("sigfile_version", false);
        pluginGeneratedSerialDescriptor.addElement("root_list", false);
        descriptor = pluginGeneratedSerialDescriptor;
        int i = f805044004400440;
        if ((i * (f806044004400440 + i)) % f807044004400440 != 0) {
            f805044004400440 = 62;
            f80804400440 = 51;
        }
    }

    private RootModel$$serializer() {
    }

    /* JADX INFO: renamed from: р0440044004400440рр, reason: contains not printable characters */
    public static int m12100440044004400440() {
        return 2;
    }

    /* JADX INFO: renamed from: р0440ррр0440р, reason: contains not printable characters */
    public static int m121104400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рр0440рр0440р, reason: contains not printable characters */
    public static int m121204400440() {
        return 0;
    }

    /* JADX INFO: renamed from: ррррр0440р, reason: contains not printable characters */
    public static int m12130440() {
        return 1;
    }

    @NotNull
    public KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KSerializer<?> nullable = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable2 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable3 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable4 = BuiltinSerializersKt.getNullable(stringSerializer);
        KSerializer<?> nullable5 = BuiltinSerializersKt.getNullable(stringSerializer);
        int i = f805044004400440;
        if (((f806044004400440 + i) * i) % f807044004400440 != f80804400440) {
            f805044004400440 = 68;
            f80804400440 = 82;
        }
        ArrayListSerializer arrayListSerializer = new ArrayListSerializer(stringSerializer);
        int i2 = f805044004400440;
        if ((i2 * (f806044004400440 + i2)) % f807044004400440 != 0) {
            f805044004400440 = m12100440044004400440();
            f80804400440 = m12100440044004400440();
        }
        return new KSerializer[]{nullable, nullable2, nullable3, nullable4, nullable5, BuiltinSerializersKt.getNullable(arrayListSerializer)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    @NotNull
    public RootModel deserialize(@NotNull Decoder decoder) throws UnknownFieldException {
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object objDecodeNullableSerializableElement6;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        boolean z = false;
        Object objDecodeNullableSerializableElement7 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, stringSerializer, (Object) null);
            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new ArrayListSerializer(stringSerializer), (Object) null);
            i = 63;
        } else {
            boolean z2 = true;
            int i2 = 0;
            Object objDecodeNullableSerializableElement8 = null;
            Object objDecodeNullableSerializableElement9 = null;
            Object objDecodeNullableSerializableElement10 = null;
            Object objDecodeNullableSerializableElement11 = null;
            Object objDecodeNullableSerializableElement12 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        int i3 = f805044004400440;
                        if (((f806044004400440 + i3) * i3) % f807044004400440 != f80804400440) {
                            f805044004400440 = 63;
                            f80804400440 = 7;
                        }
                        z2 = z;
                        continue;
                    case 0:
                        z = false;
                        objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, objDecodeNullableSerializableElement11);
                        i2 |= 1;
                        continue;
                    case 1:
                        objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, StringSerializer.INSTANCE, objDecodeNullableSerializableElement7);
                        i2 |= 2;
                        break;
                    case 2:
                        int i4 = f805044004400440;
                        if ((i4 * (f806044004400440 + i4)) % f807044004400440 != 0) {
                            f805044004400440 = 51;
                            f80804400440 = m12100440044004400440();
                        }
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, StringSerializer.INSTANCE, objDecodeNullableSerializableElement8);
                        i2 |= 4;
                        break;
                    case 3:
                        objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, StringSerializer.INSTANCE, objDecodeNullableSerializableElement9);
                        i2 |= 8;
                        break;
                    case 4:
                        objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, objDecodeNullableSerializableElement10);
                        i2 |= 16;
                        break;
                    case 5:
                        objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new ArrayListSerializer(StringSerializer.INSTANCE), objDecodeNullableSerializableElement12);
                        i2 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                z = false;
            }
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement8;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement7;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement9;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement10;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement11;
            objDecodeNullableSerializableElement6 = objDecodeNullableSerializableElement12;
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new RootModel(i, (String) objDecodeNullableSerializableElement5, (String) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement, (String) objDecodeNullableSerializableElement3, (String) objDecodeNullableSerializableElement4, (List) objDecodeNullableSerializableElement6, null);
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        int i = f805044004400440;
        int iM12130440 = m12130440();
        int i2 = f805044004400440;
        if (((f806044004400440 + i2) * i2) % f807044004400440 != f80804400440) {
            f805044004400440 = m12100440044004400440();
            f80804400440 = m12100440044004400440();
        }
        if (((i + iM12130440) * f805044004400440) % m121104400440() != f80804400440) {
            f805044004400440 = m12100440044004400440();
            f80804400440 = 8;
        }
        return pluginGeneratedSerialDescriptor;
    }

    public void serialize(@NotNull Encoder encoder, @NotNull RootModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        RootModel.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        int iM12100440044004400440 = (m12100440044004400440() + f806044004400440) * m12100440044004400440();
        int i = f807044004400440;
        if (iM12100440044004400440 % i != f80804400440) {
            f805044004400440 = 25;
            f80804400440 = 87;
        }
        int i2 = f805044004400440;
        if (((f806044004400440 + i2) * i2) % i != m121204400440()) {
            f805044004400440 = 34;
            f80804400440 = m12100440044004400440();
        }
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @NotNull
    public KSerializer<?>[] typeParametersSerializers() {
        KSerializer<?>[] kSerializerArrTypeParametersSerializers = GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        int i = f805044004400440;
        if ((i * (f806044004400440 + i)) % f807044004400440 != 0) {
            f805044004400440 = 73;
            f80804400440 = m12100440044004400440();
        }
        int i2 = f805044004400440;
        if (((f806044004400440 + i2) * i2) % f807044004400440 != f80804400440) {
            f805044004400440 = m12100440044004400440();
            f80804400440 = 36;
        }
        return kSerializerArrTypeParametersSerializers;
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m1214deserialize(Decoder decoder) {
        int i = f805044004400440;
        if ((i * (f806044004400440 + i)) % m121104400440() != 0) {
            f805044004400440 = 92;
            f80804400440 = 49;
        }
        return deserialize(decoder);
    }

    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        int i = f805044004400440;
        if (((f806044004400440 + i) * i) % f807044004400440 != f80804400440) {
            f805044004400440 = 36;
            f80804400440 = 42;
        }
        serialize(encoder, (RootModel) obj);
    }
}
