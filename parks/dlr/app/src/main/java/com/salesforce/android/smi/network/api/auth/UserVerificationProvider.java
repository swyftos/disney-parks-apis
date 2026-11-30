package com.salesforce.android.smi.network.api.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0007J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "", "userVerificationChallenge", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken;", "reason", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ChallengeReason", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UserVerificationProvider {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider$ChallengeReason;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "INITIAL", "RENEW", "EXPIRED", "MALFORMED", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ChallengeReason {
        INITIAL(0),
        RENEW(1),
        EXPIRED(2),
        MALFORMED(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        ChallengeReason(int i) {
            this.value = i;
        }

        @NotNull
        public static EnumEntries<ChallengeReason> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Nullable
    Object userVerificationChallenge(@NotNull ChallengeReason challengeReason, @NotNull Continuation<? super UserVerificationToken> continuation);
}
