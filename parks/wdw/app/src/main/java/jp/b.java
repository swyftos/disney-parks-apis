package jp;

import e5.d;

/* JADX INFO: loaded from: classes3.dex */
public class b extends e5.a<d.a, d, Void> {
    private static final e5.a.a<d.a, d, Void> NOTIFIER_CALLBACK = new a();

    class a extends e5.a.a<d.a, d, Void> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d.a aVar, d dVar, int i, Void r4) {
            aVar.a(dVar, i);
        }
    }

    public b() {
        super(NOTIFIER_CALLBACK);
    }
}
