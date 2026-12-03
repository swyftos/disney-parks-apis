package p044i2;

import android.content.Context;
import p019d2.l;
import p019d2.m;
import p039h2.b;
import p049j2.g;
import p059l2.p;
import p068n2.a;

/* JADX INFO: compiled from: NetworkMeteredController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends c<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17674e = l.f("NetworkMeteredCtrlr");

    public e(Context context, a aVar) {
        super(g.c(context, aVar).d());
    }

    @Override // p044i2.c
    boolean b(p pVar) {
        return pVar.f18084j.b() == m.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p044i2.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(b bVar) {
        return (bVar.a() && bVar.b()) ? false : true;
    }
}
