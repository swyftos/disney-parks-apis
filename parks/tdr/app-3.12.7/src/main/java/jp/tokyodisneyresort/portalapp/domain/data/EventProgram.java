package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.Z1;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EventProgram.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010,R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010,R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010)\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010,R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010)\u001a\u0004\bI\u0010\u001a\"\u0004\bJ\u0010,R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010c\u001a\u00020]2\u0006\u0010^\u001a\u00020]8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "Lio/realm/c0;", "", "id", "", "name", "nameKana", "parkTypeValue", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "sponsor", "", "insideMap", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "images", "thumbnail", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "type", "Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "venue", "Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "meetingPlace", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Ljava/lang/String;ZLio/realm/W;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;Ljp/tokyodisneyresort/portalapp/domain/data/Venue;Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "th", "setNameKana", "d", "Gn", "setParkTypeValue", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "f", "Cd", "setSponsor", "g", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "h", "Lio/realm/W;", "mn", "()Lio/realm/W;", "setImages", "(Lio/realm/W;)V", "i", "Hh", "setThumbnail", "j", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;", "setType", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgramType;)V", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/Venue;", "setVenue", "(Ljp/tokyodisneyresort/portalapp/domain/data/Venue;)V", "l", "Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "setMeetingPlace", "(Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;)V", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EventProgram extends AbstractC3465c0 implements Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("area")
    private Area area;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("insideMap")
    private boolean insideMap;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("images")
    private W<RealmString> images;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private EventProgramType type;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("venue")
    private Venue venue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("meetingPlace")
    private MeetingPlace meetingPlace;

    /* JADX WARN: Multi-variable type inference failed */
    public EventProgram() {
        this(0L, null, null, null, null, null, false, null, null, null, null, null, 4095, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Cd() {
        return getSponsor();
    }

    public MeetingPlace Fn() {
        return getMeetingPlace();
    }

    public void Gf(EventProgramType eventProgramType) {
        this.type = eventProgramType;
    }

    public String Gn() {
        return getParkTypeValue();
    }

    public String Hh() {
        return getThumbnail();
    }

    public EventProgramType Hn() {
        return getType();
    }

    public Venue In() {
        return getVenue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[RETURN] */
    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), Gn())) {
                if (n10 == null) {
                    return N.TDL;
                }
                return n10;
            }
        }
        n10 = null;
        if (n10 == null) {
            return N.TDL;
        }
        return n10;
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

    public void Pb(MeetingPlace meetingPlace) {
        this.meetingPlace = meetingPlace;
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

    public void U(W w10) {
        this.images = w10;
    }

    /* JADX INFO: renamed from: Uf, reason: from getter */
    public MeetingPlace getMeetingPlace() {
        return this.meetingPlace;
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public Area an() {
        return getArea();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventProgram)) {
            return false;
        }
        EventProgram eventProgram = (EventProgram) other;
        return getId() == eventProgram.getId() && C4448t.a(getName(), eventProgram.getName()) && C4448t.a(th(), eventProgram.th()) && C4448t.a(Gn(), eventProgram.Gn()) && C4448t.a(an(), eventProgram.an()) && C4448t.a(Cd(), eventProgram.Cd()) && m5() == eventProgram.m5() && C4448t.a(mn(), eventProgram.mn()) && C4448t.a(Hh(), eventProgram.Hh()) && C4448t.a(Hn(), eventProgram.Hn()) && C4448t.a(In(), eventProgram.In()) && C4448t.a(Fn(), eventProgram.Fn());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((((((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + th().hashCode()) * 31) + Gn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Cd() == null ? 0 : Cd().hashCode())) * 31) + Boolean.hashCode(m5())) * 31) + mn().hashCode()) * 31) + (Hh() == null ? 0 : Hh().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0);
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

    public W<RealmString> mn() {
        return getImages();
    }

    public void n7(Venue venue) {
        this.venue = venue;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    public String th() {
        return getNameKana();
    }

    public String toString() {
        return "EventProgram(id=" + getId() + ", name=" + getName() + ", nameKana=" + th() + ", parkTypeValue=" + Gn() + ", area=" + an() + ", sponsor=" + Cd() + ", insideMap=" + m5() + ", images=" + mn() + ", thumbnail=" + Hh() + ", type=" + Hn() + ", venue=" + In() + ", meetingPlace=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EventProgram(long j10, String str, String str2, String str3, Area area, String str4, boolean z10, W w10, String str5, EventProgramType eventProgramType, Venue venue, MeetingPlace meetingPlace, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) == 0 ? str2 : "", (i10 & 8) != 0 ? "TDL" : str3, (i10 & 16) != 0 ? null : area, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? new W() : w10, (i10 & 256) != 0 ? null : str5, (i10 & 512) != 0 ? null : eventProgramType, (i10 & 1024) != 0 ? null : venue, (i10 & 2048) != 0 ? null : meetingPlace);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventProgram(long j10, String name, String nameKana, String parkTypeValue, Area area, String str, boolean z10, W<RealmString> images, String str2, EventProgramType eventProgramType, Venue venue, MeetingPlace meetingPlace) {
        C4448t.f(name, "name");
        C4448t.f(nameKana, "nameKana");
        C4448t.f(parkTypeValue, "parkTypeValue");
        C4448t.f(images, "images");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        b(name);
        R(nameKana);
        l(parkTypeValue);
        P(area);
        X(str);
        t(z10);
        U(images);
        S(str2);
        Gf(eventProgramType);
        n7(venue);
        Pb(meetingPlace);
    }
}
