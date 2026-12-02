package com.disney.id.android;

import V3.C0717d;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "r", "(LCa/e;)Ljava/lang/Object;", "Lb4/n;", "i", "Lb4/n;", "A", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lcom/disney/id/android/Z;", "j", "Lcom/disney/id/android/Z;", "z", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "Lcom/disney/id/android/m;", "k", "Lcom/disney/id/android/m;", "x", "()Lcom/disney/id/android/m;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/m;)V", "initializationCallbackHolder", "Lcom/disney/id/android/W;", "l", "Lcom/disney/id/android/W;", "y", "()Lcom/disney/id/android/W;", "setOneIDSCALPBundle$OneID_release", "(Lcom/disney/id/android/W;)V", "oneIDSCALPBundle", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class PeriodicSCALPBundlerWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public b4.n tracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Z swid;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public InterfaceC1133m initializationCallbackHolder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public W oneIDSCALPBundle;

    /* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2", f = "PeriodicSCALPBundlerWorker.kt", l = {51, 59}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Landroidx/work/ListenableWorker$a;", "<anonymous>", "(LXa/J;)Landroidx/work/ListenableWorker$a;"}, k = 3, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1})
    static final class a extends kotlin.coroutines.jvm.internal.l implements Ka.p<Xa.J, Ca.e<? super ListenableWorker.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f16314j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f16315k;

        a(Ca.e<? super a> eVar) {
            super(2, eVar);
        }

        public final Ca.e<za.G> create(Object obj, Ca.e<?> eVar) {
            return PeriodicSCALPBundlerWorker.this.new a(eVar);
        }

        public final Object invoke(Xa.J j5, Ca.e<? super ListenableWorker.a> eVar) {
            return create(j5, eVar).invokeSuspend(za.G.a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0090  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
        
            if (r14 == r0) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ConfigData configData;
            TrackerEventKey trackerEventKey;
            ListenableWorker.a aVarA;
            Object objF = Da.b.f();
            int i5 = this.f16315k;
            try {
                if (i5 == 0) {
                    za.s.b(obj);
                    b4.n nVarA = PeriodicSCALPBundlerWorker.this.A();
                    TrackerEventKey trackerEventKey2 = PeriodicSCALPBundlerWorker.this.x().getTrackerEventKey();
                    TrackerEventKey trackerEventKeyB = b4.n.a.b(nVarA, trackerEventKey2 != null ? trackerEventKey2.getId() : null, b4.c.f13453r0, PeriodicSCALPBundlerWorker.this.z().get(), "from(periodicworker)", null, 16, null);
                    W wY = PeriodicSCALPBundlerWorker.this.y();
                    this.f16314j = trackerEventKeyB;
                    this.f16315k = 1;
                    obj = wY.a(trackerEventKeyB, this);
                    i5 = trackerEventKeyB;
                    if (obj == objF) {
                    }
                    return objF;
                }
                if (i5 == 1) {
                    TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.f16314j;
                    za.s.b(obj);
                    i5 = trackerEventKey3;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    za.s.b(obj);
                }
                aVarA = ((Boolean) obj).booleanValue() ? ListenableWorker.a.c() : ListenableWorker.a.a();
                if (aVarA == null) {
                    aVarA = ListenableWorker.a.a();
                }
                kotlin.jvm.internal.t.e(aVarA, "configData?.let {\n\n     …    } ?: Result.failure()");
                return aVarA;
                configData = (ConfigData) obj;
                trackerEventKey = i5;
            } catch (Throwable unused) {
                configData = null;
                trackerEventKey = i5;
            }
            if (configData != null) {
                W wY2 = PeriodicSCALPBundlerWorker.this.y();
                this.f16314j = null;
                this.f16315k = 2;
                obj = wY2.c(trackerEventKey, configData, this);
            } else {
                aVarA = ListenableWorker.a.a();
            }
            kotlin.jvm.internal.t.e(aVarA, "configData?.let {\n\n     …    } ?: Result.failure()");
            return aVarA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicSCALPBundlerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.jvm.internal.t.f(context, "appContext");
        kotlin.jvm.internal.t.f(workerParameters, "workerParameters");
        C0717d.a().r(this);
    }

    public final b4.n A() {
        b4.n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        kotlin.jvm.internal.t.w("tracker");
        return null;
    }

    @Override // androidx.work.CoroutineWorker
    public Object r(Ca.e<? super ListenableWorker.a> eVar) {
        return Xa.g.g(Xa.a0.c(), new a(null), eVar);
    }

    public final InterfaceC1133m x() {
        InterfaceC1133m interfaceC1133m = this.initializationCallbackHolder;
        if (interfaceC1133m != null) {
            return interfaceC1133m;
        }
        kotlin.jvm.internal.t.w("initializationCallbackHolder");
        return null;
    }

    public final W y() {
        W w4 = this.oneIDSCALPBundle;
        if (w4 != null) {
            return w4;
        }
        kotlin.jvm.internal.t.w("oneIDSCALPBundle");
        return null;
    }

    public final Z z() {
        Z z4 = this.swid;
        if (z4 != null) {
            return z4;
        }
        kotlin.jvm.internal.t.w("swid");
        return null;
    }
}
