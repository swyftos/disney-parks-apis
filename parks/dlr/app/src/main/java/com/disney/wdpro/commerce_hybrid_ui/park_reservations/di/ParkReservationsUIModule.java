package com.disney.wdpro.commerce_hybrid_ui.park_reservations.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.config.ParkReservationsConstants;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManager;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManagerImpl;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.utils.HybridUtilities;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.b;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/di/ParkReservationsUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManagerImpl;", "parkReservationsDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "provideParkReservationsDataManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManagerImpl;)Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/deeplink/a0;", "provideParkReservationsDeepLink", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/a0;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkReservationsUIModule {
    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideParkReservationsDeepLink$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new IntentNavigationEntry.b(ParkReservationsActivity.INSTANCE.createIntent(context, HybridUtilities.ENTRY_POINT_PARK_RESERVATIONS, uri.getQueryParameter("id"))).w(d.STACK).m();
    }

    @Singleton
    @NotNull
    public final ParkReservationsDataManager provideParkReservationsDataManager(@NotNull ProxyFactory proxyFactory, @NotNull ParkReservationsDataManagerImpl parkReservationsDataManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(parkReservationsDataManager, "parkReservationsDataManager");
        Object objCreateProxy = proxyFactory.createProxy(parkReservationsDataManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ParkReservationsDataManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final a0 provideParkReservationsDeepLink(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b();
        bVar.register(ParkReservationsConstants.PARK_RESERVATION_DEEP_LINK, new Function1() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.di.a
            public final Object invoke(Object obj) {
                return ParkReservationsUIModule.provideParkReservationsDeepLink$lambda$0(context, (Uri) obj);
            }
        });
        return bVar;
    }
}
