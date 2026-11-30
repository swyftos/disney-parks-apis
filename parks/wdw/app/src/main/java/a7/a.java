package a7;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import com.google.common.base.s;
import d8.x;
import h6.n0;
import h6.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
public class a implements w6.a<a> {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final C0000a e;
    public final b[] f;
    public final long g;
    public final long h;

    /* JADX INFO: renamed from: a7.a$a, reason: collision with other inner class name */
    public static class C0000a {
        public final UUID a;
        public final byte[] b;
        public final x[] c;

        public C0000a(UUID uuid, byte[] bArr, x[] xVarArr) {
            this.a = uuid;
            this.b = bArr;
            this.c = xVarArr;
        }
    }

    public a(int i, int i2, long j, long j2, long j3, int i3, boolean z, C0000a c0000a, b[] bVarArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : q0.j1(j2, 1000000L, j), j3 != 0 ? q0.j1(j3, 1000000L, j) : -9223372036854775807L, i3, z, c0000a, bVarArr);
    }

    @Override // w6.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a copy(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            b bVar2 = this.f[streamKey.b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((androidx.media3.common.a[]) arrayList3.toArray(new androidx.media3.common.a[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[streamKey.c]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((androidx.media3.common.a[]) arrayList3.toArray(new androidx.media3.common.a[0])));
        }
        return new a(this.a, this.b, this.g, this.h, this.c, this.d, this.e, (b[]) arrayList2.toArray(new b[0]));
    }

    public static class b {
        public final int a;
        public final String b;
        public final long c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final String i;
        public final androidx.media3.common.a[] j;
        public final int k;
        private final String l;
        private final String m;
        private final List<Long> n;
        private final long[] o;
        private final long p;

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, androidx.media3.common.a[] aVarArr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, aVarArr, list, q0.k1(list, 1000000L, j), q0.j1(j2, 1000000L, j));
        }

        public Uri a(int i, int i2) {
            s.y(this.j != null);
            s.y(this.n != null);
            s.y(i2 < this.n.size());
            String string = Integer.toString(this.j[i].j);
            String string2 = this.n.get(i2).toString();
            return n0.g(this.l, this.m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(androidx.media3.common.a[] aVarArr) {
            return new b(this.l, this.m, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, aVarArr, this.n, this.o, this.p);
        }

        public long c(int i) {
            if (i == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.o;
            return jArr[i + 1] - jArr[i];
        }

        public int d(long j) {
            return q0.h(this.o, j, true, true);
        }

        public long e(int i) {
            return this.o[i];
        }

        private b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, androidx.media3.common.a[] aVarArr, List<Long> list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.a = i;
            this.b = str3;
            this.c = j;
            this.d = str4;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = str5;
            this.j = aVarArr;
            this.n = list;
            this.o = jArr;
            this.p = j2;
            this.k = list.size();
        }
    }

    private a(int i, int i2, long j, long j2, int i3, boolean z, C0000a c0000a, b[] bVarArr) {
        this.a = i;
        this.b = i2;
        this.g = j;
        this.h = j2;
        this.c = i3;
        this.d = z;
        this.e = c0000a;
        this.f = bVarArr;
    }
}
