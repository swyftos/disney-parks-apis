package p044i2;

import android.content.Context;
import p019d2.m;
import p039h2.b;
import p049j2.g;
import p059l2.p;
import p068n2.a;

/* JADX INFO: compiled from: NetworkConnectedController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d extends c<b> {
    public d(Context context, a aVar) {
        super(g.c(context, aVar).d());
    }

    @Override // p044i2.c
    boolean b(p pVar) {
        return pVar.f18084j.b() == m.CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p044i2.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(b bVar) {
        return (bVar.a() && bVar.d()) ? false : true;
    }
}
