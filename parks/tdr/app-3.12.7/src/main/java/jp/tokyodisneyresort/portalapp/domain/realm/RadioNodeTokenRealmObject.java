package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.O4;
import io.realm.W;
import io.realm.internal.o;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RadioNodeTokenRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0004\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/RadioNodeTokenRealmObject;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "bleIdentifierRealmList", "Ljava/util/Date;", "expirationDateTime", "", "guestOptInPreference", "<init>", "(Lio/realm/W;Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setBleIdentifierRealmList", "(Lio/realm/W;)V", "b", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "Jn", "(Ljava/util/Date;)V", "c", "Z", "In", "()Z", "Kn", "(Z)V", "", "Gn", "()Ljava/util/List;", "bleIdentifiers", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RadioNodeTokenRealmObject extends AbstractC3465c0 implements O4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private W<RealmString> bleIdentifierRealmList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Date expirationDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean guestOptInPreference;

    /* JADX WARN: Multi-variable type inference failed */
    public RadioNodeTokenRealmObject() {
        this(null, null, false, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public W<RealmString> Fn() {
        return getBleIdentifierRealmList();
    }

    public List<String> Gn() {
        W<RealmString> wFn = Fn();
        ArrayList arrayList = new ArrayList(C4423q.v(wFn, 10));
        Iterator<RealmString> it = wFn.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().Fn());
        }
        return arrayList;
    }

    public Date Hn() {
        return getExpirationDateTime();
    }

    public boolean In() {
        return getGuestOptInPreference();
    }

    /* JADX INFO: renamed from: Jb, reason: from getter */
    public Date getExpirationDateTime() {
        return this.expirationDateTime;
    }

    public void Jn(Date date) {
        C4448t.f(date, "<set-?>");
        da(date);
    }

    public void Kn(boolean z10) {
        Uk(z10);
    }

    public void Uk(boolean z10) {
        this.guestOptInPreference = z10;
    }

    /* JADX INFO: renamed from: W6, reason: from getter */
    public W getBleIdentifierRealmList() {
        return this.bleIdentifierRealmList;
    }

    public void da(Date date) {
        this.expirationDateTime = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioNodeTokenRealmObject)) {
            return false;
        }
        RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) other;
        return C4448t.a(Fn(), radioNodeTokenRealmObject.Fn()) && C4448t.a(Hn(), radioNodeTokenRealmObject.Hn()) && In() == radioNodeTokenRealmObject.In();
    }

    public int hashCode() {
        return (((Fn().hashCode() * 31) + Hn().hashCode()) * 31) + Boolean.hashCode(In());
    }

    /* JADX INFO: renamed from: hb, reason: from getter */
    public boolean getGuestOptInPreference() {
        return this.guestOptInPreference;
    }

    public void nm(W w10) {
        this.bleIdentifierRealmList = w10;
    }

    public String toString() {
        return "RadioNodeTokenRealmObject(bleIdentifierRealmList=" + Fn() + ", expirationDateTime=" + Hn() + ", guestOptInPreference=" + In() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RadioNodeTokenRealmObject(W w10, Date date, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadioNodeTokenRealmObject(W<RealmString> bleIdentifierRealmList, Date expirationDateTime, boolean z10) {
        C4448t.f(bleIdentifierRealmList, "bleIdentifierRealmList");
        C4448t.f(expirationDateTime, "expirationDateTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        nm(bleIdentifierRealmList);
        da(expirationDateTime);
        Uk(z10);
    }
}
