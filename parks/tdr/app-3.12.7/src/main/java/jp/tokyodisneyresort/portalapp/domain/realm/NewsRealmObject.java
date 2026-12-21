package jp.tokyodisneyresort.portalapp.domain.realm;

import L7.A;
import L7.EnumC1465z;
import io.realm.AbstractC3465c0;
import io.realm.L4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p246sa.m;

/* JADX INFO: compiled from: NewsRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010(R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010(R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\f\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\"\u0010\r\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u00106\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010%\u001a\u0004\bB\u0010\u0016\"\u0004\bC\u0010(R(\u0010J\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010P\u001a\u0004\u0018\u00010K2\b\u0010E\u001a\u0004\u0018\u00010K8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "Lio/realm/c0;", "", "id", "", "category", "title", "detail", "Ljava/util/Date;", "startAt", "", "isNew", "shouldMarkAsRead", "isIgnoredNotice", "target", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZZZLjava/lang/String;)V", "Lsa/m;", "ticketVisitedType", "On", "(Lsa/m;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Fn", "Pn", "(Ljava/lang/String;)V", "c", "getTitle", "Wn", "d", "Hn", "Qn", "e", "Ljava/util/Date;", "Jn", "()Ljava/util/Date;", "Un", "(Ljava/util/Date;)V", "f", "Z", "Nn", "()Z", "Sn", "(Z)V", "g", "In", "Tn", "h", "Mn", "Rn", "i", "Kn", "Vn", "LL7/z;", "value", "Gn", "()LL7/z;", "setCategoryEnum", "(LL7/z;)V", "categoryEnum", "LL7/A;", "Ln", "()LL7/A;", "setTargetEnum", "(LL7/A;)V", "targetEnum", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class NewsRealmObject extends AbstractC3465c0 implements L4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String category;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String detail;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Date startAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isNew;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean shouldMarkAsRead;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isIgnoredNotice;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String target;

    /* JADX INFO: compiled from: NewsRealmObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40043a;

        static {
            int[] iArr = new int[A.values().length];
            try {
                iArr[A.TICKET_USED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A.TICKET_UNUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A.TICKET_TDL_USED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A.TICKET_TDS_USED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f40043a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewsRealmObject() {
        this(0L, null, null, null, null, false, false, false, null, 511, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: E9, reason: from getter */
    public boolean getIsNew() {
        return this.isNew;
    }

    public String Fn() {
        return getCategory();
    }

    public EnumC1465z Gn() {
        for (EnumC1465z enumC1465z : EnumC1465z.values()) {
            if (C4448t.a(enumC1465z.getValue(), Fn())) {
                return enumC1465z;
            }
        }
        return null;
    }

    public String Hn() {
        return getDetail();
    }

    public boolean In() {
        return getShouldMarkAsRead();
    }

    public Date Jn() {
        return getStartAt();
    }

    public String Kn() {
        return getTarget();
    }

    public A Ln() {
        for (A a10 : A.values()) {
            if (C4448t.a(a10.getValue(), Kn())) {
                return a10;
            }
        }
        return null;
    }

    public boolean Mn() {
        return getIsIgnoredNotice();
    }

    public boolean Nn() {
        return getIsNew();
    }

    /* JADX INFO: renamed from: Oe, reason: from getter */
    public String getTarget() {
        return this.target;
    }

    public boolean On(m ticketVisitedType) {
        C4448t.f(ticketVisitedType, "ticketVisitedType");
        A aLn = Ln();
        int i10 = aLn == null ? -1 : a.f40043a[aLn.ordinal()];
        if (i10 == 1) {
            return ticketVisitedType != m.NONE;
        }
        if (i10 == 2) {
            return ticketVisitedType == m.NONE;
        }
        if (i10 != 3) {
            return i10 != 4 || ticketVisitedType == m.TDS_ONLY || ticketVisitedType == m.TDL_TDS;
        }
        return ticketVisitedType == m.TDL_ONLY || ticketVisitedType == m.TDL_TDS;
    }

    public void Pn(String str) {
        C4448t.f(str, "<set-?>");
        oj(str);
    }

    public void Qn(String str) {
        C4448t.f(str, "<set-?>");
        z6(str);
    }

    public void Rn(boolean z10) {
        sl(z10);
    }

    public void Sn(boolean z10) {
        k7(z10);
    }

    public void Tn(boolean z10) {
        j8(z10);
    }

    public void Uc(String str) {
        this.target = str;
    }

    public void Un(Date date) {
        C4448t.f(date, "<set-?>");
        B(date);
    }

    public void Vn(String str) {
        Uc(str);
    }

    public void Wn(String str) {
        C4448t.f(str, "<set-?>");
        h(str);
    }

    /* JADX INFO: renamed from: Yf, reason: from getter */
    public String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsRealmObject)) {
            return false;
        }
        NewsRealmObject newsRealmObject = (NewsRealmObject) other;
        return getId() == newsRealmObject.getId() && C4448t.a(Fn(), newsRealmObject.Fn()) && C4448t.a(getTitle(), newsRealmObject.getTitle()) && C4448t.a(Hn(), newsRealmObject.Hn()) && C4448t.a(Jn(), newsRealmObject.Jn()) && Nn() == newsRealmObject.Nn() && In() == newsRealmObject.In() && Mn() == newsRealmObject.Mn() && C4448t.a(Kn(), newsRealmObject.Kn());
    }

    public long getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(getId()) * 31) + Fn().hashCode()) * 31) + getTitle().hashCode()) * 31) + Hn().hashCode()) * 31) + Jn().hashCode()) * 31) + Boolean.hashCode(Nn())) * 31) + Boolean.hashCode(In())) * 31) + Boolean.hashCode(Mn())) * 31) + (Kn() == null ? 0 : Kn().hashCode());
    }

    /* JADX INFO: renamed from: hf, reason: from getter */
    public boolean getIsIgnoredNotice() {
        return this.isIgnoredNotice;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j8(boolean z10) {
        this.shouldMarkAsRead = z10;
    }

    public void k7(boolean z10) {
        this.isNew = z10;
    }

    /* JADX INFO: renamed from: ke, reason: from getter */
    public boolean getShouldMarkAsRead() {
        return this.shouldMarkAsRead;
    }

    public void oj(String str) {
        this.category = str;
    }

    public void sl(boolean z10) {
        this.isIgnoredNotice = z10;
    }

    public String toString() {
        return "NewsRealmObject(id=" + getId() + ", category=" + Fn() + ", title=" + getTitle() + ", detail=" + Hn() + ", startAt=" + Jn() + ", isNew=" + Nn() + ", shouldMarkAsRead=" + In() + ", isIgnoredNotice=" + Mn() + ", target=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    public void z6(String str) {
        this.detail = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NewsRealmObject(long j10, String str, String str2, String str3, Date date, boolean z10, boolean z11, boolean z12, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? new Date() : date, (i10 & 32) != 0 ? true : z10, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? false : z12, (i10 & 256) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewsRealmObject(long j10, String category, String title, String detail, Date startAt, boolean z10, boolean z11, boolean z12, String str) {
        C4448t.f(category, "category");
        C4448t.f(title, "title");
        C4448t.f(detail, "detail");
        C4448t.f(startAt, "startAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        oj(category);
        h(title);
        z6(detail);
        B(startAt);
        k7(z10);
        j8(z11);
        sl(z12);
        Uc(str);
    }
}
