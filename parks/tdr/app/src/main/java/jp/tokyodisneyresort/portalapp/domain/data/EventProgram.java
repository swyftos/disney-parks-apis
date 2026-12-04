package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.Y1;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EventProgram.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010,R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010,R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010)\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010,R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010)\u001a\u0004\bI\u0010\u001a\"\u0004\bJ\u0010,R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010c\u001a\u00020]2\u0006\u0010^\u001a\u00020]8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "Lio/realm/c0;", "", "id", "", "name", "nameKana", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "sponsor", "", "insideMap", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "type", "Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "venue", "Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "meetingPlace", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;Ljp/tokyodisneyresort/portalapp/domain/data/Venue;Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "an", "setParkTypeValue", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "f", "od", "setSponsor", "g", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "h", "Lio/realm/W;", "Hm", "()Lio/realm/W;", "setImages", "(Lio/realm/W;)V", "i", "mh", "setThumbnail", "j", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "setType", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;)V", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "cn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "setVenue", "(Ljp/tokyodisneyresort/portalapp/domain/data/Venue;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "setMeetingPlace", "(Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;)V", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EventProgram extends AbstractC1490c0 implements Y1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("area")
    private Area area;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("type")
    private EventProgramType type;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("venue")
    private Venue venue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("meetingPlace")
    private MeetingPlace meetingPlace;

    /* JADX WARN: Multi-variable type inference failed */
    public EventProgram() {
        this(0L, null, null, null, null, null, false, null, null, null, null, null, 4095, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Df, reason: from getter */
    public MeetingPlace getMeetingPlace() {
        return this.meetingPlace;
    }

    public void Eb(MeetingPlace meetingPlace) {
        this.meetingPlace = meetingPlace;
    }

    public W<RealmString> Hm() {
        return getImages();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), an())) {
                if (n == null) {
                    return N.TDL;
                }
                return n;
            }
        }
        n = null;
        if (n == null) {
            return N.TDL;
        }
        return n;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public Venue getVenue() {
        return this.venue;
    }

    public void P(Area area) {
        this.area = area;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public void R(String str) {
        this.nameKana = str;
    }

    public void S(String str) {
        this.thumbnail = str;
    }

    public void U(W w) {
        this.images = w;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public W getImages() {
        return this.images;
    }

    public String Zg() {
        return getNameKana();
    }

    public MeetingPlace Zm() {
        return getMeetingPlace();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public String an() {
        return getParkTypeValue();
    }

    public void b(String str) {
        this.name = str;
    }

    public EventProgramType bn() {
        return getType();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public Venue cn() {
        return getVenue();
    }

    public void d(long j) {
        this.id = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventProgram)) {
            return false;
        }
        EventProgram eventProgram = (EventProgram) other;
        return getId() == eventProgram.getId() && t.a(getName(), eventProgram.getName()) && t.a(Zg(), eventProgram.Zg()) && t.a(an(), eventProgram.an()) && t.a(wm(), eventProgram.wm()) && t.a(od(), eventProgram.od()) && m5() == eventProgram.m5() && t.a(Hm(), eventProgram.Hm()) && t.a(mh(), eventProgram.mh()) && t.a(bn(), eventProgram.bn()) && t.a(cn(), eventProgram.cn()) && t.a(Zm(), eventProgram.Zm());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + an().hashCode()) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + Boolean.hashCode(m5())) * 31) + Hm().hashCode()) * 31) + (mh() == null ? 0 : mh().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: m3, reason: from getter */
    public EventProgramType getType() {
        return this.type;
    }

    public boolean m5() {
        return getInsideMap();
    }

    public void m7(Venue venue) {
        this.venue = venue;
    }

    public String mh() {
        return getThumbnail();
    }

    public String od() {
        return getSponsor();
    }

    public void qf(EventProgramType eventProgramType) {
        this.type = eventProgramType;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    public void t(boolean z) {
        this.insideMap = z;
    }

    public String toString() {
        return "EventProgram(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", parkTypeValue=" + an() + ", area=" + wm() + ", sponsor=" + od() + ", insideMap=" + m5() + ", images=" + Hm() + ", thumbnail=" + mh() + ", type=" + bn() + ", venue=" + cn() + ", meetingPlace=" + Zm() + ")";
    }

    public Area wm() {
        return getArea();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EventProgram(long j, String str, String str2, String str3, Area area, String str4, boolean z, W w, String str5, EventProgramType eventProgramType, Venue venue, MeetingPlace meetingPlace, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? "TDL" : str3, (i & 16) != 0 ? null : area, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? false : z, (i & 128) != 0 ? new W() : w, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : eventProgramType, (i & 1024) != 0 ? null : venue, (i & 2048) != 0 ? null : meetingPlace);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventProgram(long j, String str, String str2, String str3, Area area, String str4, boolean z, W<RealmString> w, String str5, EventProgramType eventProgramType, Venue venue, MeetingPlace meetingPlace) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "parkTypeValue");
        t.f(w, "images");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        R(str2);
        l(str3);
        P(area);
        X(str4);
        t(z);
        U(w);
        S(str5);
        qf(eventProgramType);
        m7(venue);
        Eb(meetingPlace);
    }
}
