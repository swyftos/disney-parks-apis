package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1565l2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FutureMultiAssignableGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0096\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableGroup;", "Lio/realm/c0;", "Ljava/util/Date;", "date", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableMember;", "members", "<init>", "(Ljava/util/Date;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Zm", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "b", "Lio/realm/W;", "an", "()Lio/realm/W;", "setMembers", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FutureMultiAssignableGroup extends AbstractC1490c0 implements InterfaceC1565l2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("members")
    private W<FutureMultiAssignableMember> members;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableGroup() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Lc, reason: from getter */
    public W getMembers() {
        return this.members;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    public Date Zm() {
        return getDate();
    }

    public W<FutureMultiAssignableMember> an() {
        return getMembers();
    }

    public void d2(Date date) {
        this.date = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureMultiAssignableGroup)) {
            return false;
        }
        FutureMultiAssignableGroup futureMultiAssignableGroup = (FutureMultiAssignableGroup) other;
        return t.a(Zm(), futureMultiAssignableGroup.Zm()) && t.a(an(), futureMultiAssignableGroup.an());
    }

    public int hashCode() {
        return (Zm().hashCode() * 31) + an().hashCode();
    }

    public void lf(W w) {
        this.members = w;
    }

    public String toString() {
        return "FutureMultiAssignableGroup(date=" + Zm() + ", members=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FutureMultiAssignableGroup(Date date, W w, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableGroup(Date date, W<FutureMultiAssignableMember> w) {
        t.f(date, "date");
        t.f(w, "members");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d2(date);
        lf(w);
    }
}
