package M0;

import N0.C0574a;
import N0.G;
import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomSpanBundler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2828a = G.y0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2829b = G.y0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2830c = G.y0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2831d = G.y0(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2832e = G.y0(4);

    public static ArrayList<Bundle> a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (f fVar : (f[]) spanned.getSpans(0, spanned.length(), f.class)) {
            arrayList.add(b(spanned, fVar, 1, fVar.b()));
        }
        for (h hVar : (h[]) spanned.getSpans(0, spanned.length(), h.class)) {
            arrayList.add(b(spanned, hVar, 2, hVar.b()));
        }
        for (d dVar : (d[]) spanned.getSpans(0, spanned.length(), d.class)) {
            arrayList.add(b(spanned, dVar, 3, null));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i5, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f2828a, spanned.getSpanStart(obj));
        bundle2.putInt(f2829b, spanned.getSpanEnd(obj));
        bundle2.putInt(f2830c, spanned.getSpanFlags(obj));
        bundle2.putInt(f2831d, i5);
        if (bundle != null) {
            bundle2.putBundle(f2832e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i5 = bundle.getInt(f2828a);
        int i6 = bundle.getInt(f2829b);
        int i7 = bundle.getInt(f2830c);
        int i8 = bundle.getInt(f2831d, -1);
        Bundle bundle2 = bundle.getBundle(f2832e);
        if (i8 == 1) {
            spannable.setSpan(f.a((Bundle) C0574a.e(bundle2)), i5, i6, i7);
        } else if (i8 == 2) {
            spannable.setSpan(h.a((Bundle) C0574a.e(bundle2)), i5, i6, i7);
        } else {
            if (i8 != 3) {
                return;
            }
            spannable.setSpan(new d(), i5, i6, i7);
        }
    }
}
