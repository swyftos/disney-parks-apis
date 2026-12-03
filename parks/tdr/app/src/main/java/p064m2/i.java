package p064m2;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: StartWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p024e2.i f18258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkerParameters.a f18260c;

    public i(p024e2.i iVar, String str, WorkerParameters.a aVar) {
        this.f18258a = iVar;
        this.f18259b = str;
        this.f18260c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18258a.r().k(this.f18259b, this.f18260c);
    }
}
