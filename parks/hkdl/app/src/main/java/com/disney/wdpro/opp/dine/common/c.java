package com.disney.wdpro.opp.dine.common;

import android.os.Bundle;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.activities.t;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ux.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0007R\"\u0010\u001a\u001a\u00020\b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/c;", "Lcom/disney/wdpro/support/activities/a;", "Lcom/disney/wdpro/opp/dine/common/a$a;", "Lcom/disney/wdpro/opp/dine/common/b$a;", "Lcom/disney/wdpro/opp/dine/common/b$c;", "Lcom/disney/wdpro/opp/dine/common/b$b;", "<init>", "()V", "Lux/f;", "F0", "()Lux/f;", "Lcom/disney/wdpro/opp/dine/common/b$f;", "z2", "()Lcom/disney/wdpro/opp/dine/common/b$f;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "y2", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "w", "()Ljava/lang/String;", "m", "oppActions", "Lux/f;", "x2", "A2", "(Lux/f;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class c extends com.disney.wdpro.support.activities.a implements a.InterfaceC0011a, b.a, b.c, b.InterfaceC0012b {
    protected f oppActions;

    protected final void A2(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.oppActions = fVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.a.InterfaceC0011a
    public f F0() {
        return x2();
    }

    public void m() {
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        A2(new b(y2(), this, this, this, null, this, null, null, z2(), 208, null));
        qu.a.c(y2());
    }

    public String w() {
        return "";
    }

    protected final f x2() {
        f fVar = this.oppActions;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oppActions");
        return null;
    }

    protected final SnowballHeader y2() {
        return ((t) this).snowballHeader;
    }

    protected b.f z2() {
        return null;
    }
}
