package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.o;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.park.model.PersonalizationsRequest;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0017B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/dashboard/manager/f;", "Lcom/disney/wdpro/park/dashboard/manager/e;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/park/dashboard/manager/h;", "oppOrderUtilsWrapper", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/park/dashboard/manager/h;Lcom/disney/wdpro/park/util/o;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;)V", "", "oppState", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "arrivalWindowModel", "", "b", "(ILcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;)Z", "", "Lcom/disney/wdpro/park/model/PersonalizationsRequest$MobileOrderStatus;", "a", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/park/dashboard/manager/h;", "Lcom/disney/wdpro/park/util/o;", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderManagerImpl.kt\ncom/disney/wdpro/park/dashboard/manager/MobileOrderManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
public final class f implements e {

    @NotNull
    private static final String ACTION_MY_ORDERS = "MyOrders";

    @NotNull
    public static final String ACTION_PREPARE_ORDER = "PrepareMobileOrder";

    @NotNull
    private static final String ACTION_SHOW_STATUS = "CheckOrderStatus";

    @NotNull
    private static final String ACTIVE = "A";

    @NotNull
    private static final String CANCELLED = "C";

    @NotNull
    private static final String EXPIRED = "E";

    @NotNull
    private static final String MY_ORDERS_DEEP_LINK = "dining/mobileorders";

    @NotNull
    private static final String ORDER_DETAIL_LINK = "OPP/Order_Detail_Page?orderUUID=%s&willAnimate=true&imHereTap=%s";

    @NotNull
    private static final String PICKED_UP = "P";

    @NotNull
    private final Context context;

    @NotNull
    private final OppDataStorageManager oppDataStorageManager;

    @NotNull
    private final h oppOrderUtilsWrapper;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final o parkLibLocalizationUtils;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull Context context, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull h hVar, @NotNull o oVar, @NotNull OppDataStorageManager oppDataStorageManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(hVar, "oppOrderUtilsWrapper");
        Intrinsics.checkNotNullParameter(oVar, "parkLibLocalizationUtils");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        this.context = context;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppOrderUtilsWrapper = hVar;
        this.parkLibLocalizationUtils = oVar;
        this.oppDataStorageManager = oppDataStorageManager;
    }

    private final boolean b(int oppState, OrderArrivalWindowModel arrivalWindowModel) {
        return ((arrivalWindowModel == null || !(arrivalWindowModel.isExpired() || arrivalWindowModel.isInactive())) && oppState == 1) || CollectionsKt.listOf(new Integer[]{2, 3}).contains(Integer.valueOf(oppState));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    @Override // com.disney.wdpro.park.dashboard.manager.e
    @Nullable
    public List<PersonalizationsRequest.MobileOrderStatus> a() {
        String str;
        String str2;
        OppOrderWrapper latestOrderSynchronously = this.oppDataStorageManager.readLatestOrderSynchronously();
        if (latestOrderSynchronously != null && latestOrderSynchronously.isDataValid()) {
            OppOrderArrivalWindow arrivalWindow = latestOrderSynchronously.getArrivalWindow();
            OrderArrivalWindowModel orderArrivalWindowModelA = arrivalWindow != null ? this.oppOrderUtilsWrapper.a(arrivalWindow, this.oppTimeFormatter) : null;
            if (orderArrivalWindowModelA != null && orderArrivalWindowModelA.isExpired()) {
                str2 = EXPIRED;
            } else if (b(latestOrderSynchronously.getOrderState(), orderArrivalWindowModelA)) {
                str2 = ACTIVE;
            } else if (latestOrderSynchronously.getOrderState() == 6) {
                str2 = CANCELLED;
            } else {
                if (latestOrderSynchronously.getOrderState() == 4) {
                    str2 = PICKED_UP;
                } else {
                    str = null;
                }
                if (str != null) {
                    return CollectionsKt.listOf(new PersonalizationsRequest.MobileOrderStatus(null, latestOrderSynchronously.getId(), str, 1, null));
                }
            }
            str = str2;
            if (str != null) {
                return CollectionsKt.listOf(new PersonalizationsRequest.MobileOrderStatus(null, latestOrderSynchronously.getId(), str, 1, null));
            }
        }
        return null;
    }
}
