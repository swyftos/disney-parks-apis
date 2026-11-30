package com.disney.wdpro.ma.orion.compose.ui.common.banner;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.g3;
import kotlin.Metadata;
import n3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, d2 = {"Lj3/g3;", "getBannerTitleTextStyle", "()Lj3/g3;", "getBannerMessageTextStyle", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BannerStateKt {
    @NotNull
    public static final g3 getBannerMessageTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }

    @NotNull
    public static final g3 getBannerTitleTextStyle() {
        return MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, i0.b.k(), (m) null, 24, 8, (Object) null);
    }
}
