package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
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
import be.b0;
import be.d0;
import be.e0;
import be.f0;
import be.j0;
import be.k0;
import be.l0;
import be.m0;
import be.n0;
import be.o0;
import be.v;
import be.z;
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

/* JADX INFO: loaded from: classes24.dex */
@Instrumented
public class LottieAnimationView extends AppCompatImageView {
    private static final b0<Throwable> DEFAULT_FAILURE_LISTENER = new b0() { // from class: be.h
        @Override // be.b0
        public final void onResult(Object obj) {
            LottieAnimationView.d((Throwable) obj);
        }
    };
    private static final String TAG = "LottieAnimationView";
    private String animationName;
    private int animationResId;
    private boolean autoPlay;
    private boolean cacheComposition;
    private r<be.j> compositionTask;
    private b0<Throwable> failureListener;
    private int fallbackResource;
    private boolean ignoreUnschedule;
    private final b0<be.j> loadedListener;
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

        @Override // be.b0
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

    private static class c implements b0<be.j> {
        private final WeakReference<LottieAnimationView> a;

        public c(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference<>(lottieAnimationView);
        }

        @Override // be.b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(be.j jVar) {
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
        r(null, k0.lottieAnimationViewStyle);
    }

    private void A() {
        boolean zS = s();
        setImageDrawable(null);
        setImageDrawable(this.lottieDrawable);
        if (zS) {
            this.lottieDrawable.s0();
        }
    }

