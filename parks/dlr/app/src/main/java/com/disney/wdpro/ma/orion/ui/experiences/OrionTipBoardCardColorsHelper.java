package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorsHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "determineCardColorState", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardCardColorState;", "isAvailable", "", "isPreExisting", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardCardColorsHelper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public OrionTipBoardCardColorsHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final OrionTipBoardCardColorState determineCardColorState(boolean isAvailable, boolean isPreExisting) {
        if (isAvailable && isPreExisting) {
            return new BookedAvailable(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, null);
        }
        if (isAvailable && !isPreExisting) {
            return new Available(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, null);
        }
        if (isAvailable || !isPreExisting) {
            return (isAvailable || isPreExisting) ? new Unavailable(0, 0, 0, 0, 0, 0, 0, 0, 255, null) : new Unavailable(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
        }
        return new BookedNotAvailable(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, null);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }
}
