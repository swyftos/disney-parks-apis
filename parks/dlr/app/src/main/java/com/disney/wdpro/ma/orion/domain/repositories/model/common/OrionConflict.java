package com.disney.wdpro.ma.orion.domain.repositories.model.common;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionConflict;", "", "guestId", "", EADetailsManagerImpl.TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionConflict {

    @NotNull
    private final String guestId;

    @NotNull
    private final String type;

    public OrionConflict(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, EADetailsManagerImpl.TYPE);
        this.guestId = str;
        this.type = str2;
    }

    public static /* synthetic */ OrionConflict copy$default(OrionConflict orionConflict, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionConflict.guestId;
        }
        if ((i & 2) != 0) {
            str2 = orionConflict.type;
        }
        return orionConflict.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final OrionConflict copy(@NotNull String guestId, @NotNull String type) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        return new OrionConflict(guestId, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionConflict)) {
            return false;
        }
        OrionConflict orionConflict = (OrionConflict) other;
        return Intrinsics.areEqual(this.guestId, orionConflict.guestId) && Intrinsics.areEqual(this.type, orionConflict.type);
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionConflict(guestId=" + this.guestId + ", type=" + this.type + ")";
    }
}
