package ur;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ur.d, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lur/d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", NotificationCenterActivity.NOTIFICATION_ID, "I", "a", "setId", "(I)V", "Ljava/util/Date;", "lastUpdate", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "setLastUpdate", "(Ljava/util/Date;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DatabaseInfoEntity {
    private int id;
    private Date lastUpdate;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getLastUpdate() {
        return this.lastUpdate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseInfoEntity)) {
            return false;
        }
        DatabaseInfoEntity databaseInfoEntity = (DatabaseInfoEntity) other;
        return this.id == databaseInfoEntity.id && Intrinsics.areEqual(this.lastUpdate, databaseInfoEntity.lastUpdate);
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.lastUpdate.hashCode();
    }

    public String toString() {
        return "DatabaseInfoEntity(id=" + this.id + ", lastUpdate=" + this.lastUpdate + ")";
    }
}
