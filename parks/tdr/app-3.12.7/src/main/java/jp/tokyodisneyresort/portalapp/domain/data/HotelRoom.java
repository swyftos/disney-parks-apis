package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.C2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: HotelRoom.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoom;", "Lio/realm/c0;", "", "roomName", "representativeName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomOption;", "options", "Ljava/util/Date;", "checkInDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setRoomName", "(Ljava/lang/String;)V", "b", "Hn", "setRepresentativeName", "c", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setOptions", "(Lio/realm/W;)V", "d", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setCheckInDateTime", "(Ljava/util/Date;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class HotelRoom extends AbstractC3465c0 implements C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("roomName")
    private String roomName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("representativeName")
    private String representativeName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("options")
    private W<HotelRoomOption> options;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("checkInDateTime")
    private Date checkInDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoom() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public Date Fn() {
        return getCheckInDateTime();
    }

    public W<HotelRoomOption> Gn() {
        return getOptions();
    }

    public String Hn() {
        return getRepresentativeName();
    }

    /* JADX INFO: renamed from: I6, reason: from getter */
    public Date getCheckInDateTime() {
        return this.checkInDateTime;
    }

    public String In() {
        return getRoomName();
    }

    /* JADX INFO: renamed from: K5, reason: from getter */
    public W getOptions() {
        return this.options;
    }

    public void L4(Date date) {
        this.checkInDateTime = date;
    }

    public void W4(W w10) {
        this.options = w10;
    }

    public void Z9(String str) {
        this.representativeName = str;
    }

    /* JADX INFO: renamed from: af, reason: from getter */
    public String getRepresentativeName() {
        return this.representativeName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoom)) {
            return false;
        }
        HotelRoom hotelRoom = (HotelRoom) other;
        return C4448t.a(In(), hotelRoom.In()) && C4448t.a(Hn(), hotelRoom.Hn()) && C4448t.a(Gn(), hotelRoom.Gn()) && C4448t.a(Fn(), hotelRoom.Fn());
    }

    /* JADX INFO: renamed from: g5, reason: from getter */
    public String getRoomName() {
        return this.roomName;
    }

    public int hashCode() {
        return ((((((In() == null ? 0 : In().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Gn().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public void o5(String str) {
        this.roomName = str;
    }

    public String toString() {
        return "HotelRoom(roomName=" + In() + ", representativeName=" + Hn() + ", options=" + Gn() + ", checkInDateTime=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ HotelRoom(String str, String str2, W w10, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? new W() : w10, (i10 & 8) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelRoom(String str, String str2, W<HotelRoomOption> options, Date date) {
        C4448t.f(options, "options");
        if (this instanceof o) {
            ((o) this).jj();
        }
        o5(str);
        Z9(str2);
        W4(options);
        L4(date);
    }
}
