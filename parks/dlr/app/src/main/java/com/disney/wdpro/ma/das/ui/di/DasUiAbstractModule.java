package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;
import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/di/DasUiAbstractModule;", "", "<init>", "()V", "contributeDasBookingFlowActivity", "Lcom/disney/wdpro/ma/das/ui/booking/DasBookingFlowActivity;", "contributeDasCancelActivity", "Lcom/disney/wdpro/ma/das/ui/cancel/DasCancelActivity;", "contributeDasDetailActivity", "Lcom/disney/wdpro/ma/das/ui/detail/DasDetailActivity;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasUiAbstractModule {
    public static final int $stable = 0;

    @NotNull
    public abstract DasBookingFlowActivity contributeDasBookingFlowActivity();

    @NotNull
    public abstract DasCancelActivity contributeDasCancelActivity();

    @NotNull
    public abstract DasDetailActivity contributeDasDetailActivity();
}
