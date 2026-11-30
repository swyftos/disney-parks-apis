package p6;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import h6.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class c implements w6.a<c> {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final o i;
    public final l j;
    public final Uri k;
    public final h l;
    private final List<g> m;

    public c(long j, long j2, long j3, boolean z, long j4, long j5, long j10, long j11, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j10;
        this.h = j11;
        this.l = hVar;
        this.i = oVar;
        this.k = uri;
        this.j = lVar;
        this.m = list == null ? Collections.EMPTY_LIST : list;
    }

    private static ArrayList<a> b(List<a> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i = streamKeyPoll.a;
        ArrayList<a> arrayList = new ArrayList<>();
        do {
            int i2 = streamKeyPoll.b;
            a aVar = list.get(i2);
            List<j> list2 = aVar.c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.c));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.a != i) {
                    break;
                }
            } while (streamKeyPoll.b == i2);
            arrayList.add(new a(aVar.a, aVar.b, arrayList2, aVar.d, aVar.e, aVar.f));
        } while (streamKeyPoll.a == i);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // w6.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c copy(List<StreamKey> list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        while (true) {
            if (i >= d()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).a != i) {
                long jE = e(i);
                if (jE != -9223372036854775807L) {
                    j += jE;
                }
            } else {
                g gVarC = c(i);
                arrayList.add(new g(gVarC.a, gVarC.b - j, b(gVarC.c, linkedList), gVarC.d));
            }
            i++;
        }
        long j2 = this.b;
        return new c(this.a, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }

    public final g c(int i) {
        return this.m.get(i);
    }

    public final int d() {
        return this.m.size();
    }

    public final long e(int i) {
        long j;
        long j2;
        if (i == this.m.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = this.m.get(i).b;
        } else {
            j = this.m.get(i + 1).b;
            j2 = this.m.get(i).b;
        }
        return j - j2;
    }

    public final long f(int i) {
        return q0.U0(e(i));
    }
}
