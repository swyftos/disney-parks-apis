package com.disney.wdpro.ma.orion.services.ea.models;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/DynamicValue;", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/ea/models/DynamicValue$Type;", "value", "Ljava/time/LocalDateTime;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/DynamicValue$Type;Ljava/time/LocalDateTime;)V", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/DynamicValue$Type;", "getValue", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Type", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DynamicValue {

    @NotNull
    private final Type type;

    @Nullable
    private final LocalDateTime value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/DynamicValue$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DATA", "DATE_TIME", "CLIENT", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        DATA,
        DATE_TIME,
        CLIENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public DynamicValue(@NotNull Type type, @Nullable LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        this.type = type;
        this.value = localDateTime;
    }

    public static /* synthetic */ DynamicValue copy$default(DynamicValue dynamicValue, Type type, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            type = dynamicValue.type;
        }
        if ((i & 2) != 0) {
            localDateTime = dynamicValue.value;
        }
        return dynamicValue.copy(type, localDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getValue() {
        return this.value;
    }

    @NotNull
    public final DynamicValue copy(@NotNull Type type, @Nullable LocalDateTime value) {
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        return new DynamicValue(type, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicValue)) {
            return false;
        }
        DynamicValue dynamicValue = (DynamicValue) other;
        return this.type == dynamicValue.type && Intrinsics.areEqual(this.value, dynamicValue.value);
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final LocalDateTime getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        LocalDateTime localDateTime = this.value;
        return iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "DynamicValue(type=" + this.type + ", value=" + this.value + ")";
    }
}
