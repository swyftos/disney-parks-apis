package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.lifecycle.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/bottombar/e0;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "height", "", "s", "(I)V", "Landroidx/lifecycle/r0;", "_bottomInset", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "bottomInset", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 extends r1 {

    @NotNull
    private final r0<Integer> _bottomInset;

    @NotNull
    private final androidx.lifecycle.m0<Integer> bottomInset;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.e0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/bottombar/e0$a;", "", "<init>", "()V", "Landroidx/lifecycle/x1;", "owner", "Lcom/disney/wdpro/support/bottombar/e0;", "a", "(Landroidx/lifecycle/x1;)Lcom/disney/wdpro/support/bottombar/e0;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e0 a(@NotNull x1 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return (e0) new u1(owner).a(e0.class);
        }

        private Companion() {
        }
    }

    public e0() {
        r0<Integer> r0Var = new r0<>();
        this._bottomInset = r0Var;
        this.bottomInset = r0Var;
    }

    @NotNull
    public final androidx.lifecycle.m0<Integer> r() {
        return this.bottomInset;
    }

    public final void s(int height) {
        Integer num = (Integer) this._bottomInset.getValue();
        if (num != null && num.intValue() == height) {
            return;
        }
        this._bottomInset.setValue(Integer.valueOf(height));
    }
}
