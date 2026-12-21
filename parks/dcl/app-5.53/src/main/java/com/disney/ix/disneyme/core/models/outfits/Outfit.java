package com.disney.ix.disneyme.core.models.outfits;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.disneyme.core.models.dna.Equipment;
import com.disney.ix.disneyme.core.models.dna.Equipment$$serializer;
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

/* JADX INFO: compiled from: Outfit.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/disney/ix/disneyme/core/models/outfits/Outfit;", "", "", "outfitId", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "equipment", "<init>", "(Ljava/lang/String;Lcom/disney/ix/disneyme/core/models/dna/Equipment;)V", "", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/disney/ix/disneyme/core/models/dna/Equipment;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_disneyme_core_release", "(Lcom/disney/ix/disneyme/core/models/outfits/Outfit;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOutfitId", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "getEquipment", "()Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "Companion", "$serializer", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class Outfit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Equipment equipment;
    private final String outfitId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Outfit)) {
            return false;
        }
        Outfit outfit = (Outfit) other;
        return Intrinsics.areEqual(this.outfitId, outfit.outfitId) && Intrinsics.areEqual(this.equipment, outfit.equipment);
    }

    public int hashCode() {
        return (this.outfitId.hashCode() * 31) + this.equipment.hashCode();
    }

    public String toString() {
        return "Outfit(outfitId=" + this.outfitId + ", equipment=" + this.equipment + ")";
    }

    /* JADX INFO: compiled from: Outfit.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/disneyme/core/models/outfits/Outfit$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/disneyme/core/models/outfits/Outfit;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Outfit> serializer() {
            return Outfit$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Outfit(int i, String str, Equipment equipment, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, Outfit$$serializer.INSTANCE.getDescriptor());
        }
        this.outfitId = str;
        this.equipment = equipment;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_disneyme_core_release(Outfit self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.outfitId);
        output.encodeSerializableElement(serialDesc, 1, Equipment$$serializer.INSTANCE, self.equipment);
    }

    public Outfit(String str, Equipment equipment) {
        Intrinsics.checkNotNullParameter(str, "outfitId");
        Intrinsics.checkNotNullParameter(equipment, "equipment");
        this.outfitId = str;
        this.equipment = equipment;
    }

    public final String getOutfitId() {
        return this.outfitId;
    }

    public final Equipment getEquipment() {
        return this.equipment;
    }
}
