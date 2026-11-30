package y5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.google.common.base.p;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f23982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f23983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f23984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f23985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f23989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f23990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f23991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f23992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f23993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f23994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f23995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f23996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f23997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f23998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f23999r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Deprecated
    public static final a f23974s = new b().o("").a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f23975t = t0.F0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f23976u = t0.F0(17);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f23977v = t0.F0(1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f23978w = t0.F0(2);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f23979x = t0.F0(3);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f23980y = t0.F0(18);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f23981z = t0.F0(4);
    private static final String A = t0.F0(5);
    private static final String B = t0.F0(6);
    private static final String C = t0.F0(7);
    private static final String D = t0.F0(8);
    private static final String E = t0.F0(9);
    private static final String F = t0.F0(10);
    private static final String G = t0.F0(11);
    private static final String H = t0.F0(12);
    private static final String I = t0.F0(13);
    private static final String J = t0.F0(14);
    private static final String K = t0.F0(15);
    private static final String L = t0.F0(16);
    private static final String M = t0.F0(19);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f24000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f24001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f24002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f24003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f24004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f24005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f24006g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f24007h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24008i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f24009j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f24010k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f24011l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f24012m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f24013n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f24014o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f24015p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f24016q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f24017r;

        public a a() {
            return new a(this.f24000a, this.f24002c, this.f24003d, this.f24001b, this.f24004e, this.f24005f, this.f24006g, this.f24007h, this.f24008i, this.f24009j, this.f24010k, this.f24011l, this.f24012m, this.f24013n, this.f24014o, this.f24015p, this.f24016q, this.f24017r);
        }

        public b b() {
            this.f24013n = false;
            return this;
        }

        public int c() {
            return this.f24006g;
        }

        public int d() {
            return this.f24008i;
        }

        public CharSequence e() {
            return this.f24000a;
        }

        public b f(Bitmap bitmap) {
            this.f24001b = bitmap;
            this.f24000a = null;
            return this;
        }

        public b g(float f6) {
            this.f24012m = f6;
            return this;
        }

        public b h(float f6, int i6) {
            this.f24004e = f6;
            this.f24005f = i6;
            return this;
        }

        public b i(int i6) {
            this.f24006g = i6;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f24003d = alignment;
            return this;
        }

        public b k(float f6) {
            this.f24007h = f6;
            return this;
        }

        public b l(int i6) {
            this.f24008i = i6;
            return this;
        }

        public b m(float f6) {
            this.f24016q = f6;
            return this;
        }

        public b n(float f6) {
            this.f24011l = f6;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f24000a = charSequence;
            this.f24001b = null;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f24002c = alignment;
            return this;
        }

        public b q(float f6, int i6) {
            this.f24010k = f6;
            this.f24009j = i6;
            return this;
        }

        public b r(int i6) {
            this.f24015p = i6;
            return this;
        }

        public b s(int i6) {
            this.f24014o = i6;
            this.f24013n = true;
            return this;
        }

        public b t(int i6) {
            this.f24017r = i6;
            return this;
        }

        public b() {
            this.f24000a = null;
            this.f24001b = null;
            this.f24002c = null;
            this.f24003d = null;
            this.f24004e = -3.4028235E38f;
            this.f24005f = Integer.MIN_VALUE;
            this.f24006g = Integer.MIN_VALUE;
            this.f24007h = -3.4028235E38f;
            this.f24008i = Integer.MIN_VALUE;
            this.f24009j = Integer.MIN_VALUE;
            this.f24010k = -3.4028235E38f;
            this.f24011l = -3.4028235E38f;
            this.f24012m = -3.4028235E38f;
            this.f24013n = false;
            this.f24014o = -16777216;
            this.f24015p = Integer.MIN_VALUE;
        }

        private b(a aVar) {
            this.f24000a = aVar.f23982a;
            this.f24001b = aVar.f23985d;
            this.f24002c = aVar.f23983b;
            this.f24003d = aVar.f23984c;
            this.f24004e = aVar.f23986e;
            this.f24005f = aVar.f23987f;
            this.f24006g = aVar.f23988g;
            this.f24007h = aVar.f23989h;
            this.f24008i = aVar.f23990i;
            this.f24009j = aVar.f23995n;
            this.f24010k = aVar.f23996o;
            this.f24011l = aVar.f23991j;
            this.f24012m = aVar.f23992k;
            this.f24013n = aVar.f23993l;
            this.f24014o = aVar.f23994m;
            this.f24015p = aVar.f23997p;
            this.f24016q = aVar.f23998q;
            this.f24017r = aVar.f23999r;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f23975t);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f23976u);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    d.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f23977v);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f23978w);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f23979x);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f23980y);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f23981z;
        if (bundle.containsKey(str)) {
            String str2 = A;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = B;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = C;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = D;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = F;
        if (bundle.containsKey(str6)) {
            String str7 = E;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = G;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = H;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = I;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(J, false)) {
            bVar.b();
        }
        String str11 = K;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = L;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        String str13 = M;
        if (bundle.containsKey(str13)) {
            bVar.t(bundle.getInt(str13));
        }
        return bVar.a();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f23982a;
        if (charSequence != null) {
            bundle.putCharSequence(f23975t, charSequence);
            CharSequence charSequence2 = this.f23982a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListA = d.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f23976u, arrayListA);
                }
            }
        }
        bundle.putSerializable(f23977v, this.f23983b);
        bundle.putSerializable(f23978w, this.f23984c);
        bundle.putFloat(f23981z, this.f23986e);
        bundle.putInt(A, this.f23987f);
        bundle.putInt(B, this.f23988g);
        bundle.putFloat(C, this.f23989h);
        bundle.putInt(D, this.f23990i);
        bundle.putInt(E, this.f23995n);
        bundle.putFloat(F, this.f23996o);
        bundle.putFloat(G, this.f23991j);
        bundle.putFloat(H, this.f23992k);
        bundle.putBoolean(J, this.f23993l);
        bundle.putInt(I, this.f23994m);
        bundle.putInt(K, this.f23997p);
        bundle.putFloat(L, this.f23998q);
        bundle.putInt(M, this.f23999r);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle d() {
        Bundle bundleC = c();
        if (this.f23985d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            p.y(this.f23985d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleC.putByteArray(f23980y, byteArrayOutputStream.toByteArray());
        }
        return bundleC;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (TextUtils.equals(this.f23982a, aVar.f23982a) && this.f23983b == aVar.f23983b && this.f23984c == aVar.f23984c && ((bitmap = this.f23985d) != null ? !((bitmap2 = aVar.f23985d) == null || !bitmap.sameAs(bitmap2)) : aVar.f23985d == null) && this.f23986e == aVar.f23986e && this.f23987f == aVar.f23987f && this.f23988g == aVar.f23988g && this.f23989h == aVar.f23989h && this.f23990i == aVar.f23990i && this.f23991j == aVar.f23991j && this.f23992k == aVar.f23992k && this.f23993l == aVar.f23993l && this.f23994m == aVar.f23994m && this.f23995n == aVar.f23995n && this.f23996o == aVar.f23996o && this.f23997p == aVar.f23997p && this.f23998q == aVar.f23998q && this.f23999r == aVar.f23999r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f23982a, this.f23983b, this.f23984c, this.f23985d, Float.valueOf(this.f23986e), Integer.valueOf(this.f23987f), Integer.valueOf(this.f23988g), Float.valueOf(this.f23989h), Integer.valueOf(this.f23990i), Float.valueOf(this.f23991j), Float.valueOf(this.f23992k), Boolean.valueOf(this.f23993l), Integer.valueOf(this.f23994m), Integer.valueOf(this.f23995n), Float.valueOf(this.f23996o), Integer.valueOf(this.f23997p), Float.valueOf(this.f23998q), Integer.valueOf(this.f23999r));
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f6, int i6, int i7, float f7, int i8, int i9, float f8, float f9, float f10, boolean z6, int i10, int i11, float f11, int i12) {
        if (charSequence == null) {
            p.s(bitmap);
        } else {
            p.d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f23982a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f23982a = charSequence.toString();
        } else {
            this.f23982a = null;
        }
        this.f23983b = alignment;
        this.f23984c = alignment2;
        this.f23985d = bitmap;
        this.f23986e = f6;
        this.f23987f = i6;
        this.f23988g = i7;
        this.f23989h = f7;
        this.f23990i = i8;
        this.f23991j = f9;
        this.f23992k = f10;
        this.f23993l = z6;
        this.f23994m = i10;
        this.f23995n = i9;
        this.f23996o = f8;
        this.f23997p = i11;
        this.f23998q = f11;
        this.f23999r = i12;
    }
}
