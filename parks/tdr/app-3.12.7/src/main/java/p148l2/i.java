package p148l2;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: StartWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p043d2.i f47380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkerParameters.a f47382c;

    public i(p043d2.i iVar, String str, WorkerParameters.a aVar) {
        this.f47380a = iVar;
        this.f47381b = str;
        this.f47382c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f47380a.r().k(this.f47381b, this.f47382c);
    }
}
