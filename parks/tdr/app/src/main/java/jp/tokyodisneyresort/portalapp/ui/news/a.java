package jp.tokyodisneyresort.portalapp.ui.news;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1271b;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: NewsEntry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\f\u000f\t\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/a;", "Landroid/os/Parcelable;", "<init>", "()V", "", "a", "()Ljava/lang/String;", "id", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "startAt", "c", "title", "", "d", "()Z", "isNew", "Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class a implements Parcelable {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$c, reason: from toString */
    /* JADX INFO: compiled from: NewsEntry.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u001a\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010)R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b'\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b+\u00102¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "", "id", "swid", "Ljava/util/Date;", "startAt", "title", "detail", "", "isNew", "url", "Ljp/tokyodisneyresort/portalapp/utils/b;", "actionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljp/tokyodisneyresort/portalapp/utils/b;)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;", "news", "(Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "h", "c", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "e", "f", "Z", "()Z", "g", "l", "Ljp/tokyodisneyresort/portalapp/utils/b;", "()Ljp/tokyodisneyresort/portalapp/utils/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class BrazeNewsEntry extends a {
        public static final Parcelable.Creator<BrazeNewsEntry> CREATOR = new C0132a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String swid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Date startAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String detail;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean isNew;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final String url;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final InterfaceC1271b actionType;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NewsEntry.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0132a implements Parcelable.Creator<BrazeNewsEntry> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrazeNewsEntry createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return new BrazeNewsEntry(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), (InterfaceC1271b) parcel.readParcelable(BrazeNewsEntry.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BrazeNewsEntry[] newArray(int i) {
                return new BrazeNewsEntry[i];
            }
        }

        public /* synthetic */ BrazeNewsEntry(String str, String str2, Date date, String str3, String str4, boolean z, String str5, InterfaceC1271b interfaceC1271b, int i, C1338k c1338k) {
            this(str, str2, date, str3, str4, (i & 32) != 0 ? false : z, str5, interfaceC1271b);
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: b, reason: from getter */
        public Date getStartAt() {
            return this.startAt;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getTitle() {
            return this.title;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsNew() {
            return this.isNew;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC1271b getActionType() {
            return this.actionType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrazeNewsEntry)) {
                return false;
            }
            BrazeNewsEntry brazeNewsEntry = (BrazeNewsEntry) other;
            return C1346t.a(this.id, brazeNewsEntry.id) && C1346t.a(this.swid, brazeNewsEntry.swid) && C1346t.a(this.startAt, brazeNewsEntry.startAt) && C1346t.a(this.title, brazeNewsEntry.title) && C1346t.a(this.detail, brazeNewsEntry.detail) && this.isNew == brazeNewsEntry.isNew && C1346t.a(this.url, brazeNewsEntry.url) && C1346t.a(this.actionType, brazeNewsEntry.actionType);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public String getSwid() {
            return this.swid;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.swid;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.startAt.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str2 = this.detail;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isNew)) * 31;
            String str3 = this.url;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            InterfaceC1271b interfaceC1271b = this.actionType;
            return iHashCode4 + (interfaceC1271b != null ? interfaceC1271b.hashCode() : 0);
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public String toString() {
            return "BrazeNewsEntry(id=" + this.id + ", swid=" + this.swid + ", startAt=" + this.startAt + ", title=" + this.title + ", detail=" + this.detail + ", isNew=" + this.isNew + ", url=" + this.url + ", actionType=" + this.actionType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.swid);
            dest.writeSerializable(this.startAt);
            dest.writeString(this.title);
            dest.writeString(this.detail);
            dest.writeInt(this.isNew ? 1 : 0);
            dest.writeString(this.url);
            dest.writeParcelable(this.actionType, flags);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeNewsEntry(String id, String str, Date startAt, String title, String str2, boolean z, String str3, InterfaceC1271b interfaceC1271b) {
            super(null);
            C1346t.f(id, "id");
            C1346t.f(startAt, "startAt");
            C1346t.f(title, "title");
            this.id = id;
            this.swid = str;
            this.startAt = startAt;
            this.title = title;
            this.detail = str2;
            this.isNew = z;
            this.url = str3;
            this.actionType = interfaceC1271b;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BrazeNewsEntry(PushNotificationNewsRealmObject news) {
            this(news.getId(), news.en(), news.cn(), news.getTitle(), news.bn(), false, news.dn(), news.an());
            C1346t.f(news, "news");
        }
    }

    public /* synthetic */ a(C1338k c1338k) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String getId();

    /* JADX INFO: renamed from: b */
    public abstract Date getStartAt();

    /* JADX INFO: renamed from: c */
    public abstract String getTitle();

    /* JADX INFO: renamed from: d */
    public abstract boolean getIsNew();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: NewsEntry.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010&R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b$\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b*\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "", "id", "swid", "Ljava/util/Date;", "startAt", "title", "detail", "", "isNew", "processValue", "Ljp/tokyodisneyresort/portalapp/utils/b;", "actionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljp/tokyodisneyresort/portalapp/utils/b;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getSwid", "c", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "e", "getDetail", "f", "Z", "()Z", "g", "h", "Ljp/tokyodisneyresort/portalapp/utils/b;", "()Ljp/tokyodisneyresort/portalapp/utils/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class BrazeBannerContentCard extends a {
        public static final Parcelable.Creator<BrazeBannerContentCard> CREATOR = new C0130a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String swid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Date startAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String detail;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean isNew;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final String processValue;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final InterfaceC1271b actionType;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NewsEntry.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0130a implements Parcelable.Creator<BrazeBannerContentCard> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrazeBannerContentCard createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return new BrazeBannerContentCard(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), (InterfaceC1271b) parcel.readParcelable(BrazeBannerContentCard.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BrazeBannerContentCard[] newArray(int i) {
                return new BrazeBannerContentCard[i];
            }
        }

        public /* synthetic */ BrazeBannerContentCard(String str, String str2, Date date, String str3, String str4, boolean z, String str5, InterfaceC1271b interfaceC1271b, int i, C1338k c1338k) {
            this(str, str2, date, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, str5, interfaceC1271b);
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: b, reason: from getter */
        public Date getStartAt() {
            return this.startAt;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getTitle() {
            return this.title;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsNew() {
            return this.isNew;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC1271b getActionType() {
            return this.actionType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrazeBannerContentCard)) {
                return false;
            }
            BrazeBannerContentCard brazeBannerContentCard = (BrazeBannerContentCard) other;
            return C1346t.a(this.id, brazeBannerContentCard.id) && C1346t.a(this.swid, brazeBannerContentCard.swid) && C1346t.a(this.startAt, brazeBannerContentCard.startAt) && C1346t.a(this.title, brazeBannerContentCard.title) && C1346t.a(this.detail, brazeBannerContentCard.detail) && this.isNew == brazeBannerContentCard.isNew && C1346t.a(this.processValue, brazeBannerContentCard.processValue) && C1346t.a(this.actionType, brazeBannerContentCard.actionType);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getProcessValue() {
            return this.processValue;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.swid;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.startAt.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str2 = this.detail;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isNew)) * 31;
            String str3 = this.processValue;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            InterfaceC1271b interfaceC1271b = this.actionType;
            return iHashCode4 + (interfaceC1271b != null ? interfaceC1271b.hashCode() : 0);
        }

        public String toString() {
            return "BrazeBannerContentCard(id=" + this.id + ", swid=" + this.swid + ", startAt=" + this.startAt + ", title=" + this.title + ", detail=" + this.detail + ", isNew=" + this.isNew + ", processValue=" + this.processValue + ", actionType=" + this.actionType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.swid);
            dest.writeSerializable(this.startAt);
            dest.writeString(this.title);
            dest.writeString(this.detail);
            dest.writeInt(this.isNew ? 1 : 0);
            dest.writeString(this.processValue);
            dest.writeParcelable(this.actionType, flags);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeBannerContentCard(String id, String str, Date startAt, String title, String str2, boolean z, String str3, InterfaceC1271b interfaceC1271b) {
            super(null);
            C1346t.f(id, "id");
            C1346t.f(startAt, "startAt");
            C1346t.f(title, "title");
            this.id = id;
            this.swid = str;
            this.startAt = startAt;
            this.title = title;
            this.detail = str2;
            this.isNew = z;
            this.processValue = str3;
            this.actionType = interfaceC1271b;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$b, reason: from toString */
    /* JADX INFO: compiled from: NewsEntry.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b%\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b&\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u001cR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b*\u00103R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b1\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b,\u0010\u001c¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "", "id", "swid", "Ljava/util/Date;", "startAt", "title", "detail", "", "isNew", "processValue", "Ljp/tokyodisneyresort/portalapp/utils/b;", "actionType", "maTarget", "maLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljp/tokyodisneyresort/portalapp/utils/b;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getSwid", "c", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "e", "getDetail", "f", "Z", "()Z", "g", "l", "h", "Ljp/tokyodisneyresort/portalapp/utils/b;", "()Ljp/tokyodisneyresort/portalapp/utils/b;", "i", "j", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class BrazeDeepLink extends a {
        public static final Parcelable.Creator<BrazeDeepLink> CREATOR = new C0131a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String swid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Date startAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String detail;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean isNew;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final String processValue;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final InterfaceC1271b actionType;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private final String maTarget;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private final String maLabel;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NewsEntry.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0131a implements Parcelable.Creator<BrazeDeepLink> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrazeDeepLink createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return new BrazeDeepLink(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), (InterfaceC1271b) parcel.readParcelable(BrazeDeepLink.class.getClassLoader()), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final BrazeDeepLink[] newArray(int i) {
                return new BrazeDeepLink[i];
            }
        }

        public /* synthetic */ BrazeDeepLink(String str, String str2, Date date, String str3, String str4, boolean z, String str5, InterfaceC1271b interfaceC1271b, String str6, String str7, int i, C1338k c1338k) {
            this(str, str2, date, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, str5, interfaceC1271b, str6, str7);
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: b, reason: from getter */
        public Date getStartAt() {
            return this.startAt;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getTitle() {
            return this.title;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsNew() {
            return this.isNew;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC1271b getActionType() {
            return this.actionType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrazeDeepLink)) {
                return false;
            }
            BrazeDeepLink brazeDeepLink = (BrazeDeepLink) other;
            return C1346t.a(this.id, brazeDeepLink.id) && C1346t.a(this.swid, brazeDeepLink.swid) && C1346t.a(this.startAt, brazeDeepLink.startAt) && C1346t.a(this.title, brazeDeepLink.title) && C1346t.a(this.detail, brazeDeepLink.detail) && this.isNew == brazeDeepLink.isNew && C1346t.a(this.processValue, brazeDeepLink.processValue) && C1346t.a(this.actionType, brazeDeepLink.actionType) && C1346t.a(this.maTarget, brazeDeepLink.maTarget) && C1346t.a(this.maLabel, brazeDeepLink.maLabel);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getMaLabel() {
            return this.maLabel;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getMaTarget() {
            return this.maTarget;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.swid;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.startAt.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str2 = this.detail;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isNew)) * 31;
            String str3 = this.processValue;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            InterfaceC1271b interfaceC1271b = this.actionType;
            return ((((iHashCode4 + (interfaceC1271b != null ? interfaceC1271b.hashCode() : 0)) * 31) + this.maTarget.hashCode()) * 31) + this.maLabel.hashCode();
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getProcessValue() {
            return this.processValue;
        }

        public String toString() {
            return "BrazeDeepLink(id=" + this.id + ", swid=" + this.swid + ", startAt=" + this.startAt + ", title=" + this.title + ", detail=" + this.detail + ", isNew=" + this.isNew + ", processValue=" + this.processValue + ", actionType=" + this.actionType + ", maTarget=" + this.maTarget + ", maLabel=" + this.maLabel + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.swid);
            dest.writeSerializable(this.startAt);
            dest.writeString(this.title);
            dest.writeString(this.detail);
            dest.writeInt(this.isNew ? 1 : 0);
            dest.writeString(this.processValue);
            dest.writeParcelable(this.actionType, flags);
            dest.writeString(this.maTarget);
            dest.writeString(this.maLabel);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeDeepLink(String id, String str, Date startAt, String title, String str2, boolean z, String str3, InterfaceC1271b interfaceC1271b, String maTarget, String maLabel) {
            super(null);
            C1346t.f(id, "id");
            C1346t.f(startAt, "startAt");
            C1346t.f(title, "title");
            C1346t.f(maTarget, "maTarget");
            C1346t.f(maLabel, "maLabel");
            this.id = id;
            this.swid = str;
            this.startAt = startAt;
            this.title = title;
            this.detail = str2;
            this.isNew = z;
            this.processValue = str3;
            this.actionType = interfaceC1271b;
            this.maTarget = maTarget;
            this.maLabel = maLabel;
        }
    }

    private a() {
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$d, reason: from toString */
    /* JADX INFO: compiled from: NewsEntry.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010&R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b$\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b'\u0010,¨\u0006-"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/news/a$d;", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "", "id", "swid", "Ljava/util/Date;", "startAt", "title", "detail", "", "isNew", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Z)V", "Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "news", "(Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getSwid", "c", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "e", "getDetail", "f", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class NormalNewsEntry extends a {
        public static final Parcelable.Creator<NormalNewsEntry> CREATOR = new C0133a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String swid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Date startAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final String detail;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final boolean isNew;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.news.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NewsEntry.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0133a implements Parcelable.Creator<NormalNewsEntry> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NormalNewsEntry createFromParcel(Parcel parcel) {
                C1346t.f(parcel, "parcel");
                return new NormalNewsEntry(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NormalNewsEntry[] newArray(int i) {
                return new NormalNewsEntry[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NormalNewsEntry(String id, String str, Date startAt, String title, String str2, boolean z) {
            super(null);
            C1346t.f(id, "id");
            C1346t.f(startAt, "startAt");
            C1346t.f(title, "title");
            this.id = id;
            this.swid = str;
            this.startAt = startAt;
            this.title = title;
            this.detail = str2;
            this.isNew = z;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getId() {
            return this.id;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: b, reason: from getter */
        public Date getStartAt() {
            return this.startAt;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getTitle() {
            return this.title;
        }

        @Override // jp.tokyodisneyresort.portalapp.ui.news.a
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsNew() {
            return this.isNew;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalNewsEntry)) {
                return false;
            }
            NormalNewsEntry normalNewsEntry = (NormalNewsEntry) other;
            return C1346t.a(this.id, normalNewsEntry.id) && C1346t.a(this.swid, normalNewsEntry.swid) && C1346t.a(this.startAt, normalNewsEntry.startAt) && C1346t.a(this.title, normalNewsEntry.title) && C1346t.a(this.detail, normalNewsEntry.detail) && this.isNew == normalNewsEntry.isNew;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.swid;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.startAt.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str2 = this.detail;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isNew);
        }

        public String toString() {
            return "NormalNewsEntry(id=" + this.id + ", swid=" + this.swid + ", startAt=" + this.startAt + ", title=" + this.title + ", detail=" + this.detail + ", isNew=" + this.isNew + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C1346t.f(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.swid);
            dest.writeSerializable(this.startAt);
            dest.writeString(this.title);
            dest.writeString(this.detail);
            dest.writeInt(this.isNew ? 1 : 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public NormalNewsEntry(NewsRealmObject news) {
            this(String.valueOf(news.getId()), null, news.dn(), news.getTitle(), news.bn(), news.hn());
            C1346t.f(news, "news");
        }
    }
}
