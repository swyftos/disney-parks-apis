package r6;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.t;
import com.google.common.collect.y0;
import e6.m;
import e6.u;
import e6.v;
import g8.s;
import h6.l0;
import j7.q;
import j7.r;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import m6.k2;
import q8.k0;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements f {
    private static final int[] g = {8, 13, 11, 2, 0, 1, 7};
    private final int b;
    private s.a c;
    private boolean d;
    private int e;
    private final boolean f;

    public d() {
        this(0, true);
    }

    public static /* synthetic */ boolean f(i iVar) {
        return !iVar.c.isEmpty();
    }

    private static void g(int i, List<Integer> list) {
        if (com.google.common.primitives.g.l(g, i) == -1 || list.contains(Integer.valueOf(i))) {
            return;
        }
        list.add(Integer.valueOf(i));
    }

    @SuppressLint({"SwitchIntDef"})
    private q i(int i, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, l0 l0Var) {
        if (i == 0) {
            return new q8.b();
        }
        if (i == 1) {
            return new q8.e();
        }
        if (i == 2) {
            return new q8.h();
        }
        if (i == 7) {
            return new c8.g(0, 0L);
        }
        if (i == 8) {
            return j(this.c, this.d, l0Var, aVar, list, this.e);
        }
        if (i == 11) {
            return k(this.b, this.f, aVar, list, l0Var, this.c, this.d);
        }
        if (i != 13) {
            return null;
        }
        return new l(aVar.d, l0Var, this.c, this.d);
    }

    private static d8.h j(s.a aVar, boolean z, l0 l0Var, androidx.media3.common.a aVar2, List<androidx.media3.common.a> list, int i) {
        int i2 = n(aVar2) ? 4 : 0;
        if (!z) {
            aVar = s.a.a;
            i2 |= 32;
        }
        s.a aVar3 = aVar;
        int iJ = i2 | d8.h.j(i);
        if (list == null) {
            list = y0.x();
        }
        return new d8.h(aVar3, iJ, l0Var, null, list, null);
    }

    private static k0 k(int i, boolean z, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, l0 l0Var, s.a aVar2, boolean z2) {
        int i2;
        int i3 = i | 16;
        if (list != null) {
            i3 = i | 48;
        } else {
            list = z ? Collections.singletonList(new androidx.media3.common.a.b().y0("application/cea-608").P()) : Collections.EMPTY_LIST;
        }
        String str = aVar.k;
        if (!TextUtils.isEmpty(str)) {
            if (!v.b(str, "audio/mp4a-latm")) {
                i3 |= 2;
            }
            if (!v.b(str, "video/avc")) {
                i3 |= 4;
            }
        }
        if (z2) {
            i2 = 0;
        } else {
            aVar2 = s.a.a;
            i2 = 1;
        }
        return new k0(2, i2, aVar2, l0Var, new q8.j(i3, list), 112800);
    }

    private static boolean n(androidx.media3.common.a aVar) {
        u uVar = aVar.l;
        return (uVar == null || uVar.h(i.class, new t() { // from class: r6.c
            public final boolean apply(Object obj) {
                return d.f((i) obj);
            }
        }) == null) ? false : true;
    }

    private static boolean p(q qVar, r rVar) throws IOException {
        try {
            return qVar.f(rVar);
        } catch (EOFException unused) {
            return false;
        } finally {
            rVar.resetPeekPosition();
        }
    }

    @Override // r6.f
    public androidx.media3.common.a d(androidx.media3.common.a aVar) {
        String str;
        if (!this.d || !this.c.a(aVar)) {
            return aVar;
        }
        androidx.media3.common.a.b bVarY = aVar.b().y0("application/x-media3-cues").Y(this.c.b(aVar));
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.o);
        if (aVar.k != null) {
            str = " " + aVar.k;
        } else {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        }
        sb.append(str);
        return bVarY.U(sb.toString()).C0(Long.MAX_VALUE).P();
    }

    @Override // r6.f
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a e(Uri uri, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, l0 l0Var, Map<String, List<String>> map, r rVar, k2 k2Var) throws IOException {
        int iA = m.a(aVar.o);
        int iB = m.b(map);
        int iC = m.c(uri);
        int[] iArr = g;
        ArrayList arrayList = new ArrayList(iArr.length);
        g(iA, arrayList);
        g(iB, arrayList);
        g(iC, arrayList);
        int i = 0;
        for (int i2 : iArr) {
            g(i2, arrayList);
        }
        rVar.resetPeekPosition();
        q qVar = null;
        while (i < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i)).intValue();
            ArrayList arrayList2 = arrayList;
            q qVar2 = (q) com.google.common.base.s.s(i(iIntValue, aVar, list, l0Var));
            if (p(qVar2, rVar)) {
                return new a(qVar2, aVar, l0Var, this.c, this.d);
            }
            if (qVar == null && (iIntValue == iA || iIntValue == iB || iIntValue == iC || iIntValue == 11)) {
                qVar = qVar2;
            }
            i++;
            arrayList = arrayList2;
        }
        return new a((q) com.google.common.base.s.s(qVar), aVar, l0Var, this.c, this.d);
    }

    @Override // r6.f
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public d b(boolean z) {
        this.d = z;
        return this;
    }

    @Override // r6.f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public d c(int i) {
        this.e = i;
        return this;
    }

    @Override // r6.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public d a(s.a aVar) {
        this.c = aVar;
        return this;
    }

    public d(int i, boolean z) {
        this.b = i;
        this.f = z;
        this.c = new g8.h();
    }
}
