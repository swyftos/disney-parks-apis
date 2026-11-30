package com.disney.wdpro.ma.das.ui.navigation.di;

import javax.inject.Singleton;
import kotlin.Metadata;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationModule;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "provideDasNavigationMachineProvider", "Lcom/disney/wdpro/ma/das/ui/navigation/di/DasNavigationMachineProvider;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasNavigationModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final DasNavigationMachineProvider provideDasNavigationMachineProvider() {
        return new DasNavigationMachineProvider();
    }
}
