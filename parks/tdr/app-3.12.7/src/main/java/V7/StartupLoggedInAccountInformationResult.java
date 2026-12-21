package V7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.M, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"LV7/M;", "", "LV7/L;", "basicInformationResult", "LV7/K;", "additionalInformationResult", "LV7/V;", "ticketPostProcessingResult", "<init>", "(LV7/L;LV7/K;LV7/V;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LV7/L;", "b", "()LV7/L;", "LV7/K;", "()LV7/K;", "c", "LV7/V;", "()LV7/V;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupLoggedInAccountInformationResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupLoggedInAccountBasicInformationResult basicInformationResult;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupLoggedInAccountAdditionalInformationResult additionalInformationResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketPostProcessingResult ticketPostProcessingResult;

    public StartupLoggedInAccountInformationResult(StartupLoggedInAccountBasicInformationResult basicInformationResult, StartupLoggedInAccountAdditionalInformationResult additionalInformationResult, TicketPostProcessingResult ticketPostProcessingResult) {
        C4448t.f(basicInformationResult, "basicInformationResult");
        C4448t.f(additionalInformationResult, "additionalInformationResult");
        C4448t.f(ticketPostProcessingResult, "ticketPostProcessingResult");
        this.basicInformationResult = basicInformationResult;
        this.additionalInformationResult = additionalInformationResult;
        this.ticketPostProcessingResult = ticketPostProcessingResult;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StartupLoggedInAccountAdditionalInformationResult getAdditionalInformationResult() {
        return this.additionalInformationResult;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StartupLoggedInAccountBasicInformationResult getBasicInformationResult() {
        return this.basicInformationResult;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TicketPostProcessingResult getTicketPostProcessingResult() {
        return this.ticketPostProcessingResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupLoggedInAccountInformationResult)) {
            return false;
        }
        StartupLoggedInAccountInformationResult startupLoggedInAccountInformationResult = (StartupLoggedInAccountInformationResult) other;
        return C4448t.a(this.basicInformationResult, startupLoggedInAccountInformationResult.basicInformationResult) && C4448t.a(this.additionalInformationResult, startupLoggedInAccountInformationResult.additionalInformationResult) && C4448t.a(this.ticketPostProcessingResult, startupLoggedInAccountInformationResult.ticketPostProcessingResult);
    }

    public int hashCode() {
        return (((this.basicInformationResult.hashCode() * 31) + this.additionalInformationResult.hashCode()) * 31) + this.ticketPostProcessingResult.hashCode();
    }

    public String toString() {
        return "StartupLoggedInAccountInformationResult(basicInformationResult=" + this.basicInformationResult + ", additionalInformationResult=" + this.additionalInformationResult + ", ticketPostProcessingResult=" + this.ticketPostProcessingResult + ")";
    }
}
