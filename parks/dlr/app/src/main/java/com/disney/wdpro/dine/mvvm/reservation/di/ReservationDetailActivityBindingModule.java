package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/di/ReservationDetailActivityBindingModule;", "", "<init>", "()V", "contributeReservationDetailFoundationActivity", "Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailFoundationActivity;", "contributeReservationDetailStackActivity", "Lcom/disney/wdpro/dine/mvvm/reservation/ReservationDetailStackActivity;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ReservationDetailActivityBindingModule {
    @NotNull
    public abstract ReservationDetailFoundationActivity contributeReservationDetailFoundationActivity();

    @NotNull
    public abstract ReservationDetailStackActivity contributeReservationDetailStackActivity();
}
