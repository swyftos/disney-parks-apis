package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1621w0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilityScheduleResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "entertainments", "<init>", "(Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "an", "()Lio/realm/W;", "cn", "(Lio/realm/W;)V", "b", "Zm", "bn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityScheduleResponse extends AbstractC1490c0 implements InterfaceC1621w0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("greetings")
    private W<GreetingSchedule> greetings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("entertainments")
    private W<EntertainmentSchedule> entertainments;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public FacilityScheduleResponse() {
        W w = null;
        this(w, w, 3, w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void E2(W w) {
        this.entertainments = w;
    }

    /* JADX INFO: renamed from: Q1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public W<EntertainmentSchedule> Zm() {
        return getEntertainments();
    }

    public W<GreetingSchedule> an() {
        return getGreetings();
    }

    public void bn(W<EntertainmentSchedule> w) {
        t.f(w, "<set-?>");
        E2(w);
    }

    public void cn(W<GreetingSchedule> w) {
        t.f(w, "<set-?>");
        k2(w);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityScheduleResponse)) {
            return false;
        }
        FacilityScheduleResponse facilityScheduleResponse = (FacilityScheduleResponse) other;
        return t.a(an(), facilityScheduleResponse.an()) && t.a(Zm(), facilityScheduleResponse.Zm());
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Zm().hashCode();
    }

    public void k2(W w) {
        this.greetings = w;
    }

    /* JADX INFO: renamed from: p2, reason: from getter */
    public W getEntertainments() {
        return this.entertainments;
    }

    public String toString() {
        return "FacilityScheduleResponse(greetings=" + an() + ", entertainments=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityScheduleResponse(W w, W w2, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityScheduleResponse(W<GreetingSchedule> w, W<EntertainmentSchedule> w2) {
        t.f(w, "greetings");
        t.f(w2, "entertainments");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        k2(w);
        E2(w2);
    }
}
