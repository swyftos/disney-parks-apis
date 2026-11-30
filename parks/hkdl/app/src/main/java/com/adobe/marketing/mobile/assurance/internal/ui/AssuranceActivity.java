package com.adobe.marketing.mobile.assurance.internal.ui;

import android.os.Bundle;
import android.view.Window;
import androidx.activity.s;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.y3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.navigation.m2;
import b1.u2;
import b1.w3;
import b1.z4;
import b1.z5;
import bc.b;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import d.n;
import java.util.ArrayList;
import k1.f3;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import u2.w;
import u3.t;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity;", "Landroidx/activity/s;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class AssuranceActivity extends s implements TraceFieldInterface {
    public Trace a;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b b;

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        static final class C0032a extends Lambda implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ AssuranceActivity a;
            final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b b;

            /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @SourceDebugExtension({"SMAP\nAssuranceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceActivity.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity$onCreate$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,77:1\n68#2,5:78\n73#2:109\n77#2:121\n75#3:83\n76#3,11:85\n89#3:120\n76#4:84\n460#5,13:96\n36#5:110\n473#5,3:117\n1114#6,6:111\n*S KotlinDebug\n*F\n+ 1 AssuranceActivity.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceActivity$onCreate$1$1$1\n*L\n48#1:78,5\n48#1:109\n48#1:121\n48#1:83\n48#1:85,11\n48#1:120\n48#1:84\n48#1:96,13\n61#1:110\n48#1:117,3\n61#1:111,6\n*E\n"})
            static final class C0033a extends Lambda implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ AssuranceActivity a;
                final /* synthetic */ com.adobe.marketing.mobile.assurance.internal.a.b b;

                /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                static final class C0034a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ AssuranceActivity a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0034a(AssuranceActivity assuranceActivity) {
                        super(0);
                        this.a = assuranceActivity;
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m207invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m207invoke() {
                        TraceFieldInterface traceFieldInterface = this.a;
                        Window window = traceFieldInterface.getWindow();
                        lc.a aVar = lc.a.a;
                        window.setStatusBarColor(k0.k(aVar.a()));
                        traceFieldInterface.getWindow().setNavigationBarColor(k0.k(aVar.a()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0033a(AssuranceActivity assuranceActivity, com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
                    super(2);
                    this.a = assuranceActivity;
                    this.b = bVar;
                }

                public final void a(Composer composer, int i) {
                    if ((i & 11) == 2 && composer.c()) {
                        composer.r();
                        return;
                    }
                    if (d.P()) {
                        d.Y(-1050647502, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AssuranceActivity.kt:46)");
                    }
                    Modifier modifierF = g3.f(y3.c(Modifier.a), 0.0f, 1, (Object) null);
                    e eVarM = e.a.m();
                    AssuranceActivity assuranceActivity = this.a;
                    com.adobe.marketing.mobile.assurance.internal.a.b bVar = this.b;
                    composer.N(733328855);
                    d0 d0VarK = p.k(eVarM, false, composer, 6);
                    composer.N(-1323940314);
                    u3.d dVar = (u3.d) composer.p(g1.f());
                    t tVar = (t) composer.p(g1.l());
                    h3 h3Var = (h3) composer.p(g1.s());
                    g.a aVar = g.y0;
                    Function0 function0A = aVar.a();
                    Function3 function3B = w.b(modifierF);
                    if (composer.E() == null) {
                        k1.g.d();
                    }
                    composer.n();
                    if (composer.C()) {
                        composer.V(function0A);
                    } else {
                        composer.j();
                    }
                    composer.U();
                    Composer composerA = q3.a(composer);
                    q3.b(composerA, d0VarK, aVar.e());
                    q3.b(composerA, dVar, aVar.c());
                    q3.b(composerA, tVar, aVar.d());
                    q3.b(composerA, h3Var, aVar.h());
                    composer.y();
                    function3B.invoke(f3.a(f3.b(composer)), composer, 0);
                    composer.N(2058660585);
                    v vVar = v.a;
                    composer.N(1157296644);
                    boolean zChanged = composer.changed(assuranceActivity);
                    Object objO = composer.O();
                    if (zChanged || objO == Composer.a.a()) {
                        objO = new C0034a(assuranceActivity);
                        composer.I(objO);
                    }
                    composer.Z();
                    q0.i((Function0) objO, composer, 0);
                    b.a(q8.t.a(new m2[0], composer, 8), bVar, composer, 8, 0);
                    composer.Z();
                    composer.l();
                    composer.Z();
                    composer.Z();
                    if (d.P()) {
                        d.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0032a(AssuranceActivity assuranceActivity, com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
                super(2);
                this.a = assuranceActivity;
                this.b = bVar;
            }

            public final void a(Composer composer, int i) {
                if ((i & 11) == 2 && composer.c()) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-1329664786, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous>.<anonymous> (AssuranceActivity.kt:41)");
                }
                z4.c(g3.f(Modifier.a, 0.0f, 1, (Object) null), (x1) null, lc.a.a.a(), 0L, (androidx.compose.foundation.t) null, 0.0f, s1.v.b(composer, -1050647502, true, new C0033a(this.a, this.b)), composer, 1573254, 58);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.adobe.marketing.mobile.assurance.internal.a.b bVar) {
            super(2);
            this.b = bVar;
        }

        public final void a(Composer composer, int i) {
            if ((i & 11) == 2 && composer.c()) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-760466150, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity.onCreate.<anonymous> (AssuranceActivity.kt:39)");
            }
            u2.b((b1.d0) null, (z5) null, (w3) null, s1.v.b(composer, -1329664786, true, new C0032a(AssuranceActivity.this, this.b)), composer, 3072, 7);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("AssuranceActivity");
        try {
            TraceMachine.enterMethod(this.a, "AssuranceActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "AssuranceActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        n.b(this, (k1.t) null, s1.v.c(-760466150, true, new a((com.adobe.marketing.mobile.assurance.internal.a.b) com.adobe.marketing.mobile.assurance.internal.d.appState.b().getValue())), 1, (Object) null);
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
