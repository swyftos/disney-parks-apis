package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "lastUpdate", "Ljava/util/Date;", "<init>", "(ILjava/util/Date;)V", "getId", "()I", "setId", "(I)V", "getLastUpdate", "()Ljava/util/Date;", "setLastUpdate", "(Ljava/util/Date;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DatabaseInfoEntity {
    private int id;

    @NotNull
    private Date lastUpdate;

    public DatabaseInfoEntity(int i, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "lastUpdate");
        this.id = i;
        this.lastUpdate = date;
    }

    public static /* synthetic */ DatabaseInfoEntity copy$default(DatabaseInfoEntity databaseInfoEntity, int i, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = databaseInfoEntity.id;
        }
        if ((i2 & 2) != 0) {
            date = databaseInfoEntity.lastUpdate;
        }
        return databaseInfoEntity.copy(i, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getLastUpdate() {
        return this.lastUpdate;
    }

    @NotNull
    public final DatabaseInfoEntity copy(int id, @NotNull Date lastUpdate) {
        Intrinsics.checkNotNullParameter(lastUpdate, "lastUpdate");
        return new DatabaseInfoEntity(id, lastUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseInfoEntity)) {
            return false;
        }
        DatabaseInfoEntity databaseInfoEntity = (DatabaseInfoEntity) other;
        return this.id == databaseInfoEntity.id && Intrinsics.areEqual(this.lastUpdate, databaseInfoEntity.lastUpdate);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final Date getLastUpdate() {
        return this.lastUpdate;
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.lastUpdate.hashCode();
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLastUpdate(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.lastUpdate = date;
    }

    @NotNull
    public String toString() {
        return "DatabaseInfoEntity(id=" + this.id + ", lastUpdate=" + this.lastUpdate + ")";
    }
}
