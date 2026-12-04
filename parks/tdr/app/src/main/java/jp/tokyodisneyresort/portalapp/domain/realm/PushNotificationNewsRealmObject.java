package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.H4;
import io.realm.internal.o;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.utils.e;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import ya.c1;

/* JADX INFO: compiled from: PushNotificationNewsRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u001aR*\u00101\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0017\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u001aR(\u00107\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/PushNotificationNewsRealmObject;", "Lio/realm/c0;", "", "id", "Ljava/util/Date;", "notifyDate", "title", "detail", "processValue", "actionType", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "hn", "(Ljava/util/Date;)V", "c", "getTitle", "kn", "d", "bn", "gn", "e", "dn", "in", "f", "Zm", "fn", "value", "g", "en", "jn", "swid", "Ljp/tokyodisneyresort/portalapp/utils/e$b;", "an", "()Ljp/tokyodisneyresort/portalapp/utils/e$b;", "setActionTypeEnum", "(Ljp/tokyodisneyresort/portalapp/utils/e$b;)V", "actionTypeEnum", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PushNotificationNewsRealmObject extends AbstractC1490c0 implements H4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Date notifyDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String detail;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String processValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String actionType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String swid;

    /* JADX WARN: Multi-variable type inference failed */
    public PushNotificationNewsRealmObject() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public String getDetail() {
        return this.detail;
    }

    public void N(String str) {
        this.id = str;
    }

    public void Nd(Date date) {
        this.notifyDate = date;
    }

    public String Zm() {
        return getActionType();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public e.b an() {
        Object next;
        Iterator it = e.b.b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (t.a(((e.b) next).l(), Zm())) {
                return (e.b) next;
            }
        }
        next = null;
        return (e.b) next;
    }

    /* JADX INFO: renamed from: be, reason: from getter */
    public Date getNotifyDate() {
        return this.notifyDate;
    }

    public String bn() {
        return getDetail();
    }

    public Date cn() {
        return getNotifyDate();
    }

    public String dn() {
        return getProcessValue();
    }

    public String en() {
        return c1.b(getSwid());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushNotificationNewsRealmObject)) {
            return false;
        }
        PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) other;
        return t.a(getId(), pushNotificationNewsRealmObject.getId()) && t.a(cn(), pushNotificationNewsRealmObject.cn()) && t.a(getTitle(), pushNotificationNewsRealmObject.getTitle()) && t.a(bn(), pushNotificationNewsRealmObject.bn()) && t.a(dn(), pushNotificationNewsRealmObject.dn()) && t.a(Zm(), pushNotificationNewsRealmObject.Zm());
    }

    public void fn(String str) {
        q7(str);
    }

    public String getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public void gn(String str) {
        t.f(str, "<set-?>");
        z6(str);
    }

    public void h5(String str) {
        this.swid = str;
    }

    public int hashCode() {
        return (((((((((getId().hashCode() * 31) + cn().hashCode()) * 31) + getTitle().hashCode()) * 31) + bn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    /* JADX INFO: renamed from: hg, reason: from getter */
    public String getProcessValue() {
        return this.processValue;
    }

    public void hn(Date date) {
        t.f(date, "<set-?>");
        Nd(date);
    }

    public void i(String str) {
        this.title = str;
    }

    public void in(String str) {
        xe(str);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void jn(String str) {
        t.f(str, "value");
        h5(c1.c(str));
    }

    public void kn(String str) {
        t.f(str, "<set-?>");
        i(str);
    }

    /* JADX INFO: renamed from: n6, reason: from getter */
    public String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: pa, reason: from getter */
    public String getActionType() {
        return this.actionType;
    }

    public void q7(String str) {
        this.actionType = str;
    }

    public String toString() {
        return "PushNotificationNewsRealmObject(id=" + getId() + ", notifyDate=" + cn() + ", title=" + getTitle() + ", detail=" + bn() + ", processValue=" + dn() + ", actionType=" + Zm() + ")";
    }

    public void xe(String str) {
        this.processValue = str;
    }

    public void z6(String str) {
        this.detail = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PushNotificationNewsRealmObject(String str, Date date, String str2, String str3, String str4, String str5, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PushNotificationNewsRealmObject(String str, Date date, String str2, String str3, String str4, String str5) {
        t.f(str, "id");
        t.f(date, "notifyDate");
        t.f(str2, "title");
        t.f(str3, "detail");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        Nd(date);
        i(str2);
        z6(str3);
        xe(str4);
        q7(str5);
        h5("");
    }
}
