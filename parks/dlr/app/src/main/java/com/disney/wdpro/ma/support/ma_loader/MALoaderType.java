package com.disney.wdpro.ma.support.ma_loader;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderAnimationType instead (EXOPT-1188).", replaceWith = @ReplaceWith(expression = "VistaRadialLoaderAnimationType", imports = {"com.disney.wdpro.support.radial_spinner.VistaRadialLoaderAnimationType"}))
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "", "<init>", "(Ljava/lang/String;I)V", "CLASSIC", "LOTTIE", "MA_ASSET", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MALoaderType {
    CLASSIC,
    LOTTIE,
    MA_ASSET;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<MALoaderType> getEntries() {
        return $ENTRIES;
    }
}
