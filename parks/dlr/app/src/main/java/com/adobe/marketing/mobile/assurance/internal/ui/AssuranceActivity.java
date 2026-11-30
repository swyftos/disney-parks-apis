package com.adobe.marketing.mobile.assurance.internal.ui;

import android.os.Bundle;
import android.view.Window;
import androidx.activity.s;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import c1.b4;
import c1.l0;
import c1.qa;
import c1.s6;
import c1.v7;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import d.n;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.m;
import n1.w;
import n1.y;
import n1.y3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.Nullable;
import u8.l2;
import u8.v1;
import v1.v;
import w8.u;
import x2.d0;
import x3.d;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity;", "Landroidx/activity/s;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class AssuranceActivity extends s implements TraceFieldInterface {
    public Trace a;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function2<m, Integer, Unit> {
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b p;

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0025a extends Lambda implements Function2<m, Integer, Unit> {
            final /* synthetic */ AssuranceActivity l;
            final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b p;

            /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nAssuranceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceActivity.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity$onCreate$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,77:1\n68#2,5:78\n73#2:109\n77#2:121\n75#3:83\n76#3,11:85\n89#3:120\n76#4:84\n460#5,13:96\n36#5:110\n473#5,3:117\n1114#6,6:111\n*S KotlinDebug\n*F\n+ 1 AssuranceActivity.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity$onCreate$1$1$1\n*L\n48#1:78,5\n48#1:109\n48#1:121\n48#1:83\n48#1:85,11\n48#1:120\n48#1:84\n48#1:96,13\n61#1:110\n48#1:117,3\n61#1:111,6\n*E\n"})
            static final class C0026a extends Lambda implements Function2<m, Integer, Unit> {
                final /* synthetic */ AssuranceActivity l;
                final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b p;

                /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                static final class C0027a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ AssuranceActivity l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0027a(AssuranceActivity assuranceActivity) {
                        super(0);
                        this.l = assuranceActivity;
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m210invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m210invoke() {
                        TraceFieldInterface traceFieldInterface = this.l;
                        Window window = traceFieldInterface.getWindow();
                        sc.a aVar = sc.a.a;
                        window.setStatusBarColor(k0.j(aVar.a()));
                        traceFieldInterface.getWindow().setNavigationBarColor(k0.j(aVar.a()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0026a(AssuranceActivity assuranceActivity, com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
                    super(2);
                    this.l = assuranceActivity;
                    this.p = bVar;
                }

                public final void a(@Nullable m mVar, int i) {
                    if ((i & 11) == 2 && mVar.b()) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-1050647502, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AssuranceActivity.kt:46)");
                    }
                    e eVarF = i3.f(a4.c(e.a), 0.0f, 1, (Object) null);
                    b2.e eVarM = b2.e.a.m();
                    AssuranceActivity assuranceActivity = this.l;
                    com.adobe.marketing.mobile.assurance.internal.a.b bVar = this.p;
                    mVar.L(733328855);
                    d0 d0VarK = q.k(eVarM, false, mVar, 6);
                    mVar.L(-1323940314);
                    d dVar = (d) mVar.l(g1.f());
                    t tVar = (t) mVar.l(g1.l());
                    j3 j3Var = (j3) mVar.l(g1.s());
                    g.a aVar = g.k0;
                    Function0 function0A = aVar.a();
                    Function3 function3B = x2.w.b(eVarF);
                    if (mVar.B() == null) {
                        h.d();
                    }
                    mVar.k();
                    if (mVar.z()) {
                        mVar.T(function0A);
                    } else {
                        mVar.g();
                    }
                    mVar.S();
                    m mVarA = z4.a(mVar);
                    z4.b(mVarA, d0VarK, aVar.e());
                    z4.b(mVarA, dVar, aVar.c());
                    z4.b(mVarA, tVar, aVar.d());
                    z4.b(mVarA, j3Var, aVar.h());
                    mVar.v();
                    function3B.invoke(y3.a(y3.b(mVar)), mVar, 0);
                    mVar.L(2058660585);
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    mVar.L(1157296644);
                    boolean zChanged = mVar.changed(assuranceActivity);
                    Object objN = mVar.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new C0027a(assuranceActivity);
                        mVar.G(objN);
                    }
                    mVar.X();
                    z0.i((Function0) objN, mVar, 0);
                    v1.a(u.a(new l2[0], mVar, 8), bVar, mVar, 8, 0);
                    mVar.X();
                    mVar.i();
                    mVar.X();
                    mVar.X();
                    if (w.P()) {
                        w.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0025a(AssuranceActivity assuranceActivity, com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
                super(2);
                this.l = assuranceActivity;
                this.p = bVar;
            }

            public final void a(@Nullable m mVar, int i) {
                if ((i & 11) == 2 && mVar.b()) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1329664786, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous>.<anonymous> (AssuranceActivity.kt:41)");
                }
                v7.c(i3.f(e.a, 0.0f, 1, (Object) null), (x1) null, sc.a.a.a(), 0L, (androidx.compose.foundation.t) null, 0.0f, v.b(mVar, -1050647502, true, new C0026a(this.l, this.p)), mVar, 1573254, 58);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
            super(2);
            this.p = bVar;
        }

        public final void a(@Nullable m mVar, int i) {
            if ((i & 11) == 2 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-760466150, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous> (AssuranceActivity.kt:39)");
            }
            b4.b((l0) null, (qa) null, (s6) null, v.b(mVar, -1329664786, true, new C0025a(AssuranceActivity.this, this.p)), mVar, 3072, 7);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("AssuranceActivity");
        try {
            TraceMachine.enterMethod(this.a, "AssuranceActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "AssuranceActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        n.b(this, (y) null, v.c(-760466150, true, new a((com.adobe.marketing.mobile.assurance.internal.a.b) com.adobe.marketing.mobile.assurance.internal.d.appState.b().getValue())), 1, (Object) null);
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*android.app.Activity*/.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super/*android.app.Activity*/.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
