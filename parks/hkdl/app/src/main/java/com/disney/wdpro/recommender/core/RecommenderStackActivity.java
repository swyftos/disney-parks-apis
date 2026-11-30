package com.disney.wdpro.recommender.core;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import m40.b;
import p40.u1;
import r40.a;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderStackActivity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "Lr40/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onPostCreate", "onBackPressed", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "finish", "Lp40/u1;", "prePlanningFragment", "Lp40/u1;", "Lcom/disney/wdpro/aligator/c;", "_", "e0", "()Lcom/disney/wdpro/aligator/c;", "setBaseNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "baseNavigator", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderStackActivity extends DaggerOptionalFoundationStackActivity implements a {
    private u1 prePlanningFragment;
    public static final int $stable = 8;

    @Override // r40.a
    public c e0() {
        c cVar = ((d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.f*/.finish();
        overridePendingTransition(b40.a.do_nothing, b40.a.pull_down_to_bottom);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() throws NoWhenBranchMatchedException {
        List<vo.a> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (vo.a aVar : listE0) {
            if ((aVar instanceof vo.a) && aVar.onBackPressed()) {
                return;
            }
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((b) application).a();
        throw null;
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        u1 u1Var = this.prePlanningFragment;
        if (u1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prePlanningFragment");
            u1Var = null;
        }
        u1Var.q3(intent.getExtras());
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
    }

    protected void onPostCreate(Bundle savedInstanceState) {
        super/*androidx.appcompat.app.d*/.onPostCreate(savedInstanceState);
        if (savedInstanceState != null) {
            ((d) this).crashHelper.recordHandledException(new Exception("RecommenderStackActivity is trying to restore"));
        }
    }
}
