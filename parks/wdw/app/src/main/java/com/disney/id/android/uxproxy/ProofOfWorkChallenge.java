package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/uxproxy/ProofOfWorkChallenge;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.InvisibleChallenge.ALGORITHM_KEY, C4Constants.LogDomain.DEFAULT, UXProxyConstants.InvisibleChallenge.DIFFICULTY_KEY, C4Constants.LogDomain.DEFAULT, UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getAlgorithm", "()Ljava/lang/String;", "getDifficulty", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChallenge", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/disney/id/android/uxproxy/ProofOfWorkChallenge;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProofOfWorkChallenge {
    public static final int $stable = 0;

    @Nullable
    private final String algorithm;

    @Nullable
    private final String challenge;

    @Nullable
    private final Integer difficulty;

    public ProofOfWorkChallenge(@Nullable String str, @Nullable Integer num, @Nullable String str2) {
        this.algorithm = str;
        this.difficulty = num;
        this.challenge = str2;
    }

    public static /* synthetic */ ProofOfWorkChallenge copy$default(ProofOfWorkChallenge proofOfWorkChallenge, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = proofOfWorkChallenge.algorithm;
        }
        if ((i & 2) != 0) {
            num = proofOfWorkChallenge.difficulty;
        }
        if ((i & 4) != 0) {
            str2 = proofOfWorkChallenge.challenge;
        }
        return proofOfWorkChallenge.copy(str, num, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlgorithm() {
        return this.algorithm;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDifficulty() {
        return this.difficulty;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChallenge() {
        return this.challenge;
    }

    @NotNull
    public final ProofOfWorkChallenge copy(@Nullable String algorithm, @Nullable Integer difficulty, @Nullable String challenge) {
        return new ProofOfWorkChallenge(algorithm, difficulty, challenge);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProofOfWorkChallenge)) {
            return false;
        }
        ProofOfWorkChallenge proofOfWorkChallenge = (ProofOfWorkChallenge) other;
        return Intrinsics.areEqual(this.algorithm, proofOfWorkChallenge.algorithm) && Intrinsics.areEqual(this.difficulty, proofOfWorkChallenge.difficulty) && Intrinsics.areEqual(this.challenge, proofOfWorkChallenge.challenge);
    }

    @Nullable
    public final String getAlgorithm() {
        return this.algorithm;
    }

    @Nullable
    public final String getChallenge() {
        return this.challenge;
    }

    @Nullable
    public final Integer getDifficulty() {
        return this.difficulty;
    }

    public int hashCode() {
        String str = this.algorithm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.difficulty;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.challenge;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProofOfWorkChallenge(algorithm=" + this.algorithm + ", difficulty=" + this.difficulty + ", challenge=" + this.challenge + ")";
    }
}
