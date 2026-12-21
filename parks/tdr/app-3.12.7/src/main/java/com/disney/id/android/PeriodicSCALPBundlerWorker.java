package com.disney.id.android;

import U3.C1869d;
import Xa.C2042c0;
import Xa.C2053i;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "r", "(LCa/e;)Ljava/lang/Object;", "La4/n;", "i", "La4/n;", "A", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "j", "Lcom/disney/id/android/Z;", "z", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/m;", "k", "Lcom/disney/id/android/m;", "x", "()Lcom/disney/id/android/m;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/m;)V", "initializationCallbackHolder", "Lcom/disney/id/android/W;", "l", "Lcom/disney/id/android/W;", "y", "()Lcom/disney/id/android/W;", "setOneIDSCALPBundle$OneID_release", "(Lcom/disney/id/android/W;)V", "oneIDSCALPBundle", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class PeriodicSCALPBundlerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p005a4.n tracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2549m initializationCallbackHolder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public W oneIDSCALPBundle;

    /* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2", f = "PeriodicSCALPBundlerWorker.kt", l = {51, 59}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Landroidx/work/ListenableWorker$a;", "<anonymous>", "(LXa/L;)Landroidx/work/ListenableWorker$a;"}, k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class a extends p144kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.L, Ca.e<? super ListenableWorker.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f25792j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f25793k;

        a(Ca.e<? super a> eVar) {
            super(2, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<p337za.G> create(Object obj, Ca.e<?> eVar) {
            return PeriodicSCALPBundlerWorker.this.new a(eVar);
        }

        @Override // Ka.p
        public final Object invoke(Xa.L l10, Ca.e<? super ListenableWorker.a> eVar) {
            return ((a) create(l10, eVar)).invokeSuspend(p337za.G.f62060a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0090  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
        
            if (r14 == r0) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ConfigData configData;
            TrackerEventKey trackerEventKey;
            ListenableWorker.a aVarA;
            Object objF = Da.b.f();
            int i10 = this.f25793k;
            try {
                if (i10 == 0) {
                    p337za.s.b(obj);
                    p005a4.n nVarA = PeriodicSCALPBundlerWorker.this.A();
                    TrackerEventKey trackerEventKey2 = PeriodicSCALPBundlerWorker.this.x().getTrackerEventKey();
                    TrackerEventKey trackerEventKeyB = a4.n.a.b(nVarA, trackerEventKey2 != null ? trackerEventKey2.getId() : null, p005a4.c.f14674r0, PeriodicSCALPBundlerWorker.this.z().get(), "from(periodicworker)", null, 16, null);
                    W wY = PeriodicSCALPBundlerWorker.this.y();
                    this.f25792j = trackerEventKeyB;
                    this.f25793k = 1;
                    obj = wY.a(trackerEventKeyB, this);
                    i10 = trackerEventKeyB;
                    if (obj == objF) {
                    }
                    return objF;
                }
                if (i10 == 1) {
                    TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.f25792j;
                    p337za.s.b(obj);
                    i10 = trackerEventKey3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p337za.s.b(obj);
                }
                aVarA = ((Boolean) obj).booleanValue() ? ListenableWorker.a.c() : ListenableWorker.a.a();
                if (aVarA == null) {
                    aVarA = ListenableWorker.a.a();
                }
                C4448t.e(aVarA, "configData?.let {\n\n     …    } ?: Result.failure()");
                return aVarA;
                configData = (ConfigData) obj;
                trackerEventKey = i10;
            } catch (Throwable unused) {
                configData = null;
                trackerEventKey = i10;
            }
            if (configData != null) {
                W wY2 = PeriodicSCALPBundlerWorker.this.y();
                this.f25792j = null;
                this.f25793k = 2;
                obj = wY2.c(trackerEventKey, configData, this);
            } else {
                aVarA = ListenableWorker.a.a();
            }
            C4448t.e(aVarA, "configData?.let {\n\n     …    } ?: Result.failure()");
            return aVarA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicSCALPBundlerWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        C4448t.f(appContext, "appContext");
        C4448t.f(workerParameters, "workerParameters");
        C1869d.a().p(this);
    }

    public final p005a4.n A() {
        p005a4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }

    @Override // androidx.work.CoroutineWorker
    public Object r(Ca.e<? super ListenableWorker.a> eVar) {
        return C2053i.g(C2042c0.c(), new a(null), eVar);
    }

    public final InterfaceC2549m x() {
        InterfaceC2549m interfaceC2549m = this.initializationCallbackHolder;
        if (interfaceC2549m != null) {
            return interfaceC2549m;
        }
        C4448t.w("initializationCallbackHolder");
        return null;
    }

    public final W y() {
        W w10 = this.oneIDSCALPBundle;
        if (w10 != null) {
            return w10;
        }
        C4448t.w("oneIDSCALPBundle");
        return null;
    }

    public final Z z() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }
}
