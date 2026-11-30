package com.contentsquare.android;

import android.content.Context;
import cj.c;
import ij.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import mj.i;
import oj.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qi.b;
import vi.a;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/contentsquare/android/ErrorAnalysisModule;", "Lqi/b;", "Lvi/a;", "Lvi/b$a;", "Lvi/b;", "libraryInterface", "Loj/e;", "crashHandlerController", "Lij/c;", "networkEventController", "Lij/d;", "networkEventCounter", "<init>", "(Lvi/b;Loj/e;Lij/c;Lij/d;)V", "(Lvi/b;)V", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorAnalysisModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorAnalysisModule.kt\ncom/contentsquare/android/ErrorAnalysisModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class ErrorAnalysisModule implements b, a, vi.b.a {

    @NotNull
    public final vi.b a;

    @NotNull
    public final c b;

    @NotNull
    public final e c;

    @NotNull
    public final ij.c d;

    @Nullable
    public Context e;
    public boolean f;

    public ErrorAnalysisModule(vi.b bVar, e eVar, ij.c cVar, d dVar) {
        e eVar2;
        ij.c cVar2;
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        this.a = bVar;
        this.b = new c("ErrorAnalysisModule");
        if (eVar == null) {
            int i = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
            l0 l0Var = null;
            eVar2 = new e(new oj.d(bVar, new oj.c(null, 1, null), l0Var, i, defaultConstructorMarker), bVar, l0Var, i, defaultConstructorMarker);
        } else {
            eVar2 = eVar;
        }
        this.c = eVar2;
        lj.e eVar3 = new lj.e();
        lj.a aVar = new lj.a();
        jj.b bVar2 = new jj.b(null, null, 3, null);
        jj.a aVar2 = new jj.a(bVar, null, 2, null);
        lj.c cVar3 = new lj.c(bVar2, aVar2, bVar);
        if (cVar == null) {
            cVar2 = new ij.c(new kj.a(eVar3, new lj.b(), new lj.d(), aVar, cVar3, bVar), new i(bVar, aVar2, bVar2, null, 8, null), new kj.b(eVar3, aVar, cVar3), dVar == null ? new d() : dVar, bVar, null, 32, null);
        } else {
            cVar2 = cVar;
        }
        this.d = cVar2;
    }

    @Override // qi.b
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.e = context;
            this.f = true;
            hj.a.INSTANCE.a().b(this);
            this.a.i(this);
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

    @Override // vi.a
    public final boolean b() {
        return this.c.b();
    }

    @Override // vi.b.a
    public final void c(dj.c cVar) {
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

    @Override // vi.a
    public final boolean d() {
        return this.d.k();
    }

    @Override // vi.a
    public final void e(wi.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "event");
        try {
            ij.c.o(this.d, bVar, null, 2, null);
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while sending api error");
        }
    }

    @Override // qi.b
    public final void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.e = null;
            this.f = false;
            hj.a.INSTANCE.a().b(null);
            this.c.d();
            this.d.r();
        } catch (Throwable th2) {
            this.b.g(th2, "Exception received while stopping Error Analysis Module");
        }
    }

    public /* synthetic */ ErrorAnalysisModule(vi.b bVar, e eVar, ij.c cVar, d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? null : eVar, (i & 4) != 0 ? null : cVar, (i & 8) != 0 ? null : dVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorAnalysisModule(vi.b bVar) {
        this(bVar, null, null, null, 12, null);
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
    }
}
