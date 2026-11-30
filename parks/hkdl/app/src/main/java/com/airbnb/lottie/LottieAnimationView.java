package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import ud.b0;
import ud.d0;
import ud.e0;
import ud.f0;
import ud.j0;
import ud.k0;
import ud.l0;
import ud.m0;
import ud.n0;
import ud.o0;
import ud.v;
import ud.z;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class LottieAnimationView extends AppCompatImageView {
    private static final b0<Throwable> DEFAULT_FAILURE_LISTENER = new b0() { // from class: ud.h
        @Override // ud.b0
        public final void onResult(Object obj) {
            LottieAnimationView.d((Throwable) obj);
        }
    };
    private static final String TAG = "LottieAnimationView";
    private String animationName;
    private int animationResId;
    private boolean autoPlay;
    private boolean cacheComposition;
    private r<ud.j> compositionTask;
    private b0<Throwable> failureListener;
    private int fallbackResource;
    private boolean ignoreUnschedule;
    private final b0<ud.j> loadedListener;
    private final p lottieDrawable;
    private final Set<d0> lottieOnCompositionLoadedListeners;
    private final Set<a> userActionsTaken;
    private final b0<Throwable> wrappedFailureListener;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String a;
        int b;
        float c;
        boolean d;
        String e;
        int f;
        int g;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, com.airbnb.lottie.a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }
    }

    private enum a {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    private static class b implements b0<Throwable> {
        private final WeakReference<LottieAnimationView> a;

        public b(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference<>(lottieAnimationView);
        }

        @Override // ud.b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            LottieAnimationView lottieAnimationView = this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.fallbackResource != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.fallbackResource);
            }
            (lottieAnimationView.failureListener == null ? LottieAnimationView.DEFAULT_FAILURE_LISTENER : lottieAnimationView.failureListener).onResult(th);
        }
    }

    private static class c implements b0<ud.j> {
        private final WeakReference<LottieAnimationView> a;

        public c(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference<>(lottieAnimationView);
        }

        @Override // ud.b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(ud.j jVar) {
            LottieAnimationView lottieAnimationView = this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(jVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new c(this);
        this.wrappedFailureListener = new b(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new p();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        q(null, k0.a);
    }

    private void B(float f, boolean z) {
        if (z) {
            this.userActionsTaken.add(a.SET_PROGRESS);
        }
        this.lottieDrawable.S0(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.cacheComposition ? v.r(lottieAnimationView.getContext(), str) : v.s(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void d(Throwable th) {
        if (!ie.l.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        ie.e.d("Unable to load composition.", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 e(LottieAnimationView lottieAnimationView, int i) {
        return lottieAnimationView.cacheComposition ? v.H(lottieAnimationView.getContext(), i) : v.I(lottieAnimationView.getContext(), i, null);
    }

    private void l() {
        r<ud.j> rVar = this.compositionTask;
        if (rVar != null) {
            rVar.k(this.loadedListener);
            this.compositionTask.j(this.wrappedFailureListener);
        }
    }

    private void m() {
        this.lottieDrawable.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r<ud.j> o(final String str) {
        if (isInEditMode()) {
            return new r<>(new Callable() { // from class: ud.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.c(this.a, str);
                }
            }, true);
        }
        return this.cacheComposition ? v.p(getContext(), str) : v.q(getContext(), str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r<ud.j> p(final int i) {
        if (isInEditMode()) {
            return new r<>(new Callable() { // from class: ud.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.e(this.a, i);
                }
            }, true);
        }
        return this.cacheComposition ? v.F(getContext(), i) : v.G(getContext(), i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l0.a, i, 0);
        this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(l0.f, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(l0.r);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(l0.m);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(l0.w);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(l0.r, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(l0.m);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(l0.w)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(l0.l, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(l0.e, false)) {
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(l0.p, false)) {
            this.lottieDrawable.U0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.u)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(l0.u, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.t)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(l0.t, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.v)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(l0.v, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.h)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(l0.h, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.g)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(l0.g, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.j)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(l0.j));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(l0.o));
        B(typedArrayObtainStyledAttributes.getFloat(l0.q, 0.0f), typedArrayObtainStyledAttributes.hasValue(l0.q));
        n(typedArrayObtainStyledAttributes.getBoolean(l0.k, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(l0.b, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(l0.c, true));
        if (typedArrayObtainStyledAttributes.hasValue(l0.i)) {
            j(new be.e("**"), e0.K, new je.c(new n0(j.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(l0.i, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.s)) {
            int i2 = l0.s;
            m0 m0Var = m0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, m0Var.ordinal());
            if (iOrdinal >= m0.values().length) {
                iOrdinal = m0Var.ordinal();
            }
            setRenderMode(m0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.d)) {
            int i3 = l0.d;
            ud.a aVar = ud.a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i3, aVar.ordinal());
            if (iOrdinal2 >= m0.values().length) {
                iOrdinal2 = aVar.ordinal();
            }
            setAsyncUpdates(ud.a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(l0.n, false));
        if (typedArrayObtainStyledAttributes.hasValue(l0.x)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(l0.x, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCompositionTask(r<ud.j> rVar) {
        f0<ud.j> f0VarE = rVar.e();
        p pVar = this.lottieDrawable;
        if (f0VarE != null && pVar == getDrawable() && pVar.M() == f0VarE.b()) {
            return;
        }
        this.userActionsTaken.add(a.SET_ANIMATION);
        m();
        l();
        this.compositionTask = rVar.d(this.loadedListener).c(this.wrappedFailureListener);
    }

    private void y() {
        boolean zR = r();
        setImageDrawable(null);
        setImageDrawable(this.lottieDrawable);
        if (zR) {
            this.lottieDrawable.r0();
        }
    }

    public void A(float f, float f2) {
        this.lottieDrawable.M0(f, f2);
    }

    public ud.a getAsyncUpdates() {
        return this.lottieDrawable.H();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.lottieDrawable.I();
    }

    public boolean getClipTextToBoundingBox() {
        return this.lottieDrawable.K();
    }

    public boolean getClipToCompositionBounds() {
        return this.lottieDrawable.L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ud.j getComposition() {
        Drawable drawable = getDrawable();
        p pVar = this.lottieDrawable;
        if (drawable == pVar) {
            return pVar.M();
        }
        return null;
    }

    public long getDuration() {
        ud.j composition = getComposition();
        if (composition != null) {
            return (long) composition.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.lottieDrawable.P();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.R();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.lottieDrawable.T();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.V();
    }

    public float getMinFrame() {
        return this.lottieDrawable.W();
    }

    public j0 getPerformanceTracker() {
        return this.lottieDrawable.X();
    }

    public float getProgress() {
        return this.lottieDrawable.Y();
    }

    public m0 getRenderMode() {
        return this.lottieDrawable.Z();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.a0();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.b0();
    }

    public float getSpeed() {
        return this.lottieDrawable.c0();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.r(animatorListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void invalidate() {
        super/*android.view.View*/.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof p) && ((p) drawable).Z() == m0.SOFTWARE) {
            this.lottieDrawable.invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        p pVar = this.lottieDrawable;
        if (drawable2 == pVar) {
            super/*android.view.View*/.invalidateDrawable(pVar);
        } else {
            super/*android.view.View*/.invalidateDrawable(drawable);
        }
    }

    public <T> void j(be.e eVar, T t, je.c<T> cVar) {
        this.lottieDrawable.s(eVar, t, cVar);
    }

    public void k() {
        this.autoPlay = false;
        this.userActionsTaken.add(a.PLAY_OPTION);
        this.lottieDrawable.v();
    }

    public void n(boolean z) {
        this.lottieDrawable.D(z.MergePathsApi19, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (isInEditMode() || !this.autoPlay) {
            return;
        }
        this.lottieDrawable.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super/*android.view.View*/.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(savedState.getSuperState());
        this.animationName = savedState.a;
        Set<a> set = this.userActionsTaken;
        a aVar = a.SET_ANIMATION;
        if (!set.contains(aVar) && !TextUtils.isEmpty(this.animationName)) {
            setAnimation(this.animationName);
        }
        this.animationResId = savedState.b;
        if (!this.userActionsTaken.contains(aVar) && (i = this.animationResId) != 0) {
            setAnimation(i);
        }
        if (!this.userActionsTaken.contains(a.SET_PROGRESS)) {
            B(savedState.c, false);
        }
        if (!this.userActionsTaken.contains(a.PLAY_OPTION) && savedState.d) {
            t();
        }
        if (!this.userActionsTaken.contains(a.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.e);
        }
        if (!this.userActionsTaken.contains(a.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f);
        }
        if (this.userActionsTaken.contains(a.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super/*android.view.View*/.onSaveInstanceState());
        savedState.a = this.animationName;
        savedState.b = this.animationResId;
        savedState.c = this.lottieDrawable.Y();
        savedState.d = this.lottieDrawable.h0();
        savedState.e = this.lottieDrawable.R();
        savedState.f = this.lottieDrawable.b0();
        savedState.g = this.lottieDrawable.a0();
        return savedState;
    }

    public boolean r() {
        return this.lottieDrawable.g0();
    }

    public void s() {
        this.autoPlay = false;
        this.lottieDrawable.l0();
    }

    public void setAnimation(int i) {
        this.animationResId = i;
        this.animationName = null;
        setCompositionTask(p(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        x(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.cacheComposition ? v.J(getContext(), str) : v.K(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.lottieDrawable.t0(z);
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.lottieDrawable.u0(z);
    }

    public void setAsyncUpdates(ud.a aVar) {
        this.lottieDrawable.v0(aVar);
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.lottieDrawable.w0(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.lottieDrawable.x0(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setComposition(ud.j jVar) {
        if (ud.f.a) {
            LogInstrumentation.v(TAG, "Set Composition \n" + jVar);
        }
        this.lottieDrawable.setCallback(this);
        this.ignoreUnschedule = true;
        boolean zY0 = this.lottieDrawable.y0(jVar);
        if (this.autoPlay) {
            this.lottieDrawable.m0();
        }
        this.ignoreUnschedule = false;
        if (getDrawable() != this.lottieDrawable || zY0) {
            if (!zY0) {
                y();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<d0> it = this.lottieOnCompositionLoadedListeners.iterator();
            while (it.hasNext()) {
                it.next().a(jVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.lottieDrawable.z0(str);
    }

    public void setFailureListener(b0<Throwable> b0Var) {
        this.failureListener = b0Var;
    }

    public void setFallbackResource(int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(ud.c cVar) {
        this.lottieDrawable.A0(cVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.lottieDrawable.B0(map);
    }

    public void setFrame(int i) {
        this.lottieDrawable.C0(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.lottieDrawable.D0(z);
    }

    public void setImageAssetDelegate(ud.d dVar) {
        this.lottieDrawable.E0(dVar);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.F0(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.animationResId = 0;
        this.animationName = null;
        l();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        this.animationResId = 0;
        this.animationName = null;
        l();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i) {
        this.animationResId = 0;
        this.animationName = null;
        l();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.lottieDrawable.G0(z);
    }

    public void setMaxFrame(int i) {
        this.lottieDrawable.H0(i);
    }

    public void setMaxProgress(float f) {
        this.lottieDrawable.J0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.L0(str);
    }

    public void setMinFrame(int i) {
        this.lottieDrawable.N0(i);
    }

    public void setMinProgress(float f) {
        this.lottieDrawable.P0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.lottieDrawable.Q0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.lottieDrawable.R0(z);
    }

    public void setProgress(float f) {
        B(f, true);
    }

    public void setRenderMode(m0 m0Var) {
        this.lottieDrawable.T0(m0Var);
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(a.SET_REPEAT_COUNT);
        this.lottieDrawable.U0(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(a.SET_REPEAT_MODE);
        this.lottieDrawable.V0(i);
    }

    public void setSafeMode(boolean z) {
        this.lottieDrawable.W0(z);
    }

    public void setSpeed(float f) {
        this.lottieDrawable.X0(f);
    }

    public void setTextDelegate(o0 o0Var) {
        this.lottieDrawable.Y0(o0Var);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.lottieDrawable.Z0(z);
    }

    public void t() {
        this.userActionsTaken.add(a.PLAY_OPTION);
        this.lottieDrawable.m0();
    }

    public void u() {
        this.lottieDrawable.n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unscheduleDrawable(Drawable drawable) {
        p pVar;
        if (!this.ignoreUnschedule && drawable == (pVar = this.lottieDrawable) && pVar.g0()) {
            s();
        } else if (!this.ignoreUnschedule && (drawable instanceof p)) {
            p pVar2 = (p) drawable;
            if (pVar2.g0()) {
                pVar2.l0();
            }
        }
        super/*android.view.View*/.unscheduleDrawable(drawable);
    }

    public void v(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.o0(animatorListener);
    }

    public void w(InputStream inputStream, String str) {
        setCompositionTask(v.v(inputStream, str));
    }

    public void x(String str, String str2) {
        w(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void z(int i, int i2) {
        this.lottieDrawable.K0(i, i2);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.I0(str);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.O0(str);
    }

    public void setAnimation(String str) {
        this.animationName = str;
        this.animationResId = 0;
        setCompositionTask(o(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new c(this);
        this.wrappedFailureListener = new b(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new p();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        q(attributeSet, k0.a);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.loadedListener = new c(this);
        this.wrappedFailureListener = new b(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new p();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        q(attributeSet, i);
    }
}
