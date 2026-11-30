package com.disney.wdpro.opp.dine.common;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mv.j;
import ux.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b'\u0018\u0000 .2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0001/B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u000bJ\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000bR\u0016\u0010'\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u000e8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/d;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/opp/dine/common/a$a;", "Lcom/disney/wdpro/opp/dine/common/b$a;", "Lcom/disney/wdpro/opp/dine/common/b$c;", "Lcom/disney/wdpro/opp/dine/common/b$e;", "Lcom/disney/wdpro/opp/dine/common/b$b;", "Lcom/disney/wdpro/opp/dine/common/b$h;", "Lcom/disney/wdpro/opp/dine/common/b$g;", "Lcom/disney/wdpro/opp/dine/common/b$f;", "<init>", "()V", "", "W1", "Lux/f;", "F0", "()Lux/f;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "outState", "onSaveInstanceState", "enableConfirmPanel", "disableConfirmPanel", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Z1", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "currentState", "x", "(Z)Z", "", "w", "()Ljava/lang/String;", "m", "s", "onBackPressed", "isConfirmPanelEnabled", "Z", "oppActions", "Lux/f;", "Y1", "f2", "(Lux/f;)V", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class d extends k implements a.InterfaceC0011a, b.a, b.c, b.e, b.InterfaceC0012b, b.h, b.g, b.f {
    private boolean isConfirmPanelEnabled;
    protected f oppActions;
    public static final int $stable = 8;

    private final void W1() {
        if (getSupportFragmentManager().x0() > 0 || !this.isConfirmPanelEnabled) {
            super.disableConfirmPanel();
        } else {
            super.enableConfirmPanel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(d dVar) {
        dVar.W1();
    }

    @Override // com.disney.wdpro.opp.dine.common.a.InterfaceC0011a
    public f F0() {
        return Y1();
    }

    protected final f Y1() {
        f fVar = this.oppActions;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oppActions");
        return null;
    }

    protected final SnowballHeader Z1() {
        return getSnowballHeader();
    }

    public void disableConfirmPanel() {
        this.isConfirmPanelEnabled = false;
        W1();
    }

    public void enableConfirmPanel() {
        this.isConfirmPanelEnabled = true;
        W1();
    }

    protected final void f2(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.oppActions = fVar;
    }

    public void m() {
    }

    public void onBackPressed() {
        ux.b bVarA = j.a(getSupportFragmentManager());
        ux.b bVar = bVarA instanceof ux.b ? bVarA : null;
        if (bVar == null) {
            super.onBackPressed();
        } else if (bVar.f2()) {
            bVar.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        f2(new b(Z1(), this, this, this, this, this, this, this, this));
        qu.a.c(getSnowballHeader());
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: ux.k
            public final void onBackStackChanged() {
                com.disney.wdpro.opp.dine.common.d.c2(this.a);
            }
        });
        if (savedInstanceState != null) {
            this.isConfirmPanelEnabled = savedInstanceState.getBoolean("KEY_IS_CONFIRM_PANEL_ENABLED", false);
        }
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || !extras.getBoolean("EXTRA_HIDE_DISMISS_ICON", false)) {
            return;
        }
        hideDismissNavigation();
        disableAutoDismissNavigation();
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        getSupportFragmentManager().v1(this);
    }

    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("KEY_IS_CONFIRM_PANEL_ENABLED", this.isConfirmPanelEnabled);
    }

    public void s() {
    }

    public String w() {
        return "";
    }

    public boolean x(boolean currentState) {
        return currentState;
    }
}
