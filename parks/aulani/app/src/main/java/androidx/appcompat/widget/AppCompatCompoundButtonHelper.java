package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class AppCompatCompoundButtonHelper {
    private ColorStateList mButtonTintList;
    private PorterDuff.Mode mButtonTintMode;
    private boolean mHasButtonTint;
    private boolean mHasButtonTintMode;
    private boolean mSkipNextApply;
    private final CompoundButton mView;

    AppCompatCompoundButtonHelper(CompoundButton r2) {
        this.mButtonTintList = null;
        this.mButtonTintMode = null;
        this.mHasButtonTint = false;
        this.mHasButtonTintMode = false;
        this.mView = r2;
    }

    void loadFromAttributes(AttributeSet r11, int r12) {
        TintTypedArray r1 = TintTypedArray.obtainStyledAttributes(this.mView.getContext(), r11, R.styleable.CompoundButton, r12, 0);
        CompoundButton r3 = this.mView;
        ViewCompat.saveAttributeDataForStyleable(r3, r3.getContext(), R.styleable.CompoundButton, r11, r1.getWrappedTypeArray(), r12, 0);
    L22:
        th = move-exception;
        r1.recycle();
        throw th;
    L4:
        if (r1.hasValue(R.styleable.CompoundButton_buttonCompat) == false) goto L10;
        int r13 = r1.getResourceId(R.styleable.CompoundButton_buttonCompat, 0);     // Catch: Throwable -> L22
        if (r13 == 0) goto L10;
        CompoundButton r14 = this.mView;     // Catch: Resources.NotFoundException -> L25 Throwable -> L22
        r14.setButtonDrawable(AppCompatResources.getDrawable(r14.getContext(), r13));     // Catch: Resources.NotFoundException -> L25 Throwable -> L22
    L15:
        if (r1.hasValue(R.styleable.CompoundButton_buttonTint) == false) goto L18;
        CompoundButtonCompat.setButtonTintList(this.mView, r1.getColorStateList(R.styleable.CompoundButton_buttonTint));     // Catch: Throwable -> L22
    L18:
        if (r1.hasValue(R.styleable.CompoundButton_buttonTintMode) == false) goto L20;
        CompoundButtonCompat.setButtonTintMode(this.mView, DrawableUtils.parseTintMode(r1.getInt(R.styleable.CompoundButton_buttonTintMode, -1), null));     // Catch: Throwable -> L22
    L20:
        r1.recycle();
        return;
    L10:
        if (r1.hasValue(R.styleable.CompoundButton_android_button) == false) goto L15;
        int r15 = r1.getResourceId(R.styleable.CompoundButton_android_button, 0);     // Catch: Throwable -> L22
        if (r15 == 0) goto L15;
        CompoundButton r16 = this.mView;     // Catch: Throwable -> L22
        r16.setButtonDrawable(AppCompatResources.getDrawable(r16.getContext(), r15));     // Catch: Throwable -> L22
        goto L15
    }

    void setSupportButtonTintList(ColorStateList r1) {
        this.mButtonTintList = r1;
        this.mHasButtonTint = true;
        applyButtonTint();
    }

    ColorStateList getSupportButtonTintList() {
        return this.mButtonTintList;
    }

    void setSupportButtonTintMode(PorterDuff.Mode r1) {
        this.mButtonTintMode = r1;
        this.mHasButtonTintMode = true;
        applyButtonTint();
    }

    PorterDuff.Mode getSupportButtonTintMode() {
        return this.mButtonTintMode;
    }

    void onSetButtonDrawable() {
        if (this.mSkipNextApply == false) goto L6;
        this.mSkipNextApply = false;
        return;
    L6:
        this.mSkipNextApply = true;
        applyButtonTint();
    }

    void applyButtonTint() {
        Drawable r0 = CompoundButtonCompat.getButtonDrawable(this.mView);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mHasButtonTint == false) goto L7;
    L8:
        Drawable r1 = DrawableCompat.wrap(r0).mutate();
        if (this.mHasButtonTint == false) goto L12;
        DrawableCompat.setTintList(r1, this.mButtonTintList);
    L12:
        if (this.mHasButtonTintMode == false) goto L15;
        DrawableCompat.setTintMode(r1, this.mButtonTintMode);
    L15:
        if (r1.isStateful() == false) goto L17;
        r1.setState(this.mView.getDrawableState());
    L17:
        this.mView.setButtonDrawable(r1);
        return;
    L7:
        if (this.mHasButtonTintMode == true) goto L8;
    }
}
