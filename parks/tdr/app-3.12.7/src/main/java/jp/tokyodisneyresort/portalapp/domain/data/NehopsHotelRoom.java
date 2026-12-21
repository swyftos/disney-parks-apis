package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.M2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: NehopsHotelRoom.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0096\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelRoom;", "Lio/realm/c0;", "", "roomName", "roomRepresentativeName", "Ljava/util/Date;", "checkInDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setRoomName", "(Ljava/lang/String;)V", "b", "Hn", "setRoomRepresentativeName", "c", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setCheckInDateTime", "(Ljava/util/Date;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class NehopsHotelRoom extends AbstractC3465c0 implements M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("roomName")
    private String roomName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("roomRepresentativeName")
    private String roomRepresentativeName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("checkInDateTime")
    private Date checkInDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelRoom() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public Date Fn() {
        return getCheckInDateTime();
    }

    public String Gn() {
        return getRoomName();
    }

    public String Hn() {
        return getRoomRepresentativeName();
    }

    /* JADX INFO: renamed from: I6, reason: from getter */
    public Date getCheckInDateTime() {
        return this.checkInDateTime;
    }

    public void L4(Date date) {
        this.checkInDateTime = date;
    }

    /* JADX INFO: renamed from: Ml, reason: from getter */
    public String getRoomRepresentativeName() {
        return this.roomRepresentativeName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NehopsHotelRoom)) {
            return false;
        }
        NehopsHotelRoom nehopsHotelRoom = (NehopsHotelRoom) other;
        return C4448t.a(Gn(), nehopsHotelRoom.Gn()) && C4448t.a(Hn(), nehopsHotelRoom.Hn()) && C4448t.a(Fn(), nehopsHotelRoom.Fn());
    }

    /* JADX INFO: renamed from: g5, reason: from getter */
    public String getRoomName() {
        return this.roomName;
    }

    public int hashCode() {
        return ((((Gn() == null ? 0 : Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public void j9(String str) {
        this.roomRepresentativeName = str;
    }

    public void o5(String str) {
        this.roomName = str;
    }

    public String toString() {
        return "NehopsHotelRoom(roomName=" + Gn() + ", roomRepresentativeName=" + Hn() + ", checkInDateTime=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NehopsHotelRoom(String str, String str2, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NehopsHotelRoom(String str, String roomRepresentativeName, Date date) {
        C4448t.f(roomRepresentativeName, "roomRepresentativeName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        o5(str);
        j9(roomRepresentativeName);
        L4(date);
    }
}
