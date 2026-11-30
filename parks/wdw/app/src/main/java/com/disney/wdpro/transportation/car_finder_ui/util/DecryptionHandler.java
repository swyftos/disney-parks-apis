package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "", "decryptAssetFile", "", "assetName", "decryptFile", "path", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface DecryptionHandler {

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String decryptFile(@NotNull DecryptionHandler decryptionHandler, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            return DecryptionHandler.super.decryptFile(str);
        }
    }

    @NotNull
    String decryptAssetFile(@NotNull String assetName);

    @NotNull
    default String decryptFile(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return "";
    }
}
