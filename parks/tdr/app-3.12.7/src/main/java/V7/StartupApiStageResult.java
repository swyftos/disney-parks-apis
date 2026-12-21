package V7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.F, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"LV7/F;", "", "LV7/L;", "loggedInAccountBasicInformationResult", "LV7/K;", "loggedInAccountAdditionalInformationResult", "", "LV7/E;", "optionalInformationResults", "<init>", "(LV7/L;LV7/K;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LV7/L;", "b", "()LV7/L;", "LV7/K;", "()LV7/K;", "c", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupApiStageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupLoggedInAccountBasicInformationResult loggedInAccountBasicInformationResult;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupLoggedInAccountAdditionalInformationResult loggedInAccountAdditionalInformationResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<StartupApiCallResult> optionalInformationResults;

    public StartupApiStageResult(StartupLoggedInAccountBasicInformationResult loggedInAccountBasicInformationResult, StartupLoggedInAccountAdditionalInformationResult loggedInAccountAdditionalInformationResult, List<StartupApiCallResult> optionalInformationResults) {
        C4448t.f(loggedInAccountBasicInformationResult, "loggedInAccountBasicInformationResult");
        C4448t.f(loggedInAccountAdditionalInformationResult, "loggedInAccountAdditionalInformationResult");
        C4448t.f(optionalInformationResults, "optionalInformationResults");
        this.loggedInAccountBasicInformationResult = loggedInAccountBasicInformationResult;
        this.loggedInAccountAdditionalInformationResult = loggedInAccountAdditionalInformationResult;
        this.optionalInformationResults = optionalInformationResults;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StartupLoggedInAccountAdditionalInformationResult getLoggedInAccountAdditionalInformationResult() {
        return this.loggedInAccountAdditionalInformationResult;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StartupLoggedInAccountBasicInformationResult getLoggedInAccountBasicInformationResult() {
        return this.loggedInAccountBasicInformationResult;
    }

    public final List<StartupApiCallResult> c() {
        return this.optionalInformationResults;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupApiStageResult)) {
            return false;
        }
        StartupApiStageResult startupApiStageResult = (StartupApiStageResult) other;
        return C4448t.a(this.loggedInAccountBasicInformationResult, startupApiStageResult.loggedInAccountBasicInformationResult) && C4448t.a(this.loggedInAccountAdditionalInformationResult, startupApiStageResult.loggedInAccountAdditionalInformationResult) && C4448t.a(this.optionalInformationResults, startupApiStageResult.optionalInformationResults);
    }

    public int hashCode() {
        return (((this.loggedInAccountBasicInformationResult.hashCode() * 31) + this.loggedInAccountAdditionalInformationResult.hashCode()) * 31) + this.optionalInformationResults.hashCode();
    }

    public String toString() {
        return "StartupApiStageResult(loggedInAccountBasicInformationResult=" + this.loggedInAccountBasicInformationResult + ", loggedInAccountAdditionalInformationResult=" + this.loggedInAccountAdditionalInformationResult + ", optionalInformationResults=" + this.optionalInformationResults + ")";
    }
}
