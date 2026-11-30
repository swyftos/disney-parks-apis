package com.disney.wdpro.opp.dine.mvvm.wasabi.domain;

import android.graphics.Bitmap;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.util.WasabiQrCodeBitmapEncoder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/WasabiPickupQrEncoder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "encode", "Landroid/graphics/Bitmap;", "payload", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sizePx", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiPickupQrEncoder {
    public static final int $stable = 0;

    @Inject
    public WasabiPickupQrEncoder() {
    }

    @Nullable
    public final Bitmap encode(@NotNull String payload, int sizePx) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return WasabiQrCodeBitmapEncoder.INSTANCE.encodeOrNull(payload, sizePx);
    }
}
