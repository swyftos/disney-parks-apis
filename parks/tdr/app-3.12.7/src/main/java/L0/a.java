package L0;

import M0.C1466a;
import M0.G;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.checkerframework.dataflow.qual.Pure;
import p254t5.k;

/* JADX INFO: compiled from: Cue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f5113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f5114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f5115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f5122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f5126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f5128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public static final a f5103r = new b().o("").a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f5104s = G.y0(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f5105t = G.y0(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f5106u = G.y0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f5107v = G.y0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f5108w = G.y0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f5109x = G.y0(18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f5110y = G.y0(4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f5111z = G.y0(5);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f5092A = G.y0(6);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f5093B = G.y0(7);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f5094C = G.y0(8);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f5095D = G.y0(9);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f5096E = G.y0(10);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f5097F = G.y0(11);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f5098G = G.y0(12);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f5099H = G.y0(13);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f5100I = G.y0(14);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f5101J = G.y0(15);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f5102K = G.y0(16);

    /* JADX INFO: compiled from: Cue.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f5129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f5130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f5131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f5132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f5136h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f5137i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f5138j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f5139k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f5140l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f5141m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f5142n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5143o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5144p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f5145q;

        public a a() {
            return new a(this.f5129a, this.f5131c, this.f5132d, this.f5130b, this.f5133e, this.f5134f, this.f5135g, this.f5136h, this.f5137i, this.f5138j, this.f5139k, this.f5140l, this.f5141m, this.f5142n, this.f5143o, this.f5144p, this.f5145q);
        }

        public b b() {
            this.f5142n = false;
            return this;
        }

        @Pure
        public int c() {
            return this.f5135g;
        }

        @Pure
        public int d() {
            return this.f5137i;
        }

        @Pure
        public CharSequence e() {
            return this.f5129a;
        }

        public b f(Bitmap bitmap) {
            this.f5130b = bitmap;
            return this;
        }

        public b g(float f10) {
            this.f5141m = f10;
            return this;
        }

        public b h(float f10, int i10) {
            this.f5133e = f10;
            this.f5134f = i10;
            return this;
        }

        public b i(int i10) {
            this.f5135g = i10;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f5132d = alignment;
            return this;
        }

        public b k(float f10) {
            this.f5136h = f10;
            return this;
        }

        public b l(int i10) {
            this.f5137i = i10;
            return this;
        }

        public b m(float f10) {
            this.f5145q = f10;
            return this;
        }

        public b n(float f10) {
            this.f5140l = f10;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f5129a = charSequence;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f5131c = alignment;
            return this;
        }

        public b q(float f10, int i10) {
            this.f5139k = f10;
            this.f5138j = i10;
            return this;
        }

        public b r(int i10) {
            this.f5144p = i10;
            return this;
        }

        public b s(int i10) {
            this.f5143o = i10;
            this.f5142n = true;
            return this;
        }

        public b() {
            this.f5129a = null;
            this.f5130b = null;
            this.f5131c = null;
            this.f5132d = null;
            this.f5133e = -3.4028235E38f;
            this.f5134f = Integer.MIN_VALUE;
            this.f5135g = Integer.MIN_VALUE;
            this.f5136h = -3.4028235E38f;
            this.f5137i = Integer.MIN_VALUE;
            this.f5138j = Integer.MIN_VALUE;
            this.f5139k = -3.4028235E38f;
            this.f5140l = -3.4028235E38f;
            this.f5141m = -3.4028235E38f;
            this.f5142n = false;
            this.f5143o = -16777216;
            this.f5144p = Integer.MIN_VALUE;
        }

        private b(a aVar) {
            this.f5129a = aVar.f5112a;
            this.f5130b = aVar.f5115d;
            this.f5131c = aVar.f5113b;
            this.f5132d = aVar.f5114c;
            this.f5133e = aVar.f5116e;
            this.f5134f = aVar.f5117f;
            this.f5135g = aVar.f5118g;
            this.f5136h = aVar.f5119h;
            this.f5137i = aVar.f5120i;
            this.f5138j = aVar.f5125n;
            this.f5139k = aVar.f5126o;
            this.f5140l = aVar.f5121j;
            this.f5141m = aVar.f5122k;
            this.f5142n = aVar.f5123l;
            this.f5143o = aVar.f5124m;
            this.f5144p = aVar.f5127p;
            this.f5145q = aVar.f5128q;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f5104s);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f5105t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    c.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f5106u);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f5107v);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f5108w);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f5109x);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f5110y;
        if (bundle.containsKey(str)) {
            String str2 = f5111z;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f5092A;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = f5093B;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = f5094C;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = f5096E;
        if (bundle.containsKey(str6)) {
            String str7 = f5095D;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f5097F;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = f5098G;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = f5099H;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f5100I, false)) {
            bVar.b();
        }
        String str11 = f5101J;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = f5102K;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f5112a;
        if (charSequence != null) {
            bundle.putCharSequence(f5104s, charSequence);
            CharSequence charSequence2 = this.f5112a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListA = c.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f5105t, arrayListA);
                }
            }
        }
        bundle.putSerializable(f5106u, this.f5113b);
        bundle.putSerializable(f5107v, this.f5114c);
        bundle.putFloat(f5110y, this.f5116e);
        bundle.putInt(f5111z, this.f5117f);
        bundle.putInt(f5092A, this.f5118g);
        bundle.putFloat(f5093B, this.f5119h);
        bundle.putInt(f5094C, this.f5120i);
        bundle.putInt(f5095D, this.f5125n);
        bundle.putFloat(f5096E, this.f5126o);
        bundle.putFloat(f5097F, this.f5121j);
        bundle.putFloat(f5098G, this.f5122k);
        bundle.putBoolean(f5100I, this.f5123l);
        bundle.putInt(f5099H, this.f5124m);
        bundle.putInt(f5101J, this.f5127p);
        bundle.putFloat(f5102K, this.f5128q);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle d() {
        Bundle bundleC = c();
        if (this.f5115d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C1466a.g(this.f5115d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleC.putByteArray(f5109x, byteArrayOutputStream.toByteArray());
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
            if (TextUtils.equals(this.f5112a, aVar.f5112a) && this.f5113b == aVar.f5113b && this.f5114c == aVar.f5114c && ((bitmap = this.f5115d) != null ? !((bitmap2 = aVar.f5115d) == null || !bitmap.sameAs(bitmap2)) : aVar.f5115d == null) && this.f5116e == aVar.f5116e && this.f5117f == aVar.f5117f && this.f5118g == aVar.f5118g && this.f5119h == aVar.f5119h && this.f5120i == aVar.f5120i && this.f5121j == aVar.f5121j && this.f5122k == aVar.f5122k && this.f5123l == aVar.f5123l && this.f5124m == aVar.f5124m && this.f5125n == aVar.f5125n && this.f5126o == aVar.f5126o && this.f5127p == aVar.f5127p && this.f5128q == aVar.f5128q) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return k.b(this.f5112a, this.f5113b, this.f5114c, this.f5115d, Float.valueOf(this.f5116e), Integer.valueOf(this.f5117f), Integer.valueOf(this.f5118g), Float.valueOf(this.f5119h), Integer.valueOf(this.f5120i), Float.valueOf(this.f5121j), Float.valueOf(this.f5122k), Boolean.valueOf(this.f5123l), Integer.valueOf(this.f5124m), Integer.valueOf(this.f5125n), Float.valueOf(this.f5126o), Integer.valueOf(this.f5127p), Float.valueOf(this.f5128q));
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            C1466a.e(bitmap);
        } else {
            C1466a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f5112a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f5112a = charSequence.toString();
        } else {
            this.f5112a = null;
        }
        this.f5113b = alignment;
        this.f5114c = alignment2;
        this.f5115d = bitmap;
        this.f5116e = f10;
        this.f5117f = i10;
        this.f5118g = i11;
        this.f5119h = f11;
        this.f5120i = i12;
        this.f5121j = f13;
        this.f5122k = f14;
        this.f5123l = z10;
        this.f5124m = i14;
        this.f5125n = i13;
        this.f5126o = f12;
        this.f5127p = i15;
        this.f5128q = f15;
    }
}
