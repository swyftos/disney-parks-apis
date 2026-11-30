package com.contentsquare.android;

import aj.c;
import android.content.Context;
import gj.d;
import kj.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import mj.e;
import oi.b;
import ti.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/contentsquare/android/ErrorAnalysisModule;", "Loi/b;", "Lti/a;", "Lti/b$a;", "Lti/b;", "libraryInterface", "Lmj/e;", "crashHandlerController", "Lgj/c;", "networkEventController", "Lgj/d;", "networkEventCounter", "<init>", "(Lti/b;Lmj/e;Lgj/c;Lgj/d;)V", "(Lti/b;)V", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorAnalysisModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorAnalysisModule.kt\ncom/contentsquare/android/ErrorAnalysisModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class ErrorAnalysisModule implements b, a, ti.b.a {
    public final ti.b a;
    public final c b;
    public final e c;
    public final gj.c d;
    public Context e;
    public boolean f;

    public ErrorAnalysisModule(ti.b bVar, e eVar, gj.c cVar, d dVar) {
        e eVar2;
        gj.c cVar2;
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        this.a = bVar;
        this.b = new c("ErrorAnalysisModule");
        if (eVar == null) {
            int i = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            l0 l0Var = null;
            eVar2 = new e(new mj.d(bVar, new mj.c(null, 1, null), l0Var, i, defaultConstructorMarker), bVar, l0Var, i, defaultConstructorMarker);
        } else {
            eVar2 = eVar;
        }
        this.c = eVar2;
        jj.e eVar3 = new jj.e();
        jj.a aVar = new jj.a();
        hj.b bVar2 = new hj.b(null, null, 3, null);
        hj.a aVar2 = new hj.a(bVar, null, 2, null);
        jj.c cVar3 = new jj.c(bVar2, aVar2, bVar);
        if (cVar == null) {
            cVar2 = new gj.c(new ij.a(eVar3, new jj.b(), new jj.d(), aVar, cVar3, bVar), new i(bVar, aVar2, bVar2, null, 8, null), new ij.b(eVar3, aVar, cVar3), dVar == null ? new d() : dVar, bVar, null, 32, null);
        } else {
            cVar2 = cVar;
        }
        this.d = cVar2;
    }

    @Override // oi.b
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.e = context;
            this.f = true;
            fj.a.INSTANCE.a().b(this);
            this.a.b(this);
            if (this.c.b()) {
                Context context2 = this.e;
                if (context2 != null) {
                    this.c.c(context2);
                }
            } else if (this.e != null) {
                this.c.d();
            }
            if (this.d.k()) {
                this.d.q();
            } else {
                this.d.r();
            }
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while starting Error Analysis Module");
        }
    }

    @Override // ti.a
    public final void b(ui.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "event");
        try {
            gj.c.o(this.d, bVar, null, 2, null);
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while sending api error");
        }
    }

    @Override // ti.b.a
    public final void c(bj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        try {
            if (this.f) {
                if (this.c.b()) {
                    Context context = this.e;
                    if (context != null) {
                        this.c.c(context);
                    }
                } else if (this.e != null) {
                    this.c.d();
                }
                if (this.d.k()) {
                    this.d.q();
                } else {
                    this.d.r();
                }
                this.d.m();
            }
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while start/stop Error Analysis Module from onPreferenceChanged");
        }
    }

    @Override // ti.a
    public final boolean d() {
        return this.c.b();
    }

    @Override // oi.b
    public final void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.e = null;
            this.f = false;
            fj.a.INSTANCE.a().b(null);
            this.c.d();
            this.d.r();
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while stopping Error Analysis Module");
        }
    }

    @Override // ti.a
    public final boolean f() {
        return this.d.k();
    }

    public /* synthetic */ ErrorAnalysisModule(ti.b bVar, e eVar, gj.c cVar, d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? null : eVar, (i & 4) != 0 ? null : cVar, (i & 8) != 0 ? null : dVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorAnalysisModule(ti.b bVar) {
        this(bVar, null, null, null, 12, null);
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
    }
}
