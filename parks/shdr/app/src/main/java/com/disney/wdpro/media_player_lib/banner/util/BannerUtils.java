package com.disney.wdpro.media_player_lib.banner.util;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerUtils {
    public static final BannerUtils INSTANCE = new BannerUtils();
    private static final CoroutineExceptionHandler exceptionHandler = new BannerUtils$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);

    public enum BannerViewType {
        HOME_PAGE(1),
        FINDER_DETAIL(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int code;

        BannerViewType(int i) {
            this.code = i;
        }
    }

    private BannerUtils() {
    }

    public static final int getRealPosition(boolean z, int i, int i2) {
        if (!z) {
            return i;
        }
        if (i == 0) {
            return i2 - 1;
        }
        if (i == i2 + 1) {
            return 0;
        }
        return i - 1;
    }

    public static final View getView(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i, parent, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        viewInflate.setLayoutParams(layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final CoroutineExceptionHandler getExceptionHandler() {
        return exceptionHandler;
    }
}
