package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.NetworkTriggerHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningTrigger;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class r {
    static {
        new r();
    }

    private r() {
    }

    @JvmStatic
    public static final boolean a(@Nullable Context context, @NotNull OpeningTrigger openingTrigger, @NotNull OpeningType openingType, @NotNull Reader reader, @NotNull j jVar, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(openingTrigger, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(jVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.BLE_ONLY) {
            return true;
        }
        boolean zIsNetworkAvailable = context != null ? NetworkTriggerHelper.isNetworkAvailable(context) : true;
        if (reader.isNetworkSupported() && zIsNetworkAvailable) {
            if (openingTrigger.getNetworkCondition() == null || openingTrigger.getNetworkCondition().shoudlUseNetwork(reader)) {
                jVar.run(reader, openingType, openingTrigger.failedNetworkShouldFallbackToBle() && openingTrigger.getConnectionMode() != OpeningTrigger.ConnectionMode.NETWORK_ONLY);
                return false;
            }
            if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.NETWORK_ONLY) {
                if (fVar != null) {
                    fVar.run();
                }
                return false;
            }
        } else if (openingTrigger.getConnectionMode() == OpeningTrigger.ConnectionMode.NETWORK_ONLY) {
            if (fVar != null) {
                fVar.run();
            }
            return false;
        }
        return true;
    }
}
