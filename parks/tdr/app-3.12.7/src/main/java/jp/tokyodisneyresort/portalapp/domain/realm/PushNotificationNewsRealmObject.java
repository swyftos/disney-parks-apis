package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.N4;
import io.realm.internal.o;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.utils.C4372g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.e1;

/* JADX INFO: compiled from: PushNotificationNewsRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u001aR*\u00101\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0017\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u001aR(\u00107\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;", "Lio/realm/c0;", "", "id", "Ljava/util/Date;", "notifyDate", "title", "detail", "processValue", "actionType", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "In", "()Ljava/util/Date;", "Nn", "(Ljava/util/Date;)V", "c", "getTitle", "Qn", "d", "Hn", "Mn", "e", "Jn", "On", "f", "Fn", "Ln", "value", "g", "Kn", "Pn", "swid", "Ljp/tokyodisneyresort/portalapp/utils/g$b;", "Gn", "()Ljp/tokyodisneyresort/portalapp/utils/g$b;", "setActionTypeEnum", "(Ljp/tokyodisneyresort/portalapp/utils/g$b;)V", "actionTypeEnum", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PushNotificationNewsRealmObject extends AbstractC3465c0 implements N4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Date notifyDate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String detail;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String processValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String actionType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String swid;

    /* JADX WARN: Multi-variable type inference failed */
    public PushNotificationNewsRealmObject() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public String getDetail() {
        return this.detail;
    }

    public String Fn() {
        return getActionType();
    }

    public C4372g.b Gn() {
        C4372g.b next;
        Iterator<C4372g.b> it = C4372g.b.b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C4448t.a(next.getValue(), Fn())) {
                return next;
            }
        }
        next = null;
        return next;
    }

    public String Hn() {
        return getDetail();
    }

    public Date In() {
        return getNotifyDate();
    }

    public String Jn() {
        return getProcessValue();
    }

    public String Kn() {
        return e1.b(getSwid());
    }

    public void Ln(String str) {
        r7(str);
    }

    public void Me(String str) {
        this.processValue = str;
    }

    public void Mn(String str) {
        C4448t.f(str, "<set-?>");
        z6(str);
    }

    public void N(String str) {
        this.id = str;
    }

    public void Nn(Date date) {
        C4448t.f(date, "<set-?>");
        be(date);
    }

    public void On(String str) {
        Me(str);
    }

    public void Pn(String value) {
        C4448t.f(value, "value");
        h5(e1.c(value));
    }

    public void Qn(String str) {
        C4448t.f(str, "<set-?>");
        h(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void be(Date date) {
        this.notifyDate = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushNotificationNewsRealmObject)) {
            return false;
        }
        PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) other;
        return C4448t.a(getId(), pushNotificationNewsRealmObject.getId()) && C4448t.a(In(), pushNotificationNewsRealmObject.In()) && C4448t.a(getTitle(), pushNotificationNewsRealmObject.getTitle()) && C4448t.a(Hn(), pushNotificationNewsRealmObject.Hn()) && C4448t.a(Jn(), pushNotificationNewsRealmObject.Jn()) && C4448t.a(Fn(), pushNotificationNewsRealmObject.Fn());
    }

    public String getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public void h5(String str) {
        this.swid = str;
    }

    public int hashCode() {
        return (((((((((getId().hashCode() * 31) + In().hashCode()) * 31) + getTitle().hashCode()) * 31) + Hn().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: n6, reason: from getter */
    public String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: pe, reason: from getter */
    public Date getNotifyDate() {
        return this.notifyDate;
    }

    public void r7(String str) {
        this.actionType = str;
    }

    public String toString() {
        return "PushNotificationNewsRealmObject(id=" + getId() + ", notifyDate=" + In() + ", title=" + getTitle() + ", detail=" + Hn() + ", processValue=" + Jn() + ", actionType=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: xa, reason: from getter */
    public String getActionType() {
        return this.actionType;
    }

    public void z6(String str) {
        this.detail = str;
    }

    /* JADX INFO: renamed from: zg, reason: from getter */
    public String getProcessValue() {
        return this.processValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PushNotificationNewsRealmObject(String str, Date date, String str2, String str3, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PushNotificationNewsRealmObject(String id, Date notifyDate, String title, String detail, String str, String str2) {
        C4448t.f(id, "id");
        C4448t.f(notifyDate, "notifyDate");
        C4448t.f(title, "title");
        C4448t.f(detail, "detail");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(id);
        be(notifyDate);
        h(title);
        z6(detail);
        Me(str);
        r7(str2);
        h5("");
    }
}
