package com.disney.wdpro.opp.dine.data.db;

import androidx.room.f0;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/db/MobileOrderDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "getHomeScreenDao", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "homeScreenDao", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderDatabase extends f0 {

    @NotNull
    public static final String MOBILE_ORDER_DATABASE = "mobile_order_database";
    public static final int $stable = 8;

    @NotNull
    public abstract HomeScreenDao getHomeScreenDao();
}
