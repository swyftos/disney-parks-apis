package M7;

import L7.N;
import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: FacilityBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0013\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\b\u0012\u0004\u0012\u00020!0 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\n\"\u0004\b(\u0010\fR\u001e\u0010,\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\n\"\u0004\b+\u0010\fR\"\u00100\u001a\b\u0012\u0004\u0012\u00020-0 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010#\"\u0004\b/\u0010%R\"\u00104\u001a\b\u0012\u0004\u0012\u0002010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010#\"\u0004\b3\u0010%R\u001e\u00107\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010\n\"\u0004\b6\u0010\fR\u001e\u0010:\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\fR\u001c\u0010@\u001a\u00020;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010D\u001a\b\u0012\u0004\u0012\u00020A0 8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010#\"\u0004\bC\u0010%R\u001e\u0010G\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010\n\"\u0004\bF\u0010\fR\u001e\u0010J\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010\n\"\u0004\bI\u0010\fR\"\u0010M\u001a\b\u0012\u0004\u0012\u00020A0 8&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010#\"\u0004\bL\u0010%R\u001c\u0010P\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\n\"\u0004\bO\u0010\fR\u001c\u0010S\u001a\u00020;8&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010=\"\u0004\bR\u0010?¨\u0006T"}, d2 = {"LM7/a;", "", "", "getId", "()J", "setId", "(J)V", "id", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "th", "setNameKana", "nameKana", "U9", "setWeight", "weight", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Announcement;", "Xg", "()Lio/realm/W;", "setAnnouncements", "(Lio/realm/W;)V", "announcements", "Cd", "setSponsor", "sponsor", "Vb", "setOverview", "overview", "Ljp/tokyodisneyresort/portalapp/domain/data/Tag;", "Ta", "setTags", "tags", "Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "ab", "setAccessibilities", "accessibilities", "getLatitude", "setLatitude", "latitude", "getLongitude", "setLongitude", "longitude", "", "m5", "()Z", "setInsideMap", "(Z)V", "insideMap", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "mn", "setImages", "images", "Hh", "setThumbnail", "thumbnail", "ua", "setNote", "note", "getFilters", "setFilters", "filters", "a4", "setFacilityCode", "facilityCode", "sb", "setDummyFacility", "dummyFacility", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    String Cd();

    String Hh();

    /* JADX INFO: renamed from: K6 */
    N getParkType();

    W<Tag> Ta();

    long U9();

    String Vb();

    W<Announcement> Xg();

    String a4();

    W<Accessibility> ab();

    Area an();

    W<RealmString> getFilters();

    long getId();

    String getLatitude();

    String getLongitude();

    String getName();

    /* JADX INFO: renamed from: m5 */
    boolean getInsideMap();

    W<RealmString> mn();

    boolean sb();

    String th();

    String ua();
}
