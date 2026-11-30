package com.disney.id.android.uxproxy;

import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "", UXProxyConstants.InvisibleChallenge.DETAILS_KEY, "Lcom/google/gson/JsonObject;", "signature", "", UXProxyConstants.InvisibleChallenge.PROOF_OF_WORK_KEY, "", "Lcom/disney/id/android/uxproxy/ProofOfWorkChallenge;", "<init>", "(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/util/List;)V", "getDetails", "()Lcom/google/gson/JsonObject;", "getSignature", "()Ljava/lang/String;", "getProofOfWork", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PowChallengeEnvelope {
    public static final int $stable = 8;
    private final JsonObject details;
    private final List<ProofOfWorkChallenge> proofOfWork;
    private final String signature;

    public PowChallengeEnvelope(JsonObject jsonObject, String str, List<ProofOfWorkChallenge> list) {
        Intrinsics.checkNotNullParameter(jsonObject, UXProxyConstants.InvisibleChallenge.DETAILS_KEY);
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(list, UXProxyConstants.InvisibleChallenge.PROOF_OF_WORK_KEY);
        this.details = jsonObject;
        this.signature = str;
        this.proofOfWork = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PowChallengeEnvelope copy$default(PowChallengeEnvelope powChallengeEnvelope, JsonObject jsonObject, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            jsonObject = powChallengeEnvelope.details;
        }
        if ((i & 2) != 0) {
            str = powChallengeEnvelope.signature;
        }
        if ((i & 4) != 0) {
            list = powChallengeEnvelope.proofOfWork;
        }
        return powChallengeEnvelope.copy(jsonObject, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getDetails() {
        return this.details;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final List<ProofOfWorkChallenge> component3() {
        return this.proofOfWork;
    }

    public final PowChallengeEnvelope copy(JsonObject details, String signature, List<ProofOfWorkChallenge> proofOfWork) {
        Intrinsics.checkNotNullParameter(details, UXProxyConstants.InvisibleChallenge.DETAILS_KEY);
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(proofOfWork, UXProxyConstants.InvisibleChallenge.PROOF_OF_WORK_KEY);
        return new PowChallengeEnvelope(details, signature, proofOfWork);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PowChallengeEnvelope)) {
            return false;
        }
        PowChallengeEnvelope powChallengeEnvelope = (PowChallengeEnvelope) other;
        return Intrinsics.areEqual(this.details, powChallengeEnvelope.details) && Intrinsics.areEqual(this.signature, powChallengeEnvelope.signature) && Intrinsics.areEqual(this.proofOfWork, powChallengeEnvelope.proofOfWork);
    }

    public final JsonObject getDetails() {
        return this.details;
    }

    public final List<ProofOfWorkChallenge> getProofOfWork() {
        return this.proofOfWork;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return (((this.details.hashCode() * 31) + this.signature.hashCode()) * 31) + this.proofOfWork.hashCode();
    }

    public String toString() {
        return "PowChallengeEnvelope(details=" + this.details + ", signature=" + this.signature + ", proofOfWork=" + this.proofOfWork + ")";
    }
}
