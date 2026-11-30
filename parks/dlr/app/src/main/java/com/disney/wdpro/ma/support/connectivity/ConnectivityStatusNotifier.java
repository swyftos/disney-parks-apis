package com.disney.wdpro.ma.support.connectivity;

import android.net.Network;
import com.disney.wdpro.opp.dine.common.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;", OppStringUtils.EMPTY_STRING, "addConnectivityStatusObserver", OppStringUtils.EMPTY_STRING, "observer", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatusObserver;", "removeConnectivityStatusObserver", "getCurrentConnectivityStatus", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ConnectivityStatusObserver", "ConnectivityStatus", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ConnectivityStatusNotifier {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "NoInternetConnection", "InternetConnectionAvailable", "Undefined", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$InternetConnectionAvailable;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$NoInternetConnection;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$Undefined;", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ConnectivityStatus {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$InternetConnectionAvailable;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "network", "Landroid/net/Network;", "<init>", "(Landroid/net/Network;)V", "getNetwork", "()Landroid/net/Network;", "component1", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InternetConnectionAvailable extends ConnectivityStatus {

            @NotNull
            private final Network network;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InternetConnectionAvailable(@NotNull Network network) {
                super(null);
                Intrinsics.checkNotNullParameter(network, "network");
                this.network = network;
            }

            public static /* synthetic */ InternetConnectionAvailable copy$default(InternetConnectionAvailable internetConnectionAvailable, Network network, int i, Object obj) {
                if ((i & 1) != 0) {
                    network = internetConnectionAvailable.network;
                }
                return internetConnectionAvailable.copy(network);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Network getNetwork() {
                return this.network;
            }

            @NotNull
            public final InternetConnectionAvailable copy(@NotNull Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                return new InternetConnectionAvailable(network);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InternetConnectionAvailable) && Intrinsics.areEqual(this.network, ((InternetConnectionAvailable) other).network);
            }

            @NotNull
            public final Network getNetwork() {
                return this.network;
            }

            public int hashCode() {
                return this.network.hashCode();
            }

            @NotNull
            public String toString() {
                return "InternetConnectionAvailable(network=" + this.network + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$NoInternetConnection;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "<init>", "()V", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoInternetConnection extends ConnectivityStatus {

            @NotNull
            public static final NoInternetConnection INSTANCE = new NoInternetConnection();

            private NoInternetConnection() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus$Undefined;", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "<init>", "()V", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Undefined extends ConnectivityStatus {

            @NotNull
            public static final Undefined INSTANCE = new Undefined();

            private Undefined() {
                super(null);
            }
        }

        public /* synthetic */ ConnectivityStatus(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ConnectivityStatus() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatusObserver;", OppStringUtils.EMPTY_STRING, "onConnectivityStatusChanged", OppStringUtils.EMPTY_STRING, OppAnalyticsHelper.STATUS_KEY, "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier$ConnectivityStatus;", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ConnectivityStatusObserver {
        void onConnectivityStatusChanged(@NotNull ConnectivityStatus status);
    }

    void addConnectivityStatusObserver(@NotNull ConnectivityStatusObserver observer);

    @Nullable
    Object getCurrentConnectivityStatus(@NotNull Continuation<? super ConnectivityStatus> continuation);

    void removeConnectivityStatusObserver(@NotNull ConnectivityStatusObserver observer);
}
