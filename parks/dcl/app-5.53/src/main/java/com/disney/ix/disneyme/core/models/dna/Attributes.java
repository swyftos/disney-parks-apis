package com.disney.ix.disneyme.core.models.dna;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b.\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b/\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b0\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b1\u0010+R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b2\u0010+R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b3\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b4\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b5\u0010+R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b6\u0010+R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b7\u0010+¨\u0006:"}, d2 = {"Lcom/disney/ix/disneyme/core/models/dna/Attributes;", "", "Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "eyeColor", "eyeStyle", "eyebrowColor", "eyebrowStyle", "faceStyle", "facialHairColor", "facialHairStyle", "hairColor", "hairStyle", "lipColor", "mouth", "nose", "skinColor", "<init>", "(Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_disneyme_core_release", "(Lcom/disney/ix/disneyme/core/models/dna/Attributes;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "getEyeColor", "()Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "getEyeStyle", "getEyebrowColor", "getEyebrowStyle", "getFaceStyle", "getFacialHairColor", "getFacialHairStyle", "getHairColor", "getHairStyle", "getLipColor", "getMouth", "getNose", "getSkinColor", "Companion", "$serializer", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class Attributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DnaItemDefinition eyeColor;
    private final DnaItemDefinition eyeStyle;
    private final DnaItemDefinition eyebrowColor;
    private final DnaItemDefinition eyebrowStyle;
    private final DnaItemDefinition faceStyle;
    private final DnaItemDefinition facialHairColor;
    private final DnaItemDefinition facialHairStyle;
    private final DnaItemDefinition hairColor;
    private final DnaItemDefinition hairStyle;
    private final DnaItemDefinition lipColor;
    private final DnaItemDefinition mouth;
    private final DnaItemDefinition nose;
    private final DnaItemDefinition skinColor;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attributes)) {
            return false;
        }
        Attributes attributes = (Attributes) other;
        return Intrinsics.areEqual(this.eyeColor, attributes.eyeColor) && Intrinsics.areEqual(this.eyeStyle, attributes.eyeStyle) && Intrinsics.areEqual(this.eyebrowColor, attributes.eyebrowColor) && Intrinsics.areEqual(this.eyebrowStyle, attributes.eyebrowStyle) && Intrinsics.areEqual(this.faceStyle, attributes.faceStyle) && Intrinsics.areEqual(this.facialHairColor, attributes.facialHairColor) && Intrinsics.areEqual(this.facialHairStyle, attributes.facialHairStyle) && Intrinsics.areEqual(this.hairColor, attributes.hairColor) && Intrinsics.areEqual(this.hairStyle, attributes.hairStyle) && Intrinsics.areEqual(this.lipColor, attributes.lipColor) && Intrinsics.areEqual(this.mouth, attributes.mouth) && Intrinsics.areEqual(this.nose, attributes.nose) && Intrinsics.areEqual(this.skinColor, attributes.skinColor);
    }

    public int hashCode() {
        int iHashCode = ((this.eyeColor.hashCode() * 31) + this.eyeStyle.hashCode()) * 31;
        DnaItemDefinition dnaItemDefinition = this.eyebrowColor;
        int iHashCode2 = (iHashCode + (dnaItemDefinition == null ? 0 : dnaItemDefinition.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition2 = this.eyebrowStyle;
        int iHashCode3 = (iHashCode2 + (dnaItemDefinition2 == null ? 0 : dnaItemDefinition2.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition3 = this.faceStyle;
        int iHashCode4 = (iHashCode3 + (dnaItemDefinition3 == null ? 0 : dnaItemDefinition3.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition4 = this.facialHairColor;
        int iHashCode5 = (iHashCode4 + (dnaItemDefinition4 == null ? 0 : dnaItemDefinition4.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition5 = this.facialHairStyle;
        int iHashCode6 = (((((iHashCode5 + (dnaItemDefinition5 == null ? 0 : dnaItemDefinition5.hashCode())) * 31) + this.hairColor.hashCode()) * 31) + this.hairStyle.hashCode()) * 31;
        DnaItemDefinition dnaItemDefinition6 = this.lipColor;
        return ((((((iHashCode6 + (dnaItemDefinition6 != null ? dnaItemDefinition6.hashCode() : 0)) * 31) + this.mouth.hashCode()) * 31) + this.nose.hashCode()) * 31) + this.skinColor.hashCode();
    }

    public String toString() {
        return "Attributes(eyeColor=" + this.eyeColor + ", eyeStyle=" + this.eyeStyle + ", eyebrowColor=" + this.eyebrowColor + ", eyebrowStyle=" + this.eyebrowStyle + ", faceStyle=" + this.faceStyle + ", facialHairColor=" + this.facialHairColor + ", facialHairStyle=" + this.facialHairStyle + ", hairColor=" + this.hairColor + ", hairStyle=" + this.hairStyle + ", lipColor=" + this.lipColor + ", mouth=" + this.mouth + ", nose=" + this.nose + ", skinColor=" + this.skinColor + ")";
    }

    /* JADX INFO: compiled from: Attributes.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/disneyme/core/models/dna/Attributes$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/disneyme/core/models/dna/Attributes;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Attributes> serializer() {
            return Attributes$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Attributes(int i, DnaItemDefinition dnaItemDefinition, DnaItemDefinition dnaItemDefinition2, DnaItemDefinition dnaItemDefinition3, DnaItemDefinition dnaItemDefinition4, DnaItemDefinition dnaItemDefinition5, DnaItemDefinition dnaItemDefinition6, DnaItemDefinition dnaItemDefinition7, DnaItemDefinition dnaItemDefinition8, DnaItemDefinition dnaItemDefinition9, DnaItemDefinition dnaItemDefinition10, DnaItemDefinition dnaItemDefinition11, DnaItemDefinition dnaItemDefinition12, DnaItemDefinition dnaItemDefinition13, SerializationConstructorMarker serializationConstructorMarker) {
        if (7555 != (i & 7555)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7555, Attributes$$serializer.INSTANCE.getDescriptor());
        }
        this.eyeColor = dnaItemDefinition;
        this.eyeStyle = dnaItemDefinition2;
        if ((i & 4) == 0) {
            this.eyebrowColor = null;
        } else {
            this.eyebrowColor = dnaItemDefinition3;
        }
        if ((i & 8) == 0) {
            this.eyebrowStyle = null;
        } else {
            this.eyebrowStyle = dnaItemDefinition4;
        }
        if ((i & 16) == 0) {
            this.faceStyle = null;
        } else {
            this.faceStyle = dnaItemDefinition5;
        }
        if ((i & 32) == 0) {
            this.facialHairColor = null;
        } else {
            this.facialHairColor = dnaItemDefinition6;
        }
        if ((i & 64) == 0) {
            this.facialHairStyle = null;
        } else {
            this.facialHairStyle = dnaItemDefinition7;
        }
        this.hairColor = dnaItemDefinition8;
        this.hairStyle = dnaItemDefinition9;
        if ((i & 512) == 0) {
            this.lipColor = null;
        } else {
            this.lipColor = dnaItemDefinition10;
        }
        this.mouth = dnaItemDefinition11;
        this.nose = dnaItemDefinition12;
        this.skinColor = dnaItemDefinition13;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_disneyme_core_release(Attributes self, CompositeEncoder output, SerialDescriptor serialDesc) {
        DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 0, dnaItemDefinition$$serializer, self.eyeColor);
        output.encodeSerializableElement(serialDesc, 1, dnaItemDefinition$$serializer, self.eyeStyle);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.eyebrowColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, dnaItemDefinition$$serializer, self.eyebrowColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.eyebrowStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, dnaItemDefinition$$serializer, self.eyebrowStyle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.faceStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, dnaItemDefinition$$serializer, self.faceStyle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.facialHairColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, dnaItemDefinition$$serializer, self.facialHairColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.facialHairStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, dnaItemDefinition$$serializer, self.facialHairStyle);
        }
        output.encodeSerializableElement(serialDesc, 7, dnaItemDefinition$$serializer, self.hairColor);
        output.encodeSerializableElement(serialDesc, 8, dnaItemDefinition$$serializer, self.hairStyle);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.lipColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, dnaItemDefinition$$serializer, self.lipColor);
        }
        output.encodeSerializableElement(serialDesc, 10, dnaItemDefinition$$serializer, self.mouth);
        output.encodeSerializableElement(serialDesc, 11, dnaItemDefinition$$serializer, self.nose);
        output.encodeSerializableElement(serialDesc, 12, dnaItemDefinition$$serializer, self.skinColor);
    }

    public Attributes(DnaItemDefinition dnaItemDefinition, DnaItemDefinition dnaItemDefinition2, DnaItemDefinition dnaItemDefinition3, DnaItemDefinition dnaItemDefinition4, DnaItemDefinition dnaItemDefinition5, DnaItemDefinition dnaItemDefinition6, DnaItemDefinition dnaItemDefinition7, DnaItemDefinition dnaItemDefinition8, DnaItemDefinition dnaItemDefinition9, DnaItemDefinition dnaItemDefinition10, DnaItemDefinition dnaItemDefinition11, DnaItemDefinition dnaItemDefinition12, DnaItemDefinition dnaItemDefinition13) {
        Intrinsics.checkNotNullParameter(dnaItemDefinition, "eyeColor");
        Intrinsics.checkNotNullParameter(dnaItemDefinition2, "eyeStyle");
        Intrinsics.checkNotNullParameter(dnaItemDefinition8, "hairColor");
        Intrinsics.checkNotNullParameter(dnaItemDefinition9, "hairStyle");
        Intrinsics.checkNotNullParameter(dnaItemDefinition11, "mouth");
        Intrinsics.checkNotNullParameter(dnaItemDefinition12, "nose");
        Intrinsics.checkNotNullParameter(dnaItemDefinition13, "skinColor");
        this.eyeColor = dnaItemDefinition;
        this.eyeStyle = dnaItemDefinition2;
        this.eyebrowColor = dnaItemDefinition3;
        this.eyebrowStyle = dnaItemDefinition4;
        this.faceStyle = dnaItemDefinition5;
        this.facialHairColor = dnaItemDefinition6;
        this.facialHairStyle = dnaItemDefinition7;
        this.hairColor = dnaItemDefinition8;
        this.hairStyle = dnaItemDefinition9;
        this.lipColor = dnaItemDefinition10;
        this.mouth = dnaItemDefinition11;
        this.nose = dnaItemDefinition12;
        this.skinColor = dnaItemDefinition13;
    }

    public final DnaItemDefinition getEyeColor() {
        return this.eyeColor;
    }

    public final DnaItemDefinition getEyeStyle() {
        return this.eyeStyle;
    }

    public final DnaItemDefinition getEyebrowColor() {
        return this.eyebrowColor;
    }

    public final DnaItemDefinition getEyebrowStyle() {
        return this.eyebrowStyle;
    }

    public final DnaItemDefinition getFaceStyle() {
        return this.faceStyle;
    }

    public final DnaItemDefinition getFacialHairColor() {
        return this.facialHairColor;
    }

    public final DnaItemDefinition getFacialHairStyle() {
        return this.facialHairStyle;
    }

    public final DnaItemDefinition getHairColor() {
        return this.hairColor;
    }

    public final DnaItemDefinition getHairStyle() {
        return this.hairStyle;
    }

    public final DnaItemDefinition getLipColor() {
        return this.lipColor;
    }

    public final DnaItemDefinition getMouth() {
        return this.mouth;
    }

    public final DnaItemDefinition getNose() {
        return this.nose;
    }

    public final DnaItemDefinition getSkinColor() {
        return this.skinColor;
    }
}
