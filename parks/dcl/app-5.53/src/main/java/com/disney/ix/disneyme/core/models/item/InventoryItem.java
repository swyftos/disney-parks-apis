package com.disney.ix.disneyme.core.models.item;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InventoryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221BU\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b%\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u0011\u0010,\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u00100\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/InventoryItem;", "", "", "seen0", "", "awardedAt", "createdAt", FeatureFlag.ID, "inventoryItemId", "itemId", "", "seen", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$ix_disneyme_core_release", "(Lcom/disney/ix/disneyme/core/models/item/InventoryItem;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAwardedAt", "getCreatedAt", "getId", "getInventoryItemId", "getItemId", "Z", "getSeen", "()Z", "Lkotlinx/datetime/Instant;", "getParsedTimestamp", "()Lkotlinx/datetime/Instant;", "parsedTimestamp", "Lkotlinx/datetime/LocalDateTime;", "getLocalDateTime", "()Lkotlinx/datetime/LocalDateTime;", "localDateTime", "Companion", "$serializer", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public final /* data */ class InventoryItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String awardedAt;
    private final String createdAt;
    private final String id;
    private final String inventoryItemId;
    private final String itemId;
    private final boolean seen;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InventoryItem)) {
            return false;
        }
        InventoryItem inventoryItem = (InventoryItem) other;
        return Intrinsics.areEqual(this.awardedAt, inventoryItem.awardedAt) && Intrinsics.areEqual(this.createdAt, inventoryItem.createdAt) && Intrinsics.areEqual(this.id, inventoryItem.id) && Intrinsics.areEqual(this.inventoryItemId, inventoryItem.inventoryItemId) && Intrinsics.areEqual(this.itemId, inventoryItem.itemId) && this.seen == inventoryItem.seen;
    }

    public int hashCode() {
        int iHashCode = this.awardedAt.hashCode() * 31;
        String str = this.createdAt;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.id.hashCode()) * 31;
        String str2 = this.inventoryItemId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.seen);
    }

    public String toString() {
        return "InventoryItem(awardedAt=" + this.awardedAt + ", createdAt=" + this.createdAt + ", id=" + this.id + ", inventoryItemId=" + this.inventoryItemId + ", itemId=" + this.itemId + ", seen=" + this.seen + ")";
    }

    /* JADX INFO: compiled from: InventoryItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/ix/disneyme/core/models/item/InventoryItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;", "ix-disneyme-core_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InventoryItem> serializer() {
            return InventoryItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InventoryItem(int i, String str, String str2, String str3, String str4, String str5, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (37 != (i & 37)) {
            PluginExceptionsKt.throwMissingFieldException(i, 37, InventoryItem$$serializer.INSTANCE.getDescriptor());
        }
        this.awardedAt = str;
        if ((i & 2) == 0) {
            this.createdAt = null;
        } else {
            this.createdAt = str2;
        }
        this.id = str3;
        if ((i & 8) == 0) {
            this.inventoryItemId = null;
        } else {
            this.inventoryItemId = str4;
        }
        if ((i & 16) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str5;
        }
        this.seen = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ix_disneyme_core_release(InventoryItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.awardedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.createdAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.createdAt);
        }
        output.encodeStringElement(serialDesc, 2, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.inventoryItemId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.inventoryItemId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.itemId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.itemId);
        }
        output.encodeBooleanElement(serialDesc, 5, self.seen);
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getSeen() {
        return this.seen;
    }

    public final Instant getParsedTimestamp() {
        return Instant.Companion.parse(this.awardedAt);
    }

    public final LocalDateTime getLocalDateTime() {
        return TimeZoneKt.toLocalDateTime(getParsedTimestamp(), TimeZone.Companion.currentSystemDefault());
    }
}
