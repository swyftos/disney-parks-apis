package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.InvisibleChallenge.CHALLENGE_TOKEN_KEY, C4Constants.LogDomain.DEFAULT, UXProxyConstants.InvisibleChallenge.CHALLENGE_TYPE_KEY, UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY, "Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "additionalParams", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;Ljava/util/Map;)V", "getChallengeToken", "()Ljava/lang/String;", "getChallengeType", "getSiteKey", "getChallenge", "()Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "getAdditionalParams", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class InvisibleChallengePayload {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> additionalParams;

    @Nullable
    private final PowChallengeEnvelope challenge;

    @Nullable
    private final String challengeToken;

    @Nullable
    private final String challengeType;

    @Nullable
    private final String siteKey;

    public InvisibleChallengePayload(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable PowChallengeEnvelope powChallengeEnvelope, @Nullable Map<String, String> map) {
        this.challengeToken = str;
        this.challengeType = str2;
        this.siteKey = str3;
        this.challenge = powChallengeEnvelope;
        this.additionalParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvisibleChallengePayload copy$default(InvisibleChallengePayload invisibleChallengePayload, String str, String str2, String str3, PowChallengeEnvelope powChallengeEnvelope, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invisibleChallengePayload.challengeToken;
        }
        if ((i & 2) != 0) {
            str2 = invisibleChallengePayload.challengeType;
        }
        if ((i & 4) != 0) {
            str3 = invisibleChallengePayload.siteKey;
        }
        if ((i & 8) != 0) {
            powChallengeEnvelope = invisibleChallengePayload.challenge;
        }
        if ((i & 16) != 0) {
            map = invisibleChallengePayload.additionalParams;
        }
        Map map2 = map;
        String str4 = str3;
        return invisibleChallengePayload.copy(str, str2, str4, powChallengeEnvelope, map2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChallengeToken() {
        return this.challengeToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChallengeType() {
        return this.challengeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSiteKey() {
        return this.siteKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PowChallengeEnvelope getChallenge() {
        return this.challenge;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.additionalParams;
    }

    @NotNull
    public final InvisibleChallengePayload copy(@Nullable String challengeToken, @Nullable String challengeType, @Nullable String siteKey, @Nullable PowChallengeEnvelope challenge, @Nullable Map<String, String> additionalParams) {
        return new InvisibleChallengePayload(challengeToken, challengeType, siteKey, challenge, additionalParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvisibleChallengePayload)) {
            return false;
        }
        InvisibleChallengePayload invisibleChallengePayload = (InvisibleChallengePayload) other;
        return Intrinsics.areEqual(this.challengeToken, invisibleChallengePayload.challengeToken) && Intrinsics.areEqual(this.challengeType, invisibleChallengePayload.challengeType) && Intrinsics.areEqual(this.siteKey, invisibleChallengePayload.siteKey) && Intrinsics.areEqual(this.challenge, invisibleChallengePayload.challenge) && Intrinsics.areEqual(this.additionalParams, invisibleChallengePayload.additionalParams);
    }

    @Nullable
    public final Map<String, String> getAdditionalParams() {
        return this.additionalParams;
    }

    @Nullable
    public final PowChallengeEnvelope getChallenge() {
        return this.challenge;
    }

    @Nullable
    public final String getChallengeToken() {
        return this.challengeToken;
    }

    @Nullable
    public final String getChallengeType() {
        return this.challengeType;
    }

    @Nullable
    public final String getSiteKey() {
        return this.siteKey;
    }

    public int hashCode() {
        String str = this.challengeToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.challengeType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.siteKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PowChallengeEnvelope powChallengeEnvelope = this.challenge;
        int iHashCode4 = (iHashCode3 + (powChallengeEnvelope == null ? 0 : powChallengeEnvelope.hashCode())) * 31;
        Map<String, String> map = this.additionalParams;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InvisibleChallengePayload(challengeToken=" + this.challengeToken + ", challengeType=" + this.challengeType + ", siteKey=" + this.siteKey + ", challenge=" + this.challenge + ", additionalParams=" + this.additionalParams + ")";
    }
}
