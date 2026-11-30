package com.disney.ix.disneyme.core.models.dna;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/disney/ix/disneyme/core/models/dna/Attributes.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/disneyme/core/models/dna/Attributes;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class Attributes$$serializer implements GeneratedSerializer<Attributes> {
    public static final Attributes$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private Attributes$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Attributes$$serializer attributes$$serializer = new Attributes$$serializer();
        INSTANCE = attributes$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.disneyme.core.models.dna.Attributes", attributes$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("eyeColor", false);
        pluginGeneratedSerialDescriptor.addElement("eyeStyle", false);
        pluginGeneratedSerialDescriptor.addElement("eyebrowColor", true);
        pluginGeneratedSerialDescriptor.addElement("eyebrowStyle", true);
        pluginGeneratedSerialDescriptor.addElement("faceStyle", true);
        pluginGeneratedSerialDescriptor.addElement("facialHairColor", true);
        pluginGeneratedSerialDescriptor.addElement("facialHairStyle", true);
        pluginGeneratedSerialDescriptor.addElement("hairColor", false);
        pluginGeneratedSerialDescriptor.addElement("hairStyle", false);
        pluginGeneratedSerialDescriptor.addElement("lipColor", true);
        pluginGeneratedSerialDescriptor.addElement("mouth", false);
        pluginGeneratedSerialDescriptor.addElement("nose", false);
        pluginGeneratedSerialDescriptor.addElement("skinColor", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
        return new KSerializer[]{dnaItemDefinition$$serializer, dnaItemDefinition$$serializer, BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), dnaItemDefinition$$serializer, dnaItemDefinition$$serializer, BuiltinSerializersKt.getNullable(dnaItemDefinition$$serializer), dnaItemDefinition$$serializer, dnaItemDefinition$$serializer, dnaItemDefinition$$serializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Attributes deserialize(Decoder decoder) {
        DnaItemDefinition dnaItemDefinition;
        DnaItemDefinition dnaItemDefinition2;
        DnaItemDefinition dnaItemDefinition3;
        DnaItemDefinition dnaItemDefinition4;
        DnaItemDefinition dnaItemDefinition5;
        DnaItemDefinition dnaItemDefinition6;
        DnaItemDefinition dnaItemDefinition7;
        DnaItemDefinition dnaItemDefinition8;
        DnaItemDefinition dnaItemDefinition9;
        DnaItemDefinition dnaItemDefinition10;
        DnaItemDefinition dnaItemDefinition11;
        DnaItemDefinition dnaItemDefinition12;
        int i;
        DnaItemDefinition dnaItemDefinition13;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
            DnaItemDefinition dnaItemDefinition14 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition15 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition16 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition17 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition18 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition19 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition20 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition21 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition22 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition23 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, dnaItemDefinition$$serializer, null);
            DnaItemDefinition dnaItemDefinition24 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, dnaItemDefinition$$serializer, null);
            dnaItemDefinition2 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, dnaItemDefinition$$serializer, null);
            dnaItemDefinition13 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, dnaItemDefinition$$serializer, null);
            i = 8191;
            dnaItemDefinition3 = dnaItemDefinition24;
            dnaItemDefinition8 = dnaItemDefinition23;
            dnaItemDefinition5 = dnaItemDefinition21;
            dnaItemDefinition6 = dnaItemDefinition20;
            dnaItemDefinition9 = dnaItemDefinition19;
            dnaItemDefinition10 = dnaItemDefinition17;
            dnaItemDefinition4 = dnaItemDefinition22;
            dnaItemDefinition7 = dnaItemDefinition18;
            dnaItemDefinition11 = dnaItemDefinition16;
            dnaItemDefinition12 = dnaItemDefinition15;
            dnaItemDefinition = dnaItemDefinition14;
        } else {
            DnaItemDefinition dnaItemDefinition25 = null;
            DnaItemDefinition dnaItemDefinition26 = null;
            DnaItemDefinition dnaItemDefinition27 = null;
            DnaItemDefinition dnaItemDefinition28 = null;
            DnaItemDefinition dnaItemDefinition29 = null;
            DnaItemDefinition dnaItemDefinition30 = null;
            DnaItemDefinition dnaItemDefinition31 = null;
            DnaItemDefinition dnaItemDefinition32 = null;
            DnaItemDefinition dnaItemDefinition33 = null;
            DnaItemDefinition dnaItemDefinition34 = null;
            DnaItemDefinition dnaItemDefinition35 = null;
            boolean z = true;
            DnaItemDefinition dnaItemDefinition36 = null;
            int i2 = 0;
            DnaItemDefinition dnaItemDefinition37 = null;
            while (z) {
                DnaItemDefinition dnaItemDefinition38 = dnaItemDefinition25;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        dnaItemDefinition25 = dnaItemDefinition38;
                        z = false;
                        i2 = i2;
                        dnaItemDefinition26 = dnaItemDefinition26;
                        break;
                    case 0:
                        dnaItemDefinition25 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition38);
                        i2 |= 1;
                        dnaItemDefinition26 = dnaItemDefinition26;
                        break;
                    case 1:
                        dnaItemDefinition37 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition37);
                        i2 |= 2;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        break;
                    case 2:
                        dnaItemDefinition36 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition36);
                        i2 |= 4;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 3:
                        dnaItemDefinition35 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition35);
                        i2 |= 8;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 4:
                        dnaItemDefinition32 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition32);
                        i2 |= 16;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 5:
                        dnaItemDefinition34 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition34);
                        i2 |= 32;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 6:
                        dnaItemDefinition31 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition31);
                        i2 |= 64;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 7:
                        dnaItemDefinition30 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition30);
                        i2 |= 128;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 8:
                        dnaItemDefinition29 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition29);
                        i2 |= 256;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 9:
                        dnaItemDefinition33 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition33);
                        i2 |= 512;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 10:
                        dnaItemDefinition28 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition28);
                        i2 |= 1024;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 11:
                        dnaItemDefinition27 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition27);
                        i2 |= 2048;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    case 12:
                        dnaItemDefinition26 = (DnaItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, DnaItemDefinition$$serializer.INSTANCE, dnaItemDefinition26);
                        i2 |= 4096;
                        dnaItemDefinition25 = dnaItemDefinition38;
                        dnaItemDefinition37 = dnaItemDefinition37;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            dnaItemDefinition = dnaItemDefinition25;
            dnaItemDefinition2 = dnaItemDefinition27;
            dnaItemDefinition3 = dnaItemDefinition28;
            dnaItemDefinition4 = dnaItemDefinition29;
            dnaItemDefinition5 = dnaItemDefinition30;
            dnaItemDefinition6 = dnaItemDefinition31;
            dnaItemDefinition7 = dnaItemDefinition32;
            dnaItemDefinition8 = dnaItemDefinition33;
            dnaItemDefinition9 = dnaItemDefinition34;
            dnaItemDefinition10 = dnaItemDefinition35;
            dnaItemDefinition11 = dnaItemDefinition36;
            dnaItemDefinition12 = dnaItemDefinition37;
            i = i2;
            dnaItemDefinition13 = dnaItemDefinition26;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Attributes(i, dnaItemDefinition, dnaItemDefinition12, dnaItemDefinition11, dnaItemDefinition10, dnaItemDefinition7, dnaItemDefinition9, dnaItemDefinition6, dnaItemDefinition5, dnaItemDefinition4, dnaItemDefinition8, dnaItemDefinition3, dnaItemDefinition2, dnaItemDefinition13, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Attributes value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Attributes.write$Self$ix_disneyme_core_release(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
