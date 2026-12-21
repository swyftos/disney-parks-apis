package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import p159m0.Q;
import p173n2.i;
import p173n2.j;
import p173n2.k;
import p173n2.l;
import p173n2.m;
import p173n2.n;
import p173n2.o;
import p329z2.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f23333w = "LottieAnimationView";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final p173n2.g<Throwable> f23334x = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p173n2.g<p173n2.d> f23335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p173n2.g<Throwable> f23336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p173n2.g<Throwable> f23337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.a f23339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f23341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f23344m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f23345n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23346o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23347p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23348q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private m f23349r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set<i> f23350s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f23351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.airbnb.lottie.b<p173n2.d> f23352u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p173n2.d f23353v;

    class a implements p173n2.g<Throwable> {
        a() {
        }

        @Override // p173n2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            if (!h.k(th)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            p329z2.d.d("Unable to load composition.", th);
        }
    }

    class b implements p173n2.g<p173n2.d> {
        b() {
        }

        @Override // p173n2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p173n2.d dVar) {
            LottieAnimationView.this.setComposition(dVar);
        }
    }

    class c implements p173n2.g<Throwable> {
        c() {
        }

        @Override // p173n2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            if (LottieAnimationView.this.f23338g != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f23338g);
            }
            (LottieAnimationView.this.f23337f == null ? LottieAnimationView.f23334x : LottieAnimationView.this.f23337f).a(th);
        }
    }

    class d implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23356a;

        d(int i10) {
            this.f23356a = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            return LottieAnimationView.this.f23348q ? p173n2.e.o(LottieAnimationView.this.getContext(), this.f23356a) : p173n2.e.p(LottieAnimationView.this.getContext(), this.f23356a, null);
        }
    }

    class e implements Callable<k<p173n2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23358a;

        e(String str) {
            this.f23358a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p173n2.d> call() {
            return LottieAnimationView.this.f23348q ? p173n2.e.f(LottieAnimationView.this.getContext(), this.f23358a) : p173n2.e.g(LottieAnimationView.this.getContext(), this.f23358a, null);
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23360a;

        static {
            int[] iArr = new int[m.values().length];
            f23360a = iArr;
            try {
                iArr[m.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23360a[m.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23360a[m.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f23361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f23363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f23364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f23365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f23366f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f23367g;

        class a implements Parcelable.Creator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        /* synthetic */ g(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f23361a);
            parcel.writeFloat(this.f23363c);
            parcel.writeInt(this.f23364d ? 1 : 0);
            parcel.writeString(this.f23365e);
            parcel.writeInt(this.f23366f);
            parcel.writeInt(this.f23367g);
        }

        g(Parcelable parcelable) {
            super(parcelable);
        }

        private g(Parcel parcel) {
            super(parcel);
            this.f23361a = parcel.readString();
            this.f23363c = parcel.readFloat();
            this.f23364d = parcel.readInt() == 1;
            this.f23365e = parcel.readString();
            this.f23366f = parcel.readInt();
            this.f23367g = parcel.readInt();
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23335d = new b();
        this.f23336e = new c();
        this.f23338g = 0;
        this.f23339h = new com.airbnb.lottie.a();
        this.f23343l = false;
        this.f23344m = false;
        this.f23345n = false;
        this.f23346o = false;
        this.f23347p = false;
        this.f23348q = true;
        this.f23349r = m.AUTOMATIC;
        this.f23350s = new HashSet();
        this.f23351t = 0;
        o(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    private void i() {
        com.airbnb.lottie.b<p173n2.d> bVar = this.f23352u;
        if (bVar != null) {
            bVar.k(this.f23335d);
            this.f23352u.j(this.f23336e);
        }
    }

    private void j() {
        this.f23353v = null;
        this.f23339h.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private void l() {
        int i10 = f.f23360a[this.f23349r.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 == 2 || i10 != 3) {
                i11 = 1;
            } else {
                p173n2.d dVar = this.f23353v;
                if (dVar != null) {
                    dVar.q();
                }
                p173n2.d dVar2 = this.f23353v;
                if (dVar2 != null && dVar2.m() > 4) {
                    i11 = 1;
                }
            }
        }
        if (i11 != getLayerType()) {
            setLayerType(i11, null);
        }
    }

    private com.airbnb.lottie.b<p173n2.d> m(String str) {
        if (isInEditMode()) {
            return new com.airbnb.lottie.b<>(new e(str), true);
        }
        return this.f23348q ? p173n2.e.d(getContext(), str) : p173n2.e.e(getContext(), str, null);
    }

    private com.airbnb.lottie.b<p173n2.d> n(int i10) {
        if (isInEditMode()) {
            return new com.airbnb.lottie.b<>(new d(i10), true);
        }
        return this.f23348q ? p173n2.e.m(getContext(), i10) : p173n2.e.n(getContext(), i10, null);
    }

    private void o(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i10, 0);
        this.f23348q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f23345n = true;
            this.f23347p = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f23339h.f0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f));
        k(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            g(new p238s2.e("**"), j.f48785E, new A2.c(new n(p053e.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_scale)) {
            this.f23339h.i0(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_scale, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i11 = R$styleable.LottieAnimationView_lottie_renderMode;
            m mVar = m.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, mVar.ordinal());
            if (iOrdinal >= m.values().length) {
                iOrdinal = mVar.ordinal();
            }
            setRenderMode(m.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f23339h.k0(Boolean.valueOf(h.f(getContext()) != 0.0f));
        l();
        this.f23340i = true;
    }

    private void setCompositionTask(com.airbnb.lottie.b<p173n2.d> bVar) {
        j();
        i();
        this.f23352u = bVar.f(this.f23335d).e(this.f23336e);
    }

    private void v() {
        boolean zP = p();
        setImageDrawable(null);
        setImageDrawable(this.f23339h);
        if (zP) {
            this.f23339h.M();
        }
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z10) {
        p173n2.c.a("buildDrawingCache");
        this.f23351t++;
        super.buildDrawingCache(z10);
        if (this.f23351t == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z10) == null) {
            setRenderMode(m.HARDWARE);
        }
        this.f23351t--;
        p173n2.c.b("buildDrawingCache");
    }

    public <T> void g(p238s2.e eVar, T t10, A2.c<T> cVar) {
        this.f23339h.c(eVar, t10, cVar);
    }

    public p173n2.d getComposition() {
        return this.f23353v;
    }

    public long getDuration() {
        p173n2.d dVar = this.f23353v;
        if (dVar != null) {
            return (long) dVar.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f23339h.s();
    }

    public String getImageAssetsFolder() {
        return this.f23339h.v();
    }

    public float getMaxFrame() {
        return this.f23339h.w();
    }

    public float getMinFrame() {
        return this.f23339h.y();
    }

    public l getPerformanceTracker() {
        return this.f23339h.z();
    }

    public float getProgress() {
        return this.f23339h.A();
    }

    public int getRepeatCount() {
        return this.f23339h.B();
    }

    public int getRepeatMode() {
        return this.f23339h.C();
    }

    public float getScale() {
        return this.f23339h.D();
    }

    public float getSpeed() {
        return this.f23339h.E();
    }

    public void h() {
        this.f23345n = false;
        this.f23344m = false;
        this.f23343l = false;
        this.f23339h.h();
        l();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        com.airbnb.lottie.a aVar = this.f23339h;
        if (drawable2 == aVar) {
            super.invalidateDrawable(aVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void k(boolean z10) {
        this.f23339h.m(z10);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        if (this.f23347p || this.f23345n) {
            r();
            this.f23347p = false;
            this.f23345n = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (p()) {
            h();
            this.f23345n = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        String str = gVar.f23361a;
        this.f23341j = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f23341j);
        }
        int i10 = gVar.f23362b;
        this.f23342k = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(gVar.f23363c);
        if (gVar.f23364d) {
            r();
        }
        this.f23339h.T(gVar.f23365e);
        setRepeatMode(gVar.f23366f);
        setRepeatCount(gVar.f23367g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        gVar.f23361a = this.f23341j;
        gVar.f23362b = this.f23342k;
        gVar.f23363c = this.f23339h.A();
        gVar.f23364d = this.f23339h.H() || (!Q.O(this) && this.f23345n);
        gVar.f23365e = this.f23339h.v();
        gVar.f23366f = this.f23339h.C();
        gVar.f23367g = this.f23339h.B();
        return gVar;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        if (this.f23340i) {
            if (!isShown()) {
                if (p()) {
                    q();
                    this.f23344m = true;
                    return;
                }
                return;
            }
            if (this.f23344m) {
                s();
            } else if (this.f23343l) {
                r();
            }
            this.f23344m = false;
            this.f23343l = false;
        }
    }

    public boolean p() {
        return this.f23339h.H();
    }

    public void q() {
        this.f23347p = false;
        this.f23345n = false;
        this.f23344m = false;
        this.f23343l = false;
        this.f23339h.J();
        l();
    }

    public void r() {
        if (!isShown()) {
            this.f23343l = true;
        } else {
            this.f23339h.K();
            l();
        }
    }

    public void s() {
        if (isShown()) {
            this.f23339h.M();
            l();
        } else {
            this.f23343l = false;
            this.f23344m = true;
        }
    }

    public void setAnimation(int i10) {
        this.f23342k = i10;
        this.f23341j = null;
        setCompositionTask(n(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        u(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f23348q ? p173n2.e.q(getContext(), str) : p173n2.e.r(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f23339h.N(z10);
    }

    public void setCacheComposition(boolean z10) {
        this.f23348q = z10;
    }

    public void setComposition(p173n2.d dVar) {
        if (p173n2.c.f48732a) {
            Log.v(f23333w, "Set Composition \n" + dVar);
        }
        this.f23339h.setCallback(this);
        this.f23353v = dVar;
        this.f23346o = true;
        boolean zO = this.f23339h.O(dVar);
        this.f23346o = false;
        l();
        if (getDrawable() != this.f23339h || zO) {
            if (!zO) {
                v();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<i> it = this.f23350s.iterator();
            while (it.hasNext()) {
                it.next().a(dVar);
            }
        }
    }

    public void setFailureListener(p173n2.g<Throwable> gVar) {
        this.f23337f = gVar;
    }

    public void setFallbackResource(int i10) {
        this.f23338g = i10;
    }

    public void setFontAssetDelegate(p173n2.a aVar) {
        this.f23339h.P(aVar);
    }

    public void setFrame(int i10) {
        this.f23339h.Q(i10);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f23339h.R(z10);
    }

    public void setImageAssetDelegate(p173n2.b bVar) {
        this.f23339h.S(bVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f23339h.T(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        i();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        i();
        super.setImageResource(i10);
    }

    public void setMaxFrame(int i10) {
        this.f23339h.U(i10);
    }

    public void setMaxProgress(float f10) {
        this.f23339h.W(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f23339h.Y(str);
    }

    public void setMinFrame(int i10) {
        this.f23339h.Z(i10);
    }

    public void setMinProgress(float f10) {
        this.f23339h.b0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f23339h.c0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f23339h.d0(z10);
    }

    public void setProgress(float f10) {
        this.f23339h.e0(f10);
    }

    public void setRenderMode(m mVar) {
        this.f23349r = mVar;
        l();
    }

    public void setRepeatCount(int i10) {
        this.f23339h.f0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f23339h.g0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f23339h.h0(z10);
    }

    public void setScale(float f10) {
        this.f23339h.i0(f10);
        if (getDrawable() == this.f23339h) {
            v();
        }
    }

    public void setSpeed(float f10) {
        this.f23339h.j0(f10);
    }

    public void setTextDelegate(o oVar) {
        this.f23339h.l0(oVar);
    }

    public void t(InputStream inputStream, String str) {
        setCompositionTask(p173n2.e.h(inputStream, str));
    }

    public void u(String str, String str2) {
        t(new ByteArrayInputStream(str.getBytes()), str2);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        com.airbnb.lottie.a aVar;
        if (!this.f23346o && drawable == (aVar = this.f23339h) && aVar.H()) {
            q();
        } else if (!this.f23346o && (drawable instanceof com.airbnb.lottie.a)) {
            com.airbnb.lottie.a aVar2 = (com.airbnb.lottie.a) drawable;
            if (aVar2.H()) {
                aVar2.J();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f23339h.V(str);
    }

    public void setMinFrame(String str) {
        this.f23339h.a0(str);
    }

    public void setAnimation(String str) {
        this.f23341j = str;
        this.f23342k = 0;
        setCompositionTask(m(str));
    }
}
