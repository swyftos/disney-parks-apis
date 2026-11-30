package com.disney.wdpro.sag.data.repository.facilities;

import android.location.Location;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u0017\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "", "Lkotlin/Function1;", "", "Lro/x;", "", "callback", "getStoreList", "(Lkotlin/jvm/functions/Function1;)V", "", "storeId", "", "isStoreOpen", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "distanceInMeters", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "listOfCoordinates", "Landroid/location/Location;", "currentUserLocation", "isStoreInAllowedDistance", "(ILjava/util/List;Landroid/location/Location;)Z", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "getStoreSettings", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface ScanAndGoStoresRepository {
    void getStoreList(@NotNull Function1<? super List<? extends x>, Unit> callback);

    @Nullable
    Object getStoreSettings(@NotNull String str, @NotNull Continuation<? super StoreSettings> continuation);

    boolean isStoreInAllowedDistance(int distanceInMeters, @NotNull List<Coordinates> listOfCoordinates, @Nullable Location currentUserLocation);

    @Nullable
    Object isStoreOpen(@NotNull String str, @NotNull Continuation<? super Boolean> continuation);
}
