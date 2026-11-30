package com.disney.wdpro.recommender.core.manager.dashboard.usecase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/NotMOItineraryItemException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotMOItineraryItemException extends Exception {

    @NotNull
    public static final NotMOItineraryItemException INSTANCE = new NotMOItineraryItemException();
    public static final int $stable = 8;

    private NotMOItineraryItemException() {
        super("Not a MO itinerary item");
    }
}
