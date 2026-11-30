package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/entity/VnSDKNotInitializedError;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "description", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VnSDKNotInitializedError extends Throwable {
    public static final int $stable = 8;

    @NotNull
    private final String description;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VnSDKNotInitializedError(@NotNull String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "description");
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }
}
