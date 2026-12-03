package com.airbnb.lottie;

import A2.h;
import Ta.Q;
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
import p072o2.i;
import p072o2.j;
import p072o2.k;
import p072o2.l;
import p072o2.m;
import p072o2.n;
import p072o2.o;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f13855w = "LottieAnimationView";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final p072o2.g<Throwable> f13856x = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p072o2.g<p072o2.d> f13857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p072o2.g<Throwable> f13858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p072o2.g<Throwable> f13859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.a f13861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f13863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f13866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f13867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13870q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private m f13871r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set<i> f13872s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13873t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.airbnb.lottie.b<p072o2.d> f13874u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p072o2.d f13875v;

    class a implements p072o2.g<Throwable> {
        a() {
        }

        @Override // p072o2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            if (!h.k(th)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            A2.d.d("Unable to load composition.", th);
        }
    }

    class b implements p072o2.g<p072o2.d> {
        b() {
        }

        @Override // p072o2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p072o2.d dVar) {
            LottieAnimationView.this.setComposition(dVar);
        }
    }

    class c implements p072o2.g<Throwable> {
        c() {
        }

        @Override // p072o2.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            if (LottieAnimationView.this.f13860g != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f13860g);
            }
            (LottieAnimationView.this.f13859f == null ? LottieAnimationView.f13856x : LottieAnimationView.this.f13859f).a(th);
        }
    }

    class d implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13878a;

        d(int i5) {
            this.f13878a = i5;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            return LottieAnimationView.this.f13870q ? p072o2.e.o(LottieAnimationView.this.getContext(), this.f13878a) : p072o2.e.p(LottieAnimationView.this.getContext(), this.f13878a, null);
        }
    }

    class e implements Callable<k<p072o2.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13880a;

        e(String str) {
            this.f13880a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k<p072o2.d> call() {
            return LottieAnimationView.this.f13870q ? p072o2.e.f(LottieAnimationView.this.getContext(), this.f13880a) : p072o2.e.g(LottieAnimationView.this.getContext(), this.f13880a, null);
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13882a;

        static {
            int[] iArr = new int[m.values().length];
            f13882a = iArr;
            try {
                iArr[m.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13882a[m.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13882a[m.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f13883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f13885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f13886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f13887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13888f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13889g;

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
            public g[] newArray(int i5) {
                return new g[i5];
            }
        }

        /* synthetic */ g(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeString(this.f13883a);
            parcel.writeFloat(this.f13885c);
            parcel.writeInt(this.f13886d ? 1 : 0);
            parcel.writeString(this.f13887e);
            parcel.writeInt(this.f13888f);
            parcel.writeInt(this.f13889g);
        }

        g(Parcelable parcelable) {
            super(parcelable);
        }

        private g(Parcel parcel) {
            super(parcel);
            this.f13883a = parcel.readString();
            this.f13885c = parcel.readFloat();
            this.f13886d = parcel.readInt() == 1;
            this.f13887e = parcel.readString();
            this.f13888f = parcel.readInt();
            this.f13889g = parcel.readInt();
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13857d = new b();
        this.f13858e = new c();
        this.f13860g = 0;
        this.f13861h = new com.airbnb.lottie.a();
        this.f13865l = false;
        this.f13866m = false;
        this.f13867n = false;
        this.f13868o = false;
        this.f13869p = false;
        this.f13870q = true;
        this.f13871r = m.AUTOMATIC;
        this.f13872s = new HashSet();
        this.f13873t = 0;
        o(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    private void i() {
        com.airbnb.lottie.b<p072o2.d> bVar = this.f13874u;
        if (bVar != null) {
            bVar.k(this.f13857d);
            this.f13874u.j(this.f13858e);
        }
    }

    private void j() {
        this.f13875v = null;
        this.f13861h.i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private void l() {
        int i5 = f.f13882a[this.f13871r.ordinal()];
        int i6 = 2;
        if (i5 != 1) {
            if (i5 == 2 || i5 != 3) {
                i6 = 1;
            } else {
                p072o2.d dVar = this.f13875v;
                if (dVar != null) {
                    dVar.q();
                }
                p072o2.d dVar2 = this.f13875v;
                if (dVar2 != null && dVar2.m() > 4) {
                    i6 = 1;
                }
            }
        }
        if (i6 != getLayerType()) {
            setLayerType(i6, null);
        }
    }

    private com.airbnb.lottie.b<p072o2.d> m(String str) {
        if (isInEditMode()) {
            return new com.airbnb.lottie.b<>(new e(str), true);
        }
        return this.f13870q ? p072o2.e.d(getContext(), str) : p072o2.e.e(getContext(), str, null);
    }

    private com.airbnb.lottie.b<p072o2.d> n(int i5) {
        if (isInEditMode()) {
            return new com.airbnb.lottie.b<>(new d(i5), true);
        }
        return this.f13870q ? p072o2.e.m(getContext(), i5) : p072o2.e.n(getContext(), i5, null);
    }

    private void o(AttributeSet attributeSet, int i5) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i5, 0);
        this.f13870q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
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
            this.f13867n = true;
            this.f13869p = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f13861h.f0(-1);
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
            g(new p097t2.e("**"), j.f19191E, new B2.c(new n(p021e.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_scale)) {
            this.f13861h.i0(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_scale, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i6 = R$styleable.LottieAnimationView_lottie_renderMode;
            m mVar = m.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i6, mVar.ordinal());
            if (iOrdinal >= m.values().length) {
                iOrdinal = mVar.ordinal();
            }
            setRenderMode(m.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f13861h.k0(Boolean.valueOf(h.f(getContext()) != 0.0f));
        l();
        this.f13862i = true;
    }

    private void setCompositionTask(com.airbnb.lottie.b<p072o2.d> bVar) {
        j();
        i();
        this.f13874u = bVar.f(this.f13857d).e(this.f13858e);
    }

    private void v() {
        boolean zP = p();
        setImageDrawable(null);
        setImageDrawable(this.f13861h);
        if (zP) {
            this.f13861h.M();
        }
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z4) {
        p072o2.c.a("buildDrawingCache");
        this.f13873t++;
        super.buildDrawingCache(z4);
        if (this.f13873t == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z4) == null) {
            setRenderMode(m.HARDWARE);
        }
        this.f13873t--;
        p072o2.c.b("buildDrawingCache");
    }

    public <T> void g(p097t2.e eVar, T t5, B2.c<T> cVar) {
        this.f13861h.c(eVar, t5, cVar);
    }

    public p072o2.d getComposition() {
        return this.f13875v;
    }

    public long getDuration() {
        p072o2.d dVar = this.f13875v;
        if (dVar != null) {
            return (long) dVar.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f13861h.s();
    }

    public String getImageAssetsFolder() {
        return this.f13861h.v();
    }

    public float getMaxFrame() {
        return this.f13861h.w();
    }

    public float getMinFrame() {
        return this.f13861h.y();
    }

    public l getPerformanceTracker() {
        return this.f13861h.z();
    }

    public float getProgress() {
        return this.f13861h.A();
    }

    public int getRepeatCount() {
        return this.f13861h.B();
    }

    public int getRepeatMode() {
        return this.f13861h.C();
    }

    public float getScale() {
        return this.f13861h.D();
    }

    public float getSpeed() {
        return this.f13861h.E();
    }

    public void h() {
        this.f13867n = false;
        this.f13866m = false;
        this.f13865l = false;
        this.f13861h.h();
        l();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        com.airbnb.lottie.a aVar = this.f13861h;
        if (drawable2 == aVar) {
            super.invalidateDrawable(aVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void k(boolean z4) {
        this.f13861h.m(z4);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        if (this.f13869p || this.f13867n) {
            r();
            this.f13869p = false;
            this.f13867n = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (p()) {
            h();
            this.f13867n = true;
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
        String str = gVar.f13883a;
        this.f13863j = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f13863j);
        }
        int i5 = gVar.f13884b;
        this.f13864k = i5;
        if (i5 != 0) {
            setAnimation(i5);
        }
        setProgress(gVar.f13885c);
        if (gVar.f13886d) {
            r();
        }
        this.f13861h.T(gVar.f13887e);
        setRepeatMode(gVar.f13888f);
        setRepeatCount(gVar.f13889g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        gVar.f13883a = this.f13863j;
        gVar.f13884b = this.f13864k;
        gVar.f13885c = this.f13861h.A();
        gVar.f13886d = this.f13861h.H() || (!Q.O(this) && this.f13867n);
        gVar.f13887e = this.f13861h.v();
        gVar.f13888f = this.f13861h.C();
        gVar.f13889g = this.f13861h.B();
        return gVar;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i5) {
        if (this.f13862i) {
            if (!isShown()) {
                if (p()) {
                    q();
                    this.f13866m = true;
                    return;
                }
                return;
            }
            if (this.f13866m) {
                s();
            } else if (this.f13865l) {
                r();
            }
            this.f13866m = false;
            this.f13865l = false;
        }
    }

    public boolean p() {
        return this.f13861h.H();
    }

    public void q() {
        this.f13869p = false;
        this.f13867n = false;
        this.f13866m = false;
        this.f13865l = false;
        this.f13861h.J();
        l();
    }

    public void r() {
        if (!isShown()) {
            this.f13865l = true;
        } else {
            this.f13861h.K();
            l();
        }
    }

    public void s() {
        if (isShown()) {
            this.f13861h.M();
            l();
        } else {
            this.f13865l = false;
            this.f13866m = true;
        }
    }

    public void setAnimation(int i5) {
        this.f13864k = i5;
        this.f13863j = null;
        setCompositionTask(n(i5));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        u(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f13870q ? p072o2.e.q(getContext(), str) : p072o2.e.r(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z4) {
        this.f13861h.N(z4);
    }

    public void setCacheComposition(boolean z4) {
        this.f13870q = z4;
    }

    public void setComposition(p072o2.d dVar) {
        if (p072o2.c.f19138a) {
            Log.v(f13855w, "Set Composition \n" + dVar);
        }
        this.f13861h.setCallback(this);
        this.f13875v = dVar;
        this.f13868o = true;
        boolean zO = this.f13861h.O(dVar);
        this.f13868o = false;
        l();
        if (getDrawable() != this.f13861h || zO) {
            if (!zO) {
                v();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<i> it = this.f13872s.iterator();
            while (it.hasNext()) {
                it.next().a(dVar);
            }
        }
    }

    public void setFailureListener(p072o2.g<Throwable> gVar) {
        this.f13859f = gVar;
    }

    public void setFallbackResource(int i5) {
        this.f13860g = i5;
    }

    public void setFontAssetDelegate(p072o2.a aVar) {
        this.f13861h.P(aVar);
    }

    public void setFrame(int i5) {
        this.f13861h.Q(i5);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z4) {
        this.f13861h.R(z4);
    }

    public void setImageAssetDelegate(p072o2.b bVar) {
        this.f13861h.S(bVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f13861h.T(str);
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
    public void setImageResource(int i5) {
        i();
        super.setImageResource(i5);
    }

    public void setMaxFrame(int i5) {
        this.f13861h.U(i5);
    }

    public void setMaxProgress(float f5) {
        this.f13861h.W(f5);
    }

    public void setMinAndMaxFrame(String str) {
        this.f13861h.Y(str);
    }

    public void setMinFrame(int i5) {
        this.f13861h.Z(i5);
    }

    public void setMinProgress(float f5) {
        this.f13861h.b0(f5);
    }

    public void setOutlineMasksAndMattes(boolean z4) {
        this.f13861h.c0(z4);
    }

    public void setPerformanceTrackingEnabled(boolean z4) {
        this.f13861h.d0(z4);
    }

    public void setProgress(float f5) {
        this.f13861h.e0(f5);
    }

    public void setRenderMode(m mVar) {
        this.f13871r = mVar;
        l();
    }

    public void setRepeatCount(int i5) {
        this.f13861h.f0(i5);
    }

    public void setRepeatMode(int i5) {
        this.f13861h.g0(i5);
    }

    public void setSafeMode(boolean z4) {
        this.f13861h.h0(z4);
    }

    public void setScale(float f5) {
        this.f13861h.i0(f5);
        if (getDrawable() == this.f13861h) {
            v();
        }
    }

    public void setSpeed(float f5) {
        this.f13861h.j0(f5);
    }

    public void setTextDelegate(o oVar) {
        this.f13861h.l0(oVar);
    }

    public void t(InputStream inputStream, String str) {
        setCompositionTask(p072o2.e.h(inputStream, str));
    }

    public void u(String str, String str2) {
        t(new ByteArrayInputStream(str.getBytes()), str2);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        com.airbnb.lottie.a aVar;
        if (!this.f13868o && drawable == (aVar = this.f13861h) && aVar.H()) {
            q();
        } else if (!this.f13868o && (drawable instanceof com.airbnb.lottie.a)) {
            com.airbnb.lottie.a aVar2 = (com.airbnb.lottie.a) drawable;
            if (aVar2.H()) {
                aVar2.J();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f13861h.V(str);
    }

    public void setMinFrame(String str) {
        this.f13861h.a0(str);
    }

    public void setAnimation(String str) {
        this.f13863j = str;
        this.f13864k = 0;
        setCompositionTask(m(str));
    }
}
