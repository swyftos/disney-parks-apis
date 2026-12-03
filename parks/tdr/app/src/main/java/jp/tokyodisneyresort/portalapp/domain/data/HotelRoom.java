package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1638z2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: HotelRoom.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "Lio/realm/c0;", "", "roomName", "representativeName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomOption;", "options", "Ljava/util/Date;", "checkInDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setRoomName", "(Ljava/lang/String;)V", "b", "bn", "setRepresentativeName", "c", "Lio/realm/W;", "an", "()Lio/realm/W;", "setOptions", "(Lio/realm/W;)V", "d", "Ljava/util/Date;", "Zm", "()Ljava/util/Date;", "setCheckInDateTime", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoom extends AbstractC1490c0 implements InterfaceC1638z2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("roomName")
    private String roomName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("representativeName")
    private String representativeName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("options")
    private W<HotelRoomOption> options;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("checkInDateTime")
    private Date checkInDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoom() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: I6, reason: from getter */
    public Date getCheckInDateTime() {
        return this.checkInDateTime;
    }

    /* JADX INFO: renamed from: K5, reason: from getter */
    public W getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: Ke, reason: from getter */
    public String getRepresentativeName() {
        return this.representativeName;
    }

    public void L4(Date date) {
        this.checkInDateTime = date;
    }

    public void S9(String str) {
        this.representativeName = str;
    }

    public void W4(W w) {
        this.options = w;
    }

    public Date Zm() {
        return getCheckInDateTime();
    }

    public W<HotelRoomOption> an() {
        return getOptions();
    }

    public String bn() {
        return getRepresentativeName();
    }

    public String cn() {
        return getRoomName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoom)) {
            return false;
        }
        HotelRoom hotelRoom = (HotelRoom) other;
        return t.a(cn(), hotelRoom.cn()) && t.a(bn(), hotelRoom.bn()) && t.a(an(), hotelRoom.an()) && t.a(Zm(), hotelRoom.Zm());
    }

    /* JADX INFO: renamed from: g5, reason: from getter */
    public String getRoomName() {
        return this.roomName;
    }

    public int hashCode() {
        return ((((((cn() == null ? 0 : cn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + an().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    public void o5(String str) {
        this.roomName = str;
    }

    public String toString() {
        return "HotelRoom(roomName=" + cn() + ", representativeName=" + bn() + ", options=" + an() + ", checkInDateTime=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoom(String str, String str2, W w, Date date, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new W() : w, (i & 8) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoom(String str, String str2, W<HotelRoomOption> w, Date date) {
        t.f(w, "options");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        o5(str);
        S9(str2);
        W4(w);
        L4(date);
    }
}
