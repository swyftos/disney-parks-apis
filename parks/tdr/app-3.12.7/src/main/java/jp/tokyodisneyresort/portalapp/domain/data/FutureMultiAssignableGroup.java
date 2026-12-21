package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3558o2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FutureMultiAssignableGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0096\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableGroup;", "Lio/realm/c0;", "Ljava/util/Date;", "date", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableMember;", "members", "<init>", "(Ljava/util/Date;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "b", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setMembers", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FutureMultiAssignableGroup extends AbstractC3465c0 implements InterfaceC3558o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("members")
    private W<FutureMultiAssignableMember> members;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableGroup() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Bf(W w10) {
        this.members = w10;
    }

    public Date Fn() {
        return getDate();
    }

    public W<FutureMultiAssignableMember> Gn() {
        return getMembers();
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: Yc, reason: from getter */
    public W getMembers() {
        return this.members;
    }

    public void e2(Date date) {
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
        return C4448t.a(Fn(), futureMultiAssignableGroup.Fn()) && C4448t.a(Gn(), futureMultiAssignableGroup.Gn());
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + Gn().hashCode();
    }

    public String toString() {
        return "FutureMultiAssignableGroup(date=" + Fn() + ", members=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FutureMultiAssignableGroup(Date date, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignableGroup(Date date, W<FutureMultiAssignableMember> members) {
        C4448t.f(date, "date");
        C4448t.f(members, "members");
        if (this instanceof o) {
            ((o) this).jj();
        }
        e2(date);
        Bf(members);
    }
}
