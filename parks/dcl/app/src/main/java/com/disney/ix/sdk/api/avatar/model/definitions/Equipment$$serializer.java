package com.disney.ix.sdk.api.avatar.model.definitions;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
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

/* JADX INFO: compiled from: Equipment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/disney/ix/sdk/api/avatar/model/definitions/Equipment.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class Equipment$$serializer implements GeneratedSerializer<Equipment> {
    public static final Equipment$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Equipment$$serializer equipment$$serializer = new Equipment$$serializer();
        INSTANCE = equipment$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.disney.ix.sdk.api.avatar.model.definitions.Equipment", equipment$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement(AnalyticsConstants.BACK_ACTION, true);
        pluginGeneratedSerialDescriptor.addElement("bottom", false);
        pluginGeneratedSerialDescriptor.addElement("eyeWear", true);
        pluginGeneratedSerialDescriptor.addElement("hat", true);
        pluginGeneratedSerialDescriptor.addElement("leftHandItem", true);
        pluginGeneratedSerialDescriptor.addElement("rightHandItem", true);
        pluginGeneratedSerialDescriptor.addElement("shoes", false);
        pluginGeneratedSerialDescriptor.addElement("top", false);
        pluginGeneratedSerialDescriptor.addElement("costume", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Equipment$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(itemDefinition$$serializer), itemDefinition$$serializer, BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), BuiltinSerializersKt.getNullable(itemDefinition$$serializer), itemDefinition$$serializer, itemDefinition$$serializer, BuiltinSerializersKt.getNullable(itemDefinition$$serializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Equipment deserialize(Decoder decoder) {
        int i;
        ItemDefinition itemDefinition;
        ItemDefinition itemDefinition2;
        ItemDefinition itemDefinition3;
        ItemDefinition itemDefinition4;
        ItemDefinition itemDefinition5;
        ItemDefinition itemDefinition6;
        ItemDefinition itemDefinition7;
        ItemDefinition itemDefinition8;
        ItemDefinition itemDefinition9;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i2 = 7;
        ItemDefinition itemDefinition10 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            ItemDefinition$$serializer itemDefinition$$serializer = ItemDefinition$$serializer.INSTANCE;
            ItemDefinition itemDefinition11 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition12 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition13 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition14 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition15 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition16 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition17 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 6, itemDefinition$$serializer, null);
            ItemDefinition itemDefinition18 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 7, itemDefinition$$serializer, null);
            itemDefinition2 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, itemDefinition$$serializer, null);
            itemDefinition = itemDefinition18;
            itemDefinition3 = itemDefinition17;
            itemDefinition4 = itemDefinition16;
            itemDefinition9 = itemDefinition14;
            i = 511;
            itemDefinition5 = itemDefinition15;
            itemDefinition8 = itemDefinition13;
            itemDefinition7 = itemDefinition12;
            itemDefinition6 = itemDefinition11;
        } else {
            boolean z = true;
            int i3 = 0;
            ItemDefinition itemDefinition19 = null;
            ItemDefinition itemDefinition20 = null;
            ItemDefinition itemDefinition21 = null;
            ItemDefinition itemDefinition22 = null;
            ItemDefinition itemDefinition23 = null;
            ItemDefinition itemDefinition24 = null;
            ItemDefinition itemDefinition25 = null;
            ItemDefinition itemDefinition26 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        break;
                    case 0:
                        itemDefinition10 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 0, ItemDefinition$$serializer.INSTANCE, itemDefinition10);
                        i3 |= 1;
                        i2 = 7;
                        break;
                    case 1:
                        itemDefinition24 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 1, ItemDefinition$$serializer.INSTANCE, itemDefinition24);
                        i3 |= 2;
                        i2 = 7;
                        break;
                    case 2:
                        itemDefinition25 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, ItemDefinition$$serializer.INSTANCE, itemDefinition25);
                        i3 |= 4;
                        i2 = 7;
                        break;
                    case 3:
                        itemDefinition26 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, ItemDefinition$$serializer.INSTANCE, itemDefinition26);
                        i3 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        itemDefinition23 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, ItemDefinition$$serializer.INSTANCE, itemDefinition23);
                        i3 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        itemDefinition22 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, ItemDefinition$$serializer.INSTANCE, itemDefinition22);
                        i3 |= 32;
                        i2 = 7;
                        break;
                    case 6:
                        itemDefinition21 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 6, ItemDefinition$$serializer.INSTANCE, itemDefinition21);
                        i3 |= 64;
                        break;
                    case 7:
                        itemDefinition19 = (ItemDefinition) compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, i2, ItemDefinition$$serializer.INSTANCE, itemDefinition19);
                        i3 |= 128;
                        break;
                    case 8:
                        itemDefinition20 = (ItemDefinition) compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, ItemDefinition$$serializer.INSTANCE, itemDefinition20);
                        i3 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i3;
            itemDefinition = itemDefinition19;
            itemDefinition2 = itemDefinition20;
            itemDefinition3 = itemDefinition21;
            itemDefinition4 = itemDefinition22;
            itemDefinition5 = itemDefinition23;
            itemDefinition6 = itemDefinition10;
            itemDefinition7 = itemDefinition24;
            itemDefinition8 = itemDefinition25;
            itemDefinition9 = itemDefinition26;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new Equipment(i, itemDefinition6, itemDefinition7, itemDefinition8, itemDefinition9, itemDefinition5, itemDefinition4, itemDefinition3, itemDefinition, itemDefinition2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Equipment value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        Equipment.write$Self$ix_container_sdk_release(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