    private void D(float f, boolean z) {
        if (z) {
            this.userActionsTaken.add(a.SET_PROGRESS);
        }
        this.lottieDrawable.T0(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.cacheComposition ? v.r(lottieAnimationView.getContext(), str) : v.s(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void d(Throwable th) {
        if (!pe.l.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        pe.e.d("Unable to load composition.", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 e(LottieAnimationView lottieAnimationView, int i) {
        return lottieAnimationView.cacheComposition ? v.H(lottieAnimationView.getContext(), i) : v.I(lottieAnimationView.getContext(), i, null);
    }

    private void m() {
        r<be.j> rVar = this.compositionTask;
        if (rVar != null) {
            rVar.k(this.loadedListener);
            this.compositionTask.j(this.wrappedFailureListener);
        }
    }

    private void n() {
        this.lottieDrawable.x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r<be.j> p(final String str) {
        if (isInEditMode()) {
            return new r<>(new Callable() { // from class: be.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.c(this.a, str);
                }
            }, true);
        }
        return this.cacheComposition ? v.p(getContext(), str) : v.q(getContext(), str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private r<be.j> q(final int i) {
        if (isInEditMode()) {
            return new r<>(new Callable() { // from class: be.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.e(this.a, i);
                }
            }, true);
        }
        return this.cacheComposition ? v.F(getContext(), i) : v.G(getContext(), i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l0.LottieAnimationView, i, 0);
        this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(l0.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(l0.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(l0.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(l0.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_autoPlay, false)) {
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_loop, false)) {
            this.lottieDrawable.V0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(l0.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(l0.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(l0.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(l0.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(l0.LottieAnimationView_lottie_imageAssetsFolder));
        D(typedArrayObtainStyledAttributes.getFloat(l0.LottieAnimationView_lottie_progress, 0.0f), typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_progress));
        o(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_colorFilter)) {
            k(new ie.e("**"), e0.K, new qe.c(new n0(j.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(l0.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_renderMode)) {
            int i2 = l0.LottieAnimationView_lottie_renderMode;
            m0 m0Var = m0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, m0Var.ordinal());
            if (iOrdinal >= m0.values().length) {
                iOrdinal = m0Var.ordinal();
            }
            setRenderMode(m0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_asyncUpdates)) {
            int i3 = l0.LottieAnimationView_lottie_asyncUpdates;
            be.a aVar = be.a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i3, aVar.ordinal());
            if (iOrdinal2 >= m0.values().length) {
                iOrdinal2 = aVar.ordinal();
            }
            setAsyncUpdates(be.a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(l0.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(l0.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setCompositionTask(r<be.j> rVar) {
        f0<be.j> f0VarE = rVar.e();
        p pVar = this.lottieDrawable;
        if (f0VarE != null && pVar == getDrawable() && pVar.N() == f0VarE.b()) {
            return;
        }
        this.userActionsTaken.add(a.SET_ANIMATION);
        n();
        m();
        this.compositionTask = rVar.d(this.loadedListener).c(this.wrappedFailureListener);
    }

    public void B(int i, int i2) {
        this.lottieDrawable.L0(i, i2);
    }

    public void C(float f, float f2) {
        this.lottieDrawable.N0(f, f2);
    }

    public be.a getAsyncUpdates() {
        return this.lottieDrawable.I();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.lottieDrawable.J();
    }

    public boolean getClipTextToBoundingBox() {
        return this.lottieDrawable.L();
    }

    public boolean getClipToCompositionBounds() {
        return this.lottieDrawable.M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public be.j getComposition() {
        Drawable drawable = getDrawable();
        p pVar = this.lottieDrawable;
        if (drawable == pVar) {
            return pVar.N();
        }
        return null;
    }

    public long getDuration() {
        be.j composition = getComposition();
        if (composition != null) {
            return (long) composition.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.lottieDrawable.Q();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.S();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.lottieDrawable.U();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.W();
    }

    public float getMinFrame() {
        return this.lottieDrawable.X();
    }

    public j0 getPerformanceTracker() {
        return this.lottieDrawable.Y();
    }

    public float getProgress() {
        return this.lottieDrawable.Z();
    }

    public m0 getRenderMode() {
        return this.lottieDrawable.a0();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.b0();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.c0();
    }

    public float getSpeed() {
        return this.lottieDrawable.d0();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.r(animatorListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void invalidate() {
        super/*android.view.View*/.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof p) && ((p) drawable).a0() == m0.SOFTWARE) {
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

    public void j(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.s(animatorUpdateListener);
    }

    public <T> void k(ie.e eVar, T t, qe.c<T> cVar) {
        this.lottieDrawable.t(eVar, t, cVar);
    }

    public void l() {
        this.autoPlay = false;
        this.userActionsTaken.add(a.PLAY_OPTION);
        this.lottieDrawable.w();
    }

    public void o(boolean z) {
        this.lottieDrawable.E(z.MergePathsApi19, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (isInEditMode() || !this.autoPlay) {
            return;
        }
        this.lottieDrawable.n0();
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
            D(savedState.c, false);
        }
        if (!this.userActionsTaken.contains(a.PLAY_OPTION) && savedState.d) {
            u();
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
        savedState.c = this.lottieDrawable.Z();
        savedState.d = this.lottieDrawable.i0();
        savedState.e = this.lottieDrawable.S();
        savedState.f = this.lottieDrawable.c0();
        savedState.g = this.lottieDrawable.b0();
        return savedState;
    }

    public boolean s() {
        return this.lottieDrawable.h0();
    }

    public void setAnimation(int i) {
        this.animationResId = i;
        this.animationName = null;
        setCompositionTask(q(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        z(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.cacheComposition ? v.J(getContext(), str) : v.K(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.lottieDrawable.u0(z);
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.lottieDrawable.v0(z);
    }

    public void setAsyncUpdates(be.a aVar) {
        this.lottieDrawable.w0(aVar);
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.lottieDrawable.x0(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.lottieDrawable.y0(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setComposition(be.j jVar) {
        if (be.f.a) {
            LogInstrumentation.v(TAG, "Set Composition \n" + jVar);
        }
        this.lottieDrawable.setCallback(this);
        this.ignoreUnschedule = true;
        boolean zZ0 = this.lottieDrawable.z0(jVar);
        if (this.autoPlay) {
            this.lottieDrawable.n0();
        }
        this.ignoreUnschedule = false;
        if (getDrawable() != this.lottieDrawable || zZ0) {
            if (!zZ0) {
                A();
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
        this.lottieDrawable.A0(str);
    }

    public void setFailureListener(b0<Throwable> b0Var) {
        this.failureListener = b0Var;
    }

    public void setFallbackResource(int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(be.c cVar) {
        this.lottieDrawable.B0(cVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.lottieDrawable.C0(map);
    }

    public void setFrame(int i) {
        this.lottieDrawable.D0(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.lottieDrawable.E0(z);
    }

    public void setImageAssetDelegate(be.d dVar) {
        this.lottieDrawable.F0(dVar);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.G0(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.animationResId = 0;
        this.animationName = null;
        m();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        this.animationResId = 0;
        this.animationName = null;
        m();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i) {
        this.animationResId = 0;
        this.animationName = null;
        m();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.lottieDrawable.H0(z);
    }

    public void setMaxFrame(int i) {
        this.lottieDrawable.I0(i);
    }

    public void setMaxProgress(float f) {
        this.lottieDrawable.K0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.M0(str);
    }

    public void setMinFrame(int i) {
        this.lottieDrawable.O0(i);
    }

    public void setMinProgress(float f) {
        this.lottieDrawable.Q0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.lottieDrawable.R0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.lottieDrawable.S0(z);
    }

    public void setProgress(float f) {
        D(f, true);
    }

    public void setRenderMode(m0 m0Var) {
        this.lottieDrawable.U0(m0Var);
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(a.SET_REPEAT_COUNT);
        this.lottieDrawable.V0(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(a.SET_REPEAT_MODE);
        this.lottieDrawable.W0(i);
    }

    public void setSafeMode(boolean z) {
        this.lottieDrawable.X0(z);
    }

    public void setSpeed(float f) {
        this.lottieDrawable.Y0(f);
    }

    public void setTextDelegate(o0 o0Var) {
        this.lottieDrawable.Z0(o0Var);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.lottieDrawable.a1(z);
    }

    public void t() {
        this.autoPlay = false;
        this.lottieDrawable.m0();
    }

    public void u() {
        this.userActionsTaken.add(a.PLAY_OPTION);
        this.lottieDrawable.n0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void unscheduleDrawable(Drawable drawable) {
        p pVar;
        if (!this.ignoreUnschedule && drawable == (pVar = this.lottieDrawable) && pVar.h0()) {
            t();
        } else if (!this.ignoreUnschedule && (drawable instanceof p)) {
            p pVar2 = (p) drawable;
            if (pVar2.h0()) {
                pVar2.m0();
            }
        }
        super/*android.view.View*/.unscheduleDrawable(drawable);
    }

    public void v() {
        this.lottieDrawable.o0();
    }

    public void w(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.p0(animatorListener);
    }

    public void x() {
        this.userActionsTaken.add(a.PLAY_OPTION);
        this.lottieDrawable.s0();
    }

    public void y(InputStream inputStream, String str) {
        setCompositionTask(v.v(inputStream, str));
    }

    public void z(String str, String str2) {
        y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.J0(str);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.P0(str);
    }

    public void setAnimation(String str) {
        this.animationName = str;
        this.animationResId = 0;
        setCompositionTask(p(str));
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
        r(attributeSet, k0.lottieAnimationViewStyle);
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
        r(attributeSet, i);
    }
}
