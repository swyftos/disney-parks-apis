package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/ReservationCancelledException;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInException;", CallDialogFragment.MESSAGE_ARGS, "", "<init>", "(Ljava/lang/String;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationCancelledException extends CheckInException {
    public static final int $stable = 8;

    public ReservationCancelledException(@Nullable String str) {
        super(str);
    }
}
