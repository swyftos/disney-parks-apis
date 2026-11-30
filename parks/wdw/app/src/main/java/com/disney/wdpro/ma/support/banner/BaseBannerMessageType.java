package com.disney.wdpro.ma.support.banner;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes15.dex */
@Deprecated(message = "This class is not needed anymore for the factory. Now each repository will need to implement their own message type logic.")
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getWithRetry", "()Z", "ma-banner_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BaseBannerMessageType {
    private final boolean withRetry;

    public BaseBannerMessageType(boolean z) {
        this.withRetry = z;
    }

    public final boolean getWithRetry() {
        return this.withRetry;
    }
}
