package L7;

import android.os.Parcel;
import android.os.Parcelable;
import com.braze.models.cards.Card;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC4366d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: DataUtilization.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\"\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b%\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b#\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b&\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-¨\u0006."}, d2 = {"LL7/i;", "", "", "imageUrl", "titleJP", "titleEN", "processValueJp", "processValueEn", "actionType", "maLabel", "", "sortID", "feedType", "Lcom/braze/models/cards/Card;", "card", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/braze/models/cards/Card;)V", "g", "()Ljava/lang/String;", "e", "LL7/i$a;", "a", "()LL7/i$a;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "h", "getTitleEN", "d", "getProcessValueJp", "getProcessValueEn", "f", "getActionType", "I", "i", "getFeedType", "j", "Lcom/braze/models/cards/Card;", "()Lcom/braze/models/cards/Card;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataUtilization {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String titleJP;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String titleEN;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String processValueJp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String processValueEn;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String actionType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String maLabel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int sortID;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String feedType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final Card card;

    /* JADX INFO: renamed from: L7.i$a */
    /* JADX INFO: compiled from: DataUtilization.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u0012j\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"LL7/i$a;", "Ljp/tokyodisneyresort/portalapp/utils/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "m", "n", "o", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a implements InterfaceC4366d {
        WEB_VIEW_TYPE_0("0"),
        WEB_VIEW_TYPE_1("1"),
        OPEN_BY_BROWSER("2"),
        WEB_VIEW_FOR_RESERVATION("3"),
        WEB_VIEW_DETAIL_TPS("4"),
        FACILITY_DETAIL_ATTRACTION("5"),
        FACILITY_DETAIL_ENTERTAINMENT("6"),
        FACILITY_DETAIL_GREETING("7"),
        FACILITY_DETAIL_RESTAURANT("8"),
        FACILITY_DETAIL_SHOP("9"),
        WEB_VIEW_FACILITY_RESTAURANT("10"),
        PHOTO_LIST("11"),
        BRAZE_CONTENT_CARDS("12");


        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f6981q = Ea.b.a(a());

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<a> CREATOR = new b();

        /* JADX INFO: renamed from: L7.i$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: DataUtilization.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LL7/i$a$a;", "", "<init>", "()V", "", "value", "LL7/i$a;", "a", "(Ljava/lang/String;)LL7/i$a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C4440k c4440k) {
                this();
            }

            public final a a(String value) {
                a next;
                Iterator<a> it = a.b().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (C4448t.a(next.getValue(), value)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: L7.i$a$b */
        /* JADX INFO: compiled from: DataUtilization.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a createFromParcel(Parcel parcel) {
                C4448t.f(parcel, "parcel");
                return a.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        a(String str) {
            this.value = str;
        }

        public static Ea.a<a> b() {
            return f6981q;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public String getValue() {
            return this.value;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            C4448t.f(dest, "dest");
            dest.writeString(name());
        }
    }

    public DataUtilization(String imageUrl, String titleJP, String titleEN, String str, String str2, String str3, String maLabel, int i10, String feedType, Card card) {
        C4448t.f(imageUrl, "imageUrl");
        C4448t.f(titleJP, "titleJP");
        C4448t.f(titleEN, "titleEN");
        C4448t.f(maLabel, "maLabel");
        C4448t.f(feedType, "feedType");
        this.imageUrl = imageUrl;
        this.titleJP = titleJP;
        this.titleEN = titleEN;
        this.processValueJp = str;
        this.processValueEn = str2;
        this.actionType = str3;
        this.maLabel = maLabel;
        this.sortID = i10;
        this.feedType = feedType;
        this.card = card;
    }

    public final a a() {
        return a.INSTANCE.a(this.actionType);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMaLabel() {
        return this.maLabel;
    }

    public final String e() {
        return C4369e0.f46862a.c() ? this.processValueJp : this.processValueEn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataUtilization)) {
            return false;
        }
        DataUtilization dataUtilization = (DataUtilization) other;
        return C4448t.a(this.imageUrl, dataUtilization.imageUrl) && C4448t.a(this.titleJP, dataUtilization.titleJP) && C4448t.a(this.titleEN, dataUtilization.titleEN) && C4448t.a(this.processValueJp, dataUtilization.processValueJp) && C4448t.a(this.processValueEn, dataUtilization.processValueEn) && C4448t.a(this.actionType, dataUtilization.actionType) && C4448t.a(this.maLabel, dataUtilization.maLabel) && this.sortID == dataUtilization.sortID && C4448t.a(this.feedType, dataUtilization.feedType) && C4448t.a(this.card, dataUtilization.card);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSortID() {
        return this.sortID;
    }

    public final String g() {
        return C4369e0.f46862a.c() ? this.titleJP : this.titleEN;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitleJP() {
        return this.titleJP;
    }

    public int hashCode() {
        int iHashCode = ((((this.imageUrl.hashCode() * 31) + this.titleJP.hashCode()) * 31) + this.titleEN.hashCode()) * 31;
        String str = this.processValueJp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.processValueEn;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actionType;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.maLabel.hashCode()) * 31) + Integer.hashCode(this.sortID)) * 31) + this.feedType.hashCode()) * 31;
        Card card = this.card;
        return iHashCode4 + (card != null ? card.hashCode() : 0);
    }

    public String toString() {
        return "DataUtilization(imageUrl=" + this.imageUrl + ", titleJP=" + this.titleJP + ", titleEN=" + this.titleEN + ", processValueJp=" + this.processValueJp + ", processValueEn=" + this.processValueEn + ", actionType=" + this.actionType + ", maLabel=" + this.maLabel + ", sortID=" + this.sortID + ", feedType=" + this.feedType + ", card=" + this.card + ")";
    }
}
