package com.disney.wdpro.support.util.annimations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001a\u0010!\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J \u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002J\u0016\u0010%\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\t\u0018\u00010&H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\u0005R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u0005¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/util/annimations/RotateProvider;", "Lcom/google/android/material/transition/VisibilityAnimatorProvider;", "isGrowing", "", "<init>", "(Z)V", "()Z", "setGrowing", "outgoingStartRotate", "", "getOutgoingStartRotate", "()F", "setOutgoingStartRotate", "(F)V", "outgoingEndRotate", "getOutgoingEndRotate", "setOutgoingEndRotate", "incomingStartRotate", "getIncomingStartRotate", "setIncomingStartRotate", "incomingEndRotate", "getIncomingEndRotate", "setIncomingEndRotate", "isRotateOnDisappear", "setRotateOnDisappear", "isVerticalRotate", "setVerticalRotate", "createAppear", "Landroid/animation/Animator;", "sceneRoot", "Landroid/view/ViewGroup;", "view", "Landroid/view/View;", "createDisappear", "createRotationAnimator", "startRotation", "endRotation", "getRotateOrientation", "Landroid/util/Property;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotateProvider implements VisibilityAnimatorProvider {
    private float incomingEndRotate;
    private float incomingStartRotate;
    private boolean isGrowing;
    private boolean isRotateOnDisappear;
    private boolean isVerticalRotate;
    private float outgoingEndRotate;
    private float outgoingStartRotate;

    public RotateProvider() {
        this(false, 1, null);
    }

    public RotateProvider(boolean z) {
        this.isGrowing = z;
        this.outgoingEndRotate = 180.0f;
        this.incomingStartRotate = 180.0f;
        this.incomingEndRotate = 360.0f;
        this.isRotateOnDisappear = true;
        this.isVerticalRotate = true;
    }

    public /* synthetic */ RotateProvider(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    private final Animator createRotationAnimator(final View view, float startRotation, float endRotation) {
        final float rotationX = view.getRotationX();
        final float rotationY = view.getRotationY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat(getRotateOrientation(), startRotation, endRotation));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.util.annimations.RotateProvider.createRotationAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setRotationX(rotationX);
                view.setRotationY(rotationY);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    private final Property<View, Float> getRotateOrientation() {
        return this.isVerticalRotate ? View.ROTATION_Y : View.ROTATION_X;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    public Animator createAppear(ViewGroup sceneRoot, View view) {
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        Intrinsics.checkNotNullParameter(view, "view");
        return this.isGrowing ? createRotationAnimator(view, this.incomingStartRotate, this.incomingEndRotate) : createRotationAnimator(view, this.outgoingEndRotate, this.outgoingStartRotate);
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    public Animator createDisappear(ViewGroup sceneRoot, View view) {
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.isRotateOnDisappear) {
            return this.isGrowing ? createRotationAnimator(view, this.outgoingStartRotate, this.outgoingEndRotate) : createRotationAnimator(view, this.incomingEndRotate, this.incomingStartRotate);
        }
        return null;
    }

    public final float getIncomingEndRotate() {
        return this.incomingEndRotate;
    }

    public final float getIncomingStartRotate() {
        return this.incomingStartRotate;
    }

    public final float getOutgoingEndRotate() {
        return this.outgoingEndRotate;
    }

    public final float getOutgoingStartRotate() {
        return this.outgoingStartRotate;
    }

    /* JADX INFO: renamed from: isGrowing, reason: from getter */
    public final boolean getIsGrowing() {
        return this.isGrowing;
    }

    /* JADX INFO: renamed from: isRotateOnDisappear, reason: from getter */
    public final boolean getIsRotateOnDisappear() {
        return this.isRotateOnDisappear;
    }

    /* JADX INFO: renamed from: isVerticalRotate, reason: from getter */
    public final boolean getIsVerticalRotate() {
        return this.isVerticalRotate;
    }

    public final void setGrowing(boolean z) {
        this.isGrowing = z;
    }

    public final void setIncomingEndRotate(float f) {
        this.incomingEndRotate = f;
    }

    public final void setIncomingStartRotate(float f) {
        this.incomingStartRotate = f;
    }

    public final void setOutgoingEndRotate(float f) {
        this.outgoingEndRotate = f;
    }

    public final void setOutgoingStartRotate(float f) {
        this.outgoingStartRotate = f;
    }

    public final void setRotateOnDisappear(boolean z) {
        this.isRotateOnDisappear = z;
    }

    public final void setVerticalRotate(boolean z) {
        this.isVerticalRotate = z;
    }
}
