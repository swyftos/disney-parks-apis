package jp.tokyodisneyresort.portalapp.domain.realm;

import O7.A;
import O7.EnumC0733z;
import io.realm.AbstractC1490c0;
import io.realm.F4;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import ta.m;

/* JADX INFO: compiled from: NewsRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010(R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010(R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\f\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\"\u0010\r\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u00106\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010%\u001a\u0004\bB\u0010\u0016\"\u0004\bC\u0010(R(\u0010J\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010P\u001a\u0004\u0018\u00010K2\b\u0010E\u001a\u0004\u0018\u00010K8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/NewsRealmObject;", "Lio/realm/c0;", "", "id", "", "category", "title", "detail", "Ljava/util/Date;", "startAt", "", "isNew", "shouldMarkAsRead", "isIgnoredNotice", "target", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZZZLjava/lang/String;)V", "Lta/m;", "ticketVisitedType", "in", "(Lta/m;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Zm", "jn", "(Ljava/lang/String;)V", "c", "getTitle", "qn", "d", "bn", "kn", "e", "Ljava/util/Date;", "dn", "()Ljava/util/Date;", "on", "(Ljava/util/Date;)V", "f", "Z", "hn", "()Z", "mn", "(Z)V", "g", "cn", "nn", "h", "gn", "ln", "i", "en", "pn", "LO7/z;", "value", "an", "()LO7/z;", "setCategoryEnum", "(LO7/z;)V", "categoryEnum", "LO7/A;", "fn", "()LO7/A;", "setTargetEnum", "(LO7/A;)V", "targetEnum", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class NewsRealmObject extends AbstractC1490c0 implements F4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String category;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String detail;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Date startAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isNew;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean shouldMarkAsRead;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isIgnoredNotice;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private String target;

    /* JADX INFO: compiled from: NewsRealmObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewsRealmObject() {
        this(0L, null, null, null, null, false, false, false, null, 511, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public String getDetail() {
        return this.detail;
    }

    public void Hc(String str) {
        this.target = str;
    }

    /* JADX INFO: renamed from: Hf, reason: from getter */
    public String getCategory() {
        return this.category;
    }

    public void Pi(String str) {
        this.category = str;
    }

    public void Qk(boolean z) {
        this.isIgnoredNotice = z;
    }

    /* JADX INFO: renamed from: Re, reason: from getter */
    public boolean getIsIgnoredNotice() {
        return this.isIgnoredNotice;
    }

    /* JADX INFO: renamed from: Wd, reason: from getter */
    public boolean getShouldMarkAsRead() {
        return this.shouldMarkAsRead;
    }

    public String Zm() {
        return getCategory();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public EnumC0733z an() {
        for (EnumC0733z enumC0733z : EnumC0733z.values()) {
            if (t.a(enumC0733z.getValue(), Zm())) {
                return enumC0733z;
            }
        }
        return null;
    }

    public String bn() {
        return getDetail();
    }

    public boolean cn() {
        return getShouldMarkAsRead();
    }

    public void d(long j) {
        this.id = j;
    }

    public Date dn() {
        return getStartAt();
    }

    public String en() {
        return getTarget();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsRealmObject)) {
            return false;
        }
        NewsRealmObject newsRealmObject = (NewsRealmObject) other;
        return getId() == newsRealmObject.getId() && t.a(Zm(), newsRealmObject.Zm()) && t.a(getTitle(), newsRealmObject.getTitle()) && t.a(bn(), newsRealmObject.bn()) && t.a(dn(), newsRealmObject.dn()) && hn() == newsRealmObject.hn() && cn() == newsRealmObject.cn() && gn() == newsRealmObject.gn() && t.a(en(), newsRealmObject.en());
    }

    public void f8(boolean z) {
        this.shouldMarkAsRead = z;
    }

    public A fn() {
        for (A a2 : A.values()) {
            if (t.a(a2.getValue(), en())) {
                return a2;
            }
        }
        return null;
    }

    public long getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public boolean gn() {
        return getIsIgnoredNotice();
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(getId()) * 31) + Zm().hashCode()) * 31) + getTitle().hashCode()) * 31) + bn().hashCode()) * 31) + dn().hashCode()) * 31) + Boolean.hashCode(hn())) * 31) + Boolean.hashCode(cn())) * 31) + Boolean.hashCode(gn())) * 31) + (en() == null ? 0 : en().hashCode());
    }

    public boolean hn() {
        return getIsNew();
    }

    public void i(String str) {
        this.title = str;
    }

    public boolean in(m ticketVisitedType) {
        t.f(ticketVisitedType, "ticketVisitedType");
        A aFn = fn();
        int i = aFn == null ? -1 : a.a[aFn.ordinal()];
        if (i == 1) {
            return ticketVisitedType != m.b;
        }
        if (i == 2) {
            return ticketVisitedType == m.b;
        }
        if (i != 3) {
            return i != 4 || ticketVisitedType == m.d || ticketVisitedType == m.e;
        }
        return ticketVisitedType == m.c || ticketVisitedType == m.e;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void j7(boolean z) {
        this.isNew = z;
    }

    public void jn(String str) {
        t.f(str, "<set-?>");
        Pi(str);
    }

    public void kn(String str) {
        t.f(str, "<set-?>");
        z6(str);
    }

    public void ln(boolean z) {
        Qk(z);
    }

    public void mn(boolean z) {
        j7(z);
    }

    public void nn(boolean z) {
        f8(z);
    }

    public void on(Date date) {
        t.f(date, "<set-?>");
        B(date);
    }

    public void pn(String str) {
        Hc(str);
    }

    public void qn(String str) {
        t.f(str, "<set-?>");
        i(str);
    }

    public String toString() {
        return "NewsRealmObject(id=" + getId() + ", category=" + Zm() + ", title=" + getTitle() + ", detail=" + bn() + ", startAt=" + dn() + ", isNew=" + hn() + ", shouldMarkAsRead=" + cn() + ", isIgnoredNotice=" + gn() + ", target=" + en() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: x9, reason: from getter */
    public boolean getIsNew() {
        return this.isNew;
    }

    public void z6(String str) {
        this.detail = str;
    }

    /* JADX INFO: renamed from: ze, reason: from getter */
    public String getTarget() {
        return this.target;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NewsRealmObject(long j, String str, String str2, String str3, Date date, boolean z, boolean z2, boolean z3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? new Date() : date, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewsRealmObject(long j, String str, String str2, String str3, Date date, boolean z, boolean z2, boolean z3, String str4) {
        t.f(str, "category");
        t.f(str2, "title");
        t.f(str3, "detail");
        t.f(date, "startAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        Pi(str);
        i(str2);
        z6(str3);
        B(date);
        j7(z);
        f8(z2);
        Qk(z3);
        Hc(str4);
    }
}
