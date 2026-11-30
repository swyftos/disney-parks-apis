package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0007\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "validateResidency", "Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient$LambdaResponse;", "zipCode", "", "sessionId", "Companion", "LambdaResponse", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LambdaApiClient extends CacheContextModifier<LambdaApiClient> {

    @NotNull
    public static final String BAJA_CALIFORNIA = "Baja California";

    @NotNull
    public static final String CALIFORNIA = "California";

    @NotNull
    public static final String CANADA = "Canada";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String FLORIDA = "Florida";

    @NotNull
    public static final String SOUTHERN_CALIFORNIA = "Southern California";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient$Companion;", "", "<init>", "()V", "FLORIDA", "", "SOUTHERN_CALIFORNIA", "BAJA_CALIFORNIA", "CALIFORNIA", "CANADA", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String BAJA_CALIFORNIA = "Baja California";

        @NotNull
        public static final String CALIFORNIA = "California";

        @NotNull
        public static final String CANADA = "Canada";

        @NotNull
        public static final String FLORIDA = "Florida";

        @NotNull
        public static final String SOUTHERN_CALIFORNIA = "Southern California";

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/LambdaApiClient$LambdaResponse;", "Ljava/io/Serializable;", "residence", "", "<init>", "(Ljava/lang/String;)V", "getResidence", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LambdaResponse implements Serializable {

        @Nullable
        private final String residence;

        /* JADX WARN: Illegal instructions before constructor call */
        public LambdaResponse() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ LambdaResponse copy$default(LambdaResponse lambdaResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lambdaResponse.residence;
            }
            return lambdaResponse.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResidence() {
            return this.residence;
        }

        @NotNull
        public final LambdaResponse copy(@Nullable String residence) {
            return new LambdaResponse(residence);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LambdaResponse) && Intrinsics.areEqual(this.residence, ((LambdaResponse) other).residence);
        }

        @Nullable
        public final String getResidence() {
            return this.residence;
        }

        public int hashCode() {
            String str = this.residence;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "LambdaResponse(residence=" + this.residence + ")";
        }

        public LambdaResponse(@Nullable String str) {
            this.residence = str;
        }

        public /* synthetic */ LambdaResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @NotNull
    LambdaResponse validateResidency(@NotNull String zipCode, @NotNull String sessionId) throws IOException;
}
