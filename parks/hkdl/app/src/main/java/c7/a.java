package c7;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    private final ByteBuffer a = ByteBuffer.allocateDirect(500);
    private a6.h.e b;

    private boolean a(a6.h.d dVar, boolean z) {
        a6.h.e eVar;
        a6.h.b bVarB;
        int i = dVar.a;
        if (i == 2 || i == 15) {
            return true;
        }
        if (i != 3 || z) {
            return ((i != 6 && i != 3) || (eVar = this.b) == null || (bVarB = a6.h.b.b(eVar, dVar)) == null || bVarB.a()) ? false : true;
        }
        return false;
    }

    private void b() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position(byteBuffer.limit());
    }

    private void f(List<a6.h.d> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).a == 1) {
                this.b = a6.h.e.a(list.get(i));
            }
        }
    }

    public void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        this.a.clear();
        this.a.put(byteBuffer);
        this.a.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    public void d() {
        this.b = null;
        b();
    }

    public int e(ByteBuffer byteBuffer, boolean z) {
        if (this.a.hasRemaining()) {
            f(a6.h.e(this.a));
            b();
        }
        List<a6.h.d> listE = a6.h.e(byteBuffer);
        f(listE);
        int size = listE.size() - 1;
        int i = 0;
        while (size >= 0 && a(listE.get(size), z)) {
            if (listE.get(size).a == 6 || listE.get(size).a == 3) {
                i++;
            }
            size--;
        }
        if (i > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? listE.get(size).b.limit() : byteBuffer.position();
    }
}
