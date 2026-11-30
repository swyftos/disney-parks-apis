package com.disney.wdpro.dinecheckin.checkin.interactor;

import android.location.Location;
import androidx.lifecycle.m0;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "getCheckInStateLiveData", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "", "getCheckInStatus", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "permissionGranted", "Landroid/location/Location;", "currentLocation", "processLocationPermission", "(ZLcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Landroid/location/Location;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineReservationCheckInInteractor {
    @NotNull
    m0<CheckInState> getCheckInStateLiveData();

    @Nullable
    Object getCheckInStatus(@Nullable DiningItem diningItem, @Nullable x xVar, @Nullable CheckInSession checkInSession, @NotNull Continuation<? super Unit> continuation);

    void processLocationPermission(boolean permissionGranted, @Nullable DiningItem diningItem, @NotNull x finderItem, @Nullable Location currentLocation);
}
