package p205p8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: p8.c, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TicketGroupUpdateResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lp8/c;", "", "Lp8/f;", "step", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Lp8/f;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lp8/f;", "b", "()Lp8/f;", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TicketGroupUpdateError {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC4810f step;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception exception;

    public TicketGroupUpdateError(EnumC4810f step, Exception exception) {
        C4448t.f(step, "step");
        C4448t.f(exception, "exception");
        this.step = step;
        this.exception = exception;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC4810f getStep() {
        return this.step;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketGroupUpdateError)) {
            return false;
        }
        TicketGroupUpdateError ticketGroupUpdateError = (TicketGroupUpdateError) other;
        return this.step == ticketGroupUpdateError.step && C4448t.a(this.exception, ticketGroupUpdateError.exception);
    }

    public int hashCode() {
        return (this.step.hashCode() * 31) + this.exception.hashCode();
    }

    public String toString() {
        return "TicketGroupUpdateError(step=" + this.step + ", exception=" + this.exception + ")";
    }
}
