package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OrionOneClickPaymentServicesModule;", MAAnalyticsSList.EMPTY, "<init>", "()V", "provideGenieResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "vasEaApiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "provideGenieResource$orion_payments_release", "provideIndividualResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "provideIndividualResource$orion_payments_release", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickPaymentServicesModule {
    @NotNull
    public final GenieResource provideGenieResource$orion_payments_release(@NotNull OrionVASEaApiClient vasEaApiClient) {
        Intrinsics.checkNotNullParameter(vasEaApiClient, "vasEaApiClient");
        return vasEaApiClient.genieResource();
    }

    @NotNull
    public final IndividualsResource provideIndividualResource$orion_payments_release(@NotNull OrionVASEaApiClient vasEaApiClient) {
        Intrinsics.checkNotNullParameter(vasEaApiClient, "vasEaApiClient");
        return vasEaApiClient.individualsResource();
    }
}
