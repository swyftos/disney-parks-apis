package y5;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import com.google.common.base.p;
import java.util.ArrayList;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24024a = t0.F0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f24025b = t0.F0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f24026c = t0.F0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24027d = t0.F0(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24028e = t0.F0(4);

    public static ArrayList<Bundle> a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
            arrayList.add(b(spanned, gVar, 1, gVar.b()));
        }
        for (i iVar : (i[]) spanned.getSpans(0, spanned.length(), i.class)) {
            arrayList.add(b(spanned, iVar, 2, iVar.b()));
        }
        for (e eVar : (e[]) spanned.getSpans(0, spanned.length(), e.class)) {
            arrayList.add(b(spanned, eVar, 3, null));
        }
        for (j jVar : (j[]) spanned.getSpans(0, spanned.length(), j.class)) {
            arrayList.add(b(spanned, jVar, 4, jVar.b()));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i6, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f24024a, spanned.getSpanStart(obj));
        bundle2.putInt(f24025b, spanned.getSpanEnd(obj));
        bundle2.putInt(f24026c, spanned.getSpanFlags(obj));
        bundle2.putInt(f24027d, i6);
        if (bundle != null) {
            bundle2.putBundle(f24028e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i6 = bundle.getInt(f24024a);
        int i7 = bundle.getInt(f24025b);
        int i8 = bundle.getInt(f24026c);
        int i9 = bundle.getInt(f24027d, -1);
        Bundle bundle2 = bundle.getBundle(f24028e);
        if (i9 == 1) {
            spannable.setSpan(g.a((Bundle) p.s(bundle2)), i6, i7, i8);
            return;
        }
        if (i9 == 2) {
            spannable.setSpan(i.a((Bundle) p.s(bundle2)), i6, i7, i8);
        } else if (i9 == 3) {
            spannable.setSpan(new e(), i6, i7, i8);
        } else {
            if (i9 != 4) {
                return;
            }
            spannable.setSpan(j.a((Bundle) p.s(bundle2)), i6, i7, i8);
        }
    }
}
