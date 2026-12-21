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

/* JADX INFO: compiled from: Equipment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b*\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b+\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b,\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b.\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b/\u0010'¨\u00062"}, d2 = {"Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "", "Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "top", "back", "bottom", "eyeWear", "rightHandItem", "leftHandItem", "hat", "shoes", "costume", "<init>", "(Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_disneyme_core_release", "(Lcom/disney/ix/disneyme/core/models/dna/Equipment;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "getTop", "()Lcom/disney/ix/disneyme/core/models/dna/DnaItemDefinition;", "getBack", "getBottom", "getEyeWear", "getRightHandItem", "getLeftHandItem", "getHat", "getShoes", "getCostume", "Companion", "$serializer", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class Equipment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DnaItemDefinition back;
    private final DnaItemDefinition bottom;
    private final DnaItemDefinition costume;
    private final DnaItemDefinition eyeWear;
    private final DnaItemDefinition hat;
    private final DnaItemDefinition leftHandItem;
    private final DnaItemDefinition rightHandItem;
    private final DnaItemDefinition shoes;
    private final DnaItemDefinition top;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Equipment)) {
            return false;
        }
        Equipment equipment = (Equipment) other;
        return Intrinsics.areEqual(this.top, equipment.top) && Intrinsics.areEqual(this.back, equipment.back) && Intrinsics.areEqual(this.bottom, equipment.bottom) && Intrinsics.areEqual(this.eyeWear, equipment.eyeWear) && Intrinsics.areEqual(this.rightHandItem, equipment.rightHandItem) && Intrinsics.areEqual(this.leftHandItem, equipment.leftHandItem) && Intrinsics.areEqual(this.hat, equipment.hat) && Intrinsics.areEqual(this.shoes, equipment.shoes) && Intrinsics.areEqual(this.costume, equipment.costume);
    }

    public int hashCode() {
        int iHashCode = this.top.hashCode() * 31;
        DnaItemDefinition dnaItemDefinition = this.back;
        int iHashCode2 = (((iHashCode + (dnaItemDefinition == null ? 0 : dnaItemDefinition.hashCode())) * 31) + this.bottom.hashCode()) * 31;
        DnaItemDefinition dnaItemDefinition2 = this.eyeWear;
        int iHashCode3 = (iHashCode2 + (dnaItemDefinition2 == null ? 0 : dnaItemDefinition2.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition3 = this.rightHandItem;
        int iHashCode4 = (iHashCode3 + (dnaItemDefinition3 == null ? 0 : dnaItemDefinition3.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition4 = this.leftHandItem;
        int iHashCode5 = (iHashCode4 + (dnaItemDefinition4 == null ? 0 : dnaItemDefinition4.hashCode())) * 31;
        DnaItemDefinition dnaItemDefinition5 = this.hat;
        int iHashCode6 = (((iHashCode5 + (dnaItemDefinition5 == null ? 0 : dnaItemDefinition5.hashCode())) * 31) + this.shoes.hashCode()) * 31;
        DnaItemDefinition dnaItemDefinition6 = this.costume;
        return iHashCode6 + (dnaItemDefinition6 != null ? dnaItemDefinition6.hashCode() : 0);
    }

    public String toString() {
        return "Equipment(top=" + this.top + ", back=" + this.back + ", bottom=" + this.bottom + ", eyeWear=" + this.eyeWear + ", rightHandItem=" + this.rightHandItem + ", leftHandItem=" + this.leftHandItem + ", hat=" + this.hat + ", shoes=" + this.shoes + ", costume=" + this.costume + ")";
    }

    /* JADX INFO: compiled from: Equipment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/disneyme/core/models/dna/Equipment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Equipment> serializer() {
            return Equipment$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Equipment(int i, DnaItemDefinition dnaItemDefinition, DnaItemDefinition dnaItemDefinition2, DnaItemDefinition dnaItemDefinition3, DnaItemDefinition dnaItemDefinition4, DnaItemDefinition dnaItemDefinition5, DnaItemDefinition dnaItemDefinition6, DnaItemDefinition dnaItemDefinition7, DnaItemDefinition dnaItemDefinition8, DnaItemDefinition dnaItemDefinition9, SerializationConstructorMarker serializationConstructorMarker) {
        if (133 != (i & 133)) {
            PluginExceptionsKt.throwMissingFieldException(i, 133, Equipment$$serializer.INSTANCE.getDescriptor());
        }
        this.top = dnaItemDefinition;
        if ((i & 2) == 0) {
            this.back = null;
        } else {
            this.back = dnaItemDefinition2;
        }
        this.bottom = dnaItemDefinition3;
        if ((i & 8) == 0) {
            this.eyeWear = null;
        } else {
            this.eyeWear = dnaItemDefinition4;
        }
        if ((i & 16) == 0) {
            this.rightHandItem = null;
        } else {
            this.rightHandItem = dnaItemDefinition5;
        }
        if ((i & 32) == 0) {
            this.leftHandItem = null;
        } else {
            this.leftHandItem = dnaItemDefinition6;
        }
        if ((i & 64) == 0) {
            this.hat = null;
        } else {
            this.hat = dnaItemDefinition7;
        }
        this.shoes = dnaItemDefinition8;
        if ((i & 256) == 0) {
            this.costume = null;
        } else {
            this.costume = dnaItemDefinition9;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_disneyme_core_release(Equipment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        DnaItemDefinition$$serializer dnaItemDefinition$$serializer = DnaItemDefinition$$serializer.INSTANCE;
        output.encodeSerializableElement(serialDesc, 0, dnaItemDefinition$$serializer, self.top);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.back != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, dnaItemDefinition$$serializer, self.back);
        }
        output.encodeSerializableElement(serialDesc, 2, dnaItemDefinition$$serializer, self.bottom);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.eyeWear != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, dnaItemDefinition$$serializer, self.eyeWear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.rightHandItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, dnaItemDefinition$$serializer, self.rightHandItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.leftHandItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, dnaItemDefinition$$serializer, self.leftHandItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.hat != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, dnaItemDefinition$$serializer, self.hat);
        }
        output.encodeSerializableElement(serialDesc, 7, dnaItemDefinition$$serializer, self.shoes);
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.costume == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, dnaItemDefinition$$serializer, self.costume);
    }

    public Equipment(DnaItemDefinition dnaItemDefinition, DnaItemDefinition dnaItemDefinition2, DnaItemDefinition dnaItemDefinition3, DnaItemDefinition dnaItemDefinition4, DnaItemDefinition dnaItemDefinition5, DnaItemDefinition dnaItemDefinition6, DnaItemDefinition dnaItemDefinition7, DnaItemDefinition dnaItemDefinition8, DnaItemDefinition dnaItemDefinition9) {
        Intrinsics.checkNotNullParameter(dnaItemDefinition, "top");
        Intrinsics.checkNotNullParameter(dnaItemDefinition3, "bottom");
        Intrinsics.checkNotNullParameter(dnaItemDefinition8, "shoes");
        this.top = dnaItemDefinition;
        this.back = dnaItemDefinition2;
        this.bottom = dnaItemDefinition3;
        this.eyeWear = dnaItemDefinition4;
        this.rightHandItem = dnaItemDefinition5;
        this.leftHandItem = dnaItemDefinition6;
        this.hat = dnaItemDefinition7;
        this.shoes = dnaItemDefinition8;
        this.costume = dnaItemDefinition9;
    }

    public /* synthetic */ Equipment(DnaItemDefinition dnaItemDefinition, DnaItemDefinition dnaItemDefinition2, DnaItemDefinition dnaItemDefinition3, DnaItemDefinition dnaItemDefinition4, DnaItemDefinition dnaItemDefinition5, DnaItemDefinition dnaItemDefinition6, DnaItemDefinition dnaItemDefinition7, DnaItemDefinition dnaItemDefinition8, DnaItemDefinition dnaItemDefinition9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dnaItemDefinition, (i & 2) != 0 ? null : dnaItemDefinition2, dnaItemDefinition3, (i & 8) != 0 ? null : dnaItemDefinition4, (i & 16) != 0 ? null : dnaItemDefinition5, (i & 32) != 0 ? null : dnaItemDefinition6, (i & 64) != 0 ? null : dnaItemDefinition7, dnaItemDefinition8, (i & 256) != 0 ? null : dnaItemDefinition9);
    }

    public final DnaItemDefinition getTop() {
        return this.top;
    }

    public final DnaItemDefinition getBack() {
        return this.back;
    }

    public final DnaItemDefinition getBottom() {
        return this.bottom;
    }

    public final DnaItemDefinition getEyeWear() {
        return this.eyeWear;
    }

    public final DnaItemDefinition getRightHandItem() {
        return this.rightHandItem;
    }

    public final DnaItemDefinition getLeftHandItem() {
        return this.leftHandItem;
    }

    public final DnaItemDefinition getHat() {
        return this.hat;
    }

    public final DnaItemDefinition getShoes() {
        return this.shoes;
    }
}
