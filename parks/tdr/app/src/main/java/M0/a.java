package M0;

import N0.C0574a;
import N0.G;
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
import u5.k;

/* JADX INFO: compiled from: Cue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f2790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f2791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f2792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f2798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2800l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2801m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f2802n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f2803o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2804p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f2805q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public static final a f2780r = new b().o("").a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f2781s = G.y0(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f2782t = G.y0(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f2783u = G.y0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f2784v = G.y0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f2785w = G.y0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f2786x = G.y0(18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f2787y = G.y0(4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f2788z = G.y0(5);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f2769A = G.y0(6);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f2770B = G.y0(7);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f2771C = G.y0(8);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f2772D = G.y0(9);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f2773E = G.y0(10);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f2774F = G.y0(11);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f2775G = G.y0(12);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f2776H = G.y0(13);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f2777I = G.y0(14);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f2778J = G.y0(15);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f2779K = G.y0(16);

    /* JADX INFO: compiled from: Cue.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f2806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f2807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f2808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f2809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f2810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f2811f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2812g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f2813h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f2814i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f2815j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f2816k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f2817l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f2818m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f2819n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f2820o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f2821p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f2822q;

        public a a() {
            return new a(this.f2806a, this.f2808c, this.f2809d, this.f2807b, this.f2810e, this.f2811f, this.f2812g, this.f2813h, this.f2814i, this.f2815j, this.f2816k, this.f2817l, this.f2818m, this.f2819n, this.f2820o, this.f2821p, this.f2822q);
        }

        public b b() {
            this.f2819n = false;
            return this;
        }

        @Pure
        public int c() {
            return this.f2812g;
        }

        @Pure
        public int d() {
            return this.f2814i;
        }

        @Pure
        public CharSequence e() {
            return this.f2806a;
        }

        public b f(Bitmap bitmap) {
            this.f2807b = bitmap;
            return this;
        }

        public b g(float f5) {
            this.f2818m = f5;
            return this;
        }

        public b h(float f5, int i5) {
            this.f2810e = f5;
            this.f2811f = i5;
            return this;
        }

        public b i(int i5) {
            this.f2812g = i5;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f2809d = alignment;
            return this;
        }

        public b k(float f5) {
            this.f2813h = f5;
            return this;
        }

        public b l(int i5) {
            this.f2814i = i5;
            return this;
        }

        public b m(float f5) {
            this.f2822q = f5;
            return this;
        }

        public b n(float f5) {
            this.f2817l = f5;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f2806a = charSequence;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f2808c = alignment;
            return this;
        }

        public b q(float f5, int i5) {
            this.f2816k = f5;
            this.f2815j = i5;
            return this;
        }

        public b r(int i5) {
            this.f2821p = i5;
            return this;
        }

        public b s(int i5) {
            this.f2820o = i5;
            this.f2819n = true;
            return this;
        }

        public b() {
            this.f2806a = null;
            this.f2807b = null;
            this.f2808c = null;
            this.f2809d = null;
            this.f2810e = -3.4028235E38f;
            this.f2811f = Integer.MIN_VALUE;
            this.f2812g = Integer.MIN_VALUE;
            this.f2813h = -3.4028235E38f;
            this.f2814i = Integer.MIN_VALUE;
            this.f2815j = Integer.MIN_VALUE;
            this.f2816k = -3.4028235E38f;
            this.f2817l = -3.4028235E38f;
            this.f2818m = -3.4028235E38f;
            this.f2819n = false;
            this.f2820o = -16777216;
            this.f2821p = Integer.MIN_VALUE;
        }

        private b(a aVar) {
            this.f2806a = aVar.f2789a;
            this.f2807b = aVar.f2792d;
            this.f2808c = aVar.f2790b;
            this.f2809d = aVar.f2791c;
            this.f2810e = aVar.f2793e;
            this.f2811f = aVar.f2794f;
            this.f2812g = aVar.f2795g;
            this.f2813h = aVar.f2796h;
            this.f2814i = aVar.f2797i;
            this.f2815j = aVar.f2802n;
            this.f2816k = aVar.f2803o;
            this.f2817l = aVar.f2798j;
            this.f2818m = aVar.f2799k;
            this.f2819n = aVar.f2800l;
            this.f2820o = aVar.f2801m;
            this.f2821p = aVar.f2804p;
            this.f2822q = aVar.f2805q;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f2781s);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f2782t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    c.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f2783u);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f2784v);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f2785w);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f2786x);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f2787y;
        if (bundle.containsKey(str)) {
            String str2 = f2788z;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f2769A;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = f2770B;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = f2771C;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = f2773E;
        if (bundle.containsKey(str6)) {
            String str7 = f2772D;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f2774F;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = f2775G;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = f2776H;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f2777I, false)) {
            bVar.b();
        }
        String str11 = f2778J;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = f2779K;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f2789a;
        if (charSequence != null) {
            bundle.putCharSequence(f2781s, charSequence);
            CharSequence charSequence2 = this.f2789a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListA = c.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f2782t, arrayListA);
                }
            }
        }
        bundle.putSerializable(f2783u, this.f2790b);
        bundle.putSerializable(f2784v, this.f2791c);
        bundle.putFloat(f2787y, this.f2793e);
        bundle.putInt(f2788z, this.f2794f);
        bundle.putInt(f2769A, this.f2795g);
        bundle.putFloat(f2770B, this.f2796h);
        bundle.putInt(f2771C, this.f2797i);
        bundle.putInt(f2772D, this.f2802n);
        bundle.putFloat(f2773E, this.f2803o);
        bundle.putFloat(f2774F, this.f2798j);
        bundle.putFloat(f2775G, this.f2799k);
        bundle.putBoolean(f2777I, this.f2800l);
        bundle.putInt(f2776H, this.f2801m);
        bundle.putInt(f2778J, this.f2804p);
        bundle.putFloat(f2779K, this.f2805q);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle d() {
        Bundle bundleC = c();
        if (this.f2792d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C0574a.g(this.f2792d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleC.putByteArray(f2786x, byteArrayOutputStream.toByteArray());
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
            if (TextUtils.equals(this.f2789a, aVar.f2789a) && this.f2790b == aVar.f2790b && this.f2791c == aVar.f2791c && ((bitmap = this.f2792d) != null ? !((bitmap2 = aVar.f2792d) == null || !bitmap.sameAs(bitmap2)) : aVar.f2792d == null) && this.f2793e == aVar.f2793e && this.f2794f == aVar.f2794f && this.f2795g == aVar.f2795g && this.f2796h == aVar.f2796h && this.f2797i == aVar.f2797i && this.f2798j == aVar.f2798j && this.f2799k == aVar.f2799k && this.f2800l == aVar.f2800l && this.f2801m == aVar.f2801m && this.f2802n == aVar.f2802n && this.f2803o == aVar.f2803o && this.f2804p == aVar.f2804p && this.f2805q == aVar.f2805q) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return k.b(new Object[]{this.f2789a, this.f2790b, this.f2791c, this.f2792d, Float.valueOf(this.f2793e), Integer.valueOf(this.f2794f), Integer.valueOf(this.f2795g), Float.valueOf(this.f2796h), Integer.valueOf(this.f2797i), Float.valueOf(this.f2798j), Float.valueOf(this.f2799k), Boolean.valueOf(this.f2800l), Integer.valueOf(this.f2801m), Integer.valueOf(this.f2802n), Float.valueOf(this.f2803o), Integer.valueOf(this.f2804p), Float.valueOf(this.f2805q)});
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f5, int i5, int i6, float f6, int i7, int i8, float f7, float f8, float f9, boolean z4, int i9, int i10, float f10) {
        if (charSequence == null) {
            C0574a.e(bitmap);
        } else {
            C0574a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f2789a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f2789a = charSequence.toString();
        } else {
            this.f2789a = null;
        }
        this.f2790b = alignment;
        this.f2791c = alignment2;
        this.f2792d = bitmap;
        this.f2793e = f5;
        this.f2794f = i5;
        this.f2795g = i6;
        this.f2796h = f6;
        this.f2797i = i7;
        this.f2798j = f8;
        this.f2799k = f9;
        this.f2800l = z4;
        this.f2801m = i9;
        this.f2802n = i8;
        this.f2803o = f7;
        this.f2804p = i10;
        this.f2805q = f10;
    }
}
