package p095h2;

import android.content.Context;
import p030c2.l;
import p030c2.m;
import p082g2.b;
import p108i2.g;
import p134k2.p;
import p161m2.a;

/* JADX INFO: compiled from: NetworkNotRoamingController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends c<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f33838e = l.f("NetworkNotRoamingCtrlr");

    public f(Context context, a aVar) {
        super(g.c(context, aVar).d());
    }

    @Override // p095h2.c
    boolean b(p pVar) {
        return pVar.f47046j.b() == m.NOT_ROAMING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p095h2.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(b bVar) {
        return (bVar.a() && bVar.c()) ? false : true;
    }
}
