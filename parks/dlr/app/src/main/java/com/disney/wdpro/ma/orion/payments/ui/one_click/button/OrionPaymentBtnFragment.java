package com.disney.wdpro.ma.orion.payments.ui.one_click.button;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.payments.models.FraudParameter;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH&J!\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016H&¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0005H&J\u0017\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "initialize", MAAnalyticsSList.EMPTY, "config", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment$SessionConfig;", "updatePrice", "price", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "updateAuthz", "token", MAAnalyticsSList.EMPTY, "reloadSession", "paymentClient", "authToken", "hmac", "processCard", "additionalParameters", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/payments/models/FraudParameter;", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "onBackPressed", MAAnalyticsSList.EMPTY, "isReadyToPay", "extendSessionTTL", "minutes", "(Ljava/lang/Integer;)V", "SessionConfig", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class OrionPaymentBtnFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment$SessionConfig;", "Landroid/os/Parcelable;", "authToken", MAAnalyticsSList.EMPTY, "hmac", "hmacVersion", "clientId", "paymentToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthToken", "()Ljava/lang/String;", "getHmac", "getHmacVersion", "getClientId", "getPaymentToken", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionConfig implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<SessionConfig> CREATOR = new Creator();

        @NotNull
        private final String authToken;

        @NotNull
        private final String clientId;

        @NotNull
        private final String hmac;

        @NotNull
        private final String hmacVersion;

        @NotNull
        private final String paymentToken;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SessionConfig> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SessionConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SessionConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SessionConfig[] newArray(int i) {
                return new SessionConfig[i];
            }
        }

        public SessionConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "authToken");
            Intrinsics.checkNotNullParameter(str2, "hmac");
            Intrinsics.checkNotNullParameter(str3, "hmacVersion");
            Intrinsics.checkNotNullParameter(str4, "clientId");
            Intrinsics.checkNotNullParameter(str5, "paymentToken");
            this.authToken = str;
            this.hmac = str2;
            this.hmacVersion = str3;
            this.clientId = str4;
            this.paymentToken = str5;
        }

        public static /* synthetic */ SessionConfig copy$default(SessionConfig sessionConfig, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sessionConfig.authToken;
            }
            if ((i & 2) != 0) {
                str2 = sessionConfig.hmac;
            }
            if ((i & 4) != 0) {
                str3 = sessionConfig.hmacVersion;
            }
            if ((i & 8) != 0) {
                str4 = sessionConfig.clientId;
            }
            if ((i & 16) != 0) {
                str5 = sessionConfig.paymentToken;
            }
            String str6 = str5;
            String str7 = str3;
            return sessionConfig.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAuthToken() {
            return this.authToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHmac() {
            return this.hmac;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHmacVersion() {
            return this.hmacVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getClientId() {
            return this.clientId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPaymentToken() {
            return this.paymentToken;
        }

        @NotNull
        public final SessionConfig copy(@NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion, @NotNull String clientId, @NotNull String paymentToken) {
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(paymentToken, "paymentToken");
            return new SessionConfig(authToken, hmac, hmacVersion, clientId, paymentToken);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionConfig)) {
                return false;
            }
            SessionConfig sessionConfig = (SessionConfig) other;
            return Intrinsics.areEqual(this.authToken, sessionConfig.authToken) && Intrinsics.areEqual(this.hmac, sessionConfig.hmac) && Intrinsics.areEqual(this.hmacVersion, sessionConfig.hmacVersion) && Intrinsics.areEqual(this.clientId, sessionConfig.clientId) && Intrinsics.areEqual(this.paymentToken, sessionConfig.paymentToken);
        }

        @NotNull
        public final String getAuthToken() {
            return this.authToken;
        }

        @NotNull
        public final String getClientId() {
            return this.clientId;
        }

        @NotNull
        public final String getHmac() {
            return this.hmac;
        }

        @NotNull
        public final String getHmacVersion() {
            return this.hmacVersion;
        }

        @NotNull
        public final String getPaymentToken() {
            return this.paymentToken;
        }

        public int hashCode() {
            return (((((((this.authToken.hashCode() * 31) + this.hmac.hashCode()) * 31) + this.hmacVersion.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.paymentToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionConfig(authToken=" + this.authToken + ", hmac=" + this.hmac + ", hmacVersion=" + this.hmacVersion + ", clientId=" + this.clientId + ", paymentToken=" + this.paymentToken + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.authToken);
            dest.writeString(this.hmac);
            dest.writeString(this.hmacVersion);
            dest.writeString(this.clientId);
            dest.writeString(this.paymentToken);
        }
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public abstract void extendSessionTTL(@Nullable Integer minutes);

    public abstract void initialize(@NotNull SessionConfig config);

    public abstract void isReadyToPay();

    public abstract boolean onBackPressed();

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public abstract void processCard(@NotNull FraudParameter... additionalParameters);

    public abstract void reloadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac);

    public abstract void updateAuthz(@NotNull String token);

    public abstract void updatePrice(double price);

    public abstract void updatePrice(int price);
}
