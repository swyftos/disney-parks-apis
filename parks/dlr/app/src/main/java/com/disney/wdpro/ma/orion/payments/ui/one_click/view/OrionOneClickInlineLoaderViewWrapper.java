package com.disney.wdpro.ma.orion.payments.ui.one_click.view;

import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;", MAAnalyticsSList.EMPTY, "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "tag", MAAnalyticsSList.EMPTY, "className", "<init>", "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;Ljava/lang/String;Ljava/lang/String;)V", "configure", MAAnalyticsSList.EMPTY, "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickInlineLoaderViewWrapper {

    @Nullable
    private final String className;

    @NotNull
    private final VistaRadialLoader loader;

    @NotNull
    private final String tag;

    public OrionOneClickInlineLoaderViewWrapper(@NotNull VistaRadialLoader vistaRadialLoader, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "loader");
        Intrinsics.checkNotNullParameter(str, "tag");
        this.loader = vistaRadialLoader;
        this.tag = str;
        this.className = str2;
    }

    public final void configure(@NotNull TextWithAccessibility text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.loader.stop();
        this.loader.i(new g((String) null, new i(text.getText(), text.getAccessibilityText(), (Integer) null, 4, (DefaultConstructorMarker) null), h.SMALL, f.INLINE, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(this.tag, this.className, t.c.MA, t.b.PARTIAL, (Map) null, 16, (DefaultConstructorMarker) null));
        this.loader.u();
    }
}
