package com.disney.wdpro.ma.support.connectivity.di;

import com.disney.wdpro.ma.support.connectivity.ConnectivityServiceStatusNotifier;
import com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/di/MagicAccessConnectivityStatusModule;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "provideNetworkConnectivityStatusNotifier", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;", "connectivityServiceStatusNotifier", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityServiceStatusNotifier;", "provideNetworkConnectivityStatusNotifier$ma_connectivity_release", "ma-connectivity_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MagicAccessConnectivityStatusModule {
    @NotNull
    public abstract ConnectivityStatusNotifier provideNetworkConnectivityStatusNotifier$ma_connectivity_release(@NotNull ConnectivityServiceStatusNotifier connectivityServiceStatusNotifier);
}
