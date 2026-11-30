package com.disney.id.android.core.biometrics;

import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.network.OrchestrationResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "", "<init>", "()V", "Authenticated", "PromptStandardUI", "PromptPpu", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult$Authenticated;", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult$PromptPpu;", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult$PromptStandardUI;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BiometricBypassResult {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricBypassResult$Authenticated;", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Authenticated extends BiometricBypassResult {
        public static final int $stable = 0;
        public static final Authenticated INSTANCE = new Authenticated();

        private Authenticated() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Authenticated);
        }

        public int hashCode() {
            return -1638284267;
        }

        public String toString() {
            return "Authenticated";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricBypassResult$PromptPpu;", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "ppuResponseData", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "<init>", "(Lcom/disney/id/android/network/OrchestrationResponse;)V", "getPpuResponseData", "()Lcom/disney/id/android/network/OrchestrationResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PromptPpu extends BiometricBypassResult {
        public static final int $stable = 8;
        private final OrchestrationResponse<CheckAuthorizationResponse> ppuResponseData;

        public PromptPpu(OrchestrationResponse<CheckAuthorizationResponse> orchestrationResponse) {
            super(null);
            this.ppuResponseData = orchestrationResponse;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PromptPpu copy$default(PromptPpu promptPpu, OrchestrationResponse orchestrationResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                orchestrationResponse = promptPpu.ppuResponseData;
            }
            return promptPpu.copy(orchestrationResponse);
        }

        public final OrchestrationResponse<CheckAuthorizationResponse> component1() {
            return this.ppuResponseData;
        }

        public final PromptPpu copy(OrchestrationResponse<CheckAuthorizationResponse> ppuResponseData) {
            return new PromptPpu(ppuResponseData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PromptPpu) && Intrinsics.areEqual(this.ppuResponseData, ((PromptPpu) other).ppuResponseData);
        }

        public final OrchestrationResponse<CheckAuthorizationResponse> getPpuResponseData() {
            return this.ppuResponseData;
        }

        public int hashCode() {
            OrchestrationResponse<CheckAuthorizationResponse> orchestrationResponse = this.ppuResponseData;
            if (orchestrationResponse == null) {
                return 0;
            }
            return orchestrationResponse.hashCode();
        }

        public String toString() {
            return "PromptPpu(ppuResponseData=" + this.ppuResponseData + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricBypassResult$PromptStandardUI;", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PromptStandardUI extends BiometricBypassResult {
        public static final int $stable = 0;
        public static final PromptStandardUI INSTANCE = new PromptStandardUI();

        private PromptStandardUI() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PromptStandardUI);
        }

        public int hashCode() {
            return 1363498223;
        }

        public String toString() {
            return "PromptStandardUI";
        }
    }

    public /* synthetic */ BiometricBypassResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BiometricBypassResult() {
    }
}
