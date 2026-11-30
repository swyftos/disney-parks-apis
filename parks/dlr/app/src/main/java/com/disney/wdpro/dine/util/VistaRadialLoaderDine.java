package com.disney.wdpro.dine.util;

import com.disney.wdpro.analytics.t;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/util/VistaRadialLoaderDine;", "", "<init>", "()V", "configurePartialLoader", "", "vistaRadialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "title", "", "callerClassSimpleName", "configureFullScreenLoader", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VistaRadialLoaderDine {

    @NotNull
    public static final VistaRadialLoaderDine INSTANCE = new VistaRadialLoaderDine();

    private VistaRadialLoaderDine() {
    }

    public final void configureFullScreenLoader(@NotNull VistaRadialLoader vistaRadialLoader, @NotNull String title, @NotNull String callerClassSimpleName) {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "vistaRadialLoader");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(callerClassSimpleName, "callerClassSimpleName");
        vistaRadialLoader.i(new g("genie_loader.json", new i(title, "", (Integer) null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("LoadingView", callerClassSimpleName, t.c.COMMERCE, t.b.FULL, MapsKt.emptyMap()));
    }

    public final void configurePartialLoader(@NotNull VistaRadialLoader vistaRadialLoader, @Nullable String title, @NotNull String callerClassSimpleName) {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "vistaRadialLoader");
        Intrinsics.checkNotNullParameter(callerClassSimpleName, "callerClassSimpleName");
        if (title == null) {
            title = "";
        }
        vistaRadialLoader.i(new g("genie_loader.json", new i(title, (String) null, (Integer) null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("Loader", callerClassSimpleName, t.c.COMMERCE, t.b.PARTIAL, MapsKt.emptyMap()));
    }
}
