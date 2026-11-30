package com.disney.wdpro.support.ftue.step_by_step;

import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.v;
import com.disney.wdpro.support.ftue.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/b;", "Lcom/disney/wdpro/support/ftue/y;", "T", "Lcom/disney/wdpro/support/ftue/v;", "<init>", "()V", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "isDeniedPermanently", "", "h0", "(Lcom/disney/wdpro/support/dashboard/CTA;Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b<T extends y> extends v<T> {
    public static final int $stable = 8;

    @Override // com.disney.wdpro.support.ftue.v
    public void h0(@NotNull CTA cta, boolean isDeniedPermanently) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        super.h0(cta, isDeniedPermanently);
        requireActivity().finish();
    }
}
