package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.I4;
import io.realm.W;
import io.realm.internal.o;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: RadioNodeTokenRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0004\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "bleIdentifierRealmList", "Ljava/util/Date;", "expirationDateTime", "", "guestOptInPreference", "<init>", "(Lio/realm/W;Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setBleIdentifierRealmList", "(Lio/realm/W;)V", "b", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "dn", "(Ljava/util/Date;)V", "c", "Z", "cn", "()Z", "en", "(Z)V", "", "an", "()Ljava/util/List;", "bleIdentifiers", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RadioNodeTokenRealmObject extends AbstractC1490c0 implements I4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private W<RealmString> bleIdentifierRealmList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Date expirationDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean guestOptInPreference;

    /* JADX WARN: Multi-variable type inference failed */
    public RadioNodeTokenRealmObject() {
        this(null, null, false, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Kl(W w) {
        this.bleIdentifierRealmList = w;
    }

    /* JADX INFO: renamed from: W6, reason: from getter */
    public W getBleIdentifierRealmList() {
        return this.bleIdentifierRealmList;
    }

    public void W9(Date date) {
        this.expirationDateTime = date;
    }

    /* JADX INFO: renamed from: Xa, reason: from getter */
    public boolean getGuestOptInPreference() {
        return this.guestOptInPreference;
    }

    public W<RealmString> Zm() {
        return getBleIdentifierRealmList();
    }

    public List<String> an() {
        W<RealmString> wZm = Zm();
        ArrayList arrayList = new ArrayList(q.v(wZm, 10));
        Iterator<RealmString> it = wZm.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().Zm());
        }
        return arrayList;
    }

    public Date bn() {
        return getExpirationDateTime();
    }

    public boolean cn() {
        return getGuestOptInPreference();
    }

    public void dn(Date date) {
        t.f(date, "<set-?>");
        W9(date);
    }

    public void en(boolean z) {
        uk(z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioNodeTokenRealmObject)) {
            return false;
        }
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) other;
        return t.a(Zm(), radioNodeTokenRealmObject.Zm()) && t.a(bn(), radioNodeTokenRealmObject.bn()) && cn() == radioNodeTokenRealmObject.cn();
    }

    public int hashCode() {
        return (((Zm().hashCode() * 31) + bn().hashCode()) * 31) + Boolean.hashCode(cn());
    }

    public String toString() {
        return "RadioNodeTokenRealmObject(bleIdentifierRealmList=" + Zm() + ", expirationDateTime=" + bn() + ", guestOptInPreference=" + cn() + ")";
    }

    public void uk(boolean z) {
        this.guestOptInPreference = z;
    }

    /* JADX INFO: renamed from: yb, reason: from getter */
    public Date getExpirationDateTime() {
        return this.expirationDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RadioNodeTokenRealmObject(W w, Date date, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioNodeTokenRealmObject(W<RealmString> w, Date date, boolean z) {
        t.f(w, "bleIdentifierRealmList");
        t.f(date, "expirationDateTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Kl(w);
        W9(date);
        uk(z);
    }
}
