package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CheckedTextViewCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class AppCompatCheckedTextViewHelper {
    private ColorStateList mCheckMarkTintList;
    private PorterDuff.Mode mCheckMarkTintMode;
    private boolean mHasCheckMarkTint;
    private boolean mHasCheckMarkTintMode;
    private boolean mSkipNextApply;
    private final CheckedTextView mView;

    AppCompatCheckedTextViewHelper(CheckedTextView r2) {
        this.mCheckMarkTintList = null;
        this.mCheckMarkTintMode = null;
        this.mHasCheckMarkTint = false;
        this.mHasCheckMarkTintMode = false;
        this.mView = r2;
    }

    void loadFromAttributes(AttributeSet r11, int r12) {
        TintTypedArray r1 = TintTypedArray.obtainStyledAttributes(this.mView.getContext(), r11, R.styleable.CheckedTextView, r12, 0);
        CheckedTextView r3 = this.mView;
        ViewCompat.saveAttributeDataForStyleable(r3, r3.getContext(), R.styleable.CheckedTextView, r11, r1.getWrappedTypeArray(), r12, 0);
    L22:
        th = move-exception;
        r1.recycle();
        throw th;
    L4:
        if (r1.hasValue(R.styleable.CheckedTextView_checkMarkCompat) == false) goto L10;
        int r13 = r1.getResourceId(R.styleable.CheckedTextView_checkMarkCompat, 0);     // Catch: Throwable -> L22
        if (r13 == 0) goto L10;
        CheckedTextView r14 = this.mView;     // Catch: Resources.NotFoundException -> L25 Throwable -> L22
        r14.setCheckMarkDrawable(AppCompatResources.getDrawable(r14.getContext(), r13));     // Catch: Resources.NotFoundException -> L25 Throwable -> L22
    L15:
        if (r1.hasValue(R.styleable.CheckedTextView_checkMarkTint) == false) goto L18;
        CheckedTextViewCompat.setCheckMarkTintList(this.mView, r1.getColorStateList(R.styleable.CheckedTextView_checkMarkTint));     // Catch: Throwable -> L22
    L18:
        if (r1.hasValue(R.styleable.CheckedTextView_checkMarkTintMode) == false) goto L20;
        CheckedTextViewCompat.setCheckMarkTintMode(this.mView, DrawableUtils.parseTintMode(r1.getInt(R.styleable.CheckedTextView_checkMarkTintMode, -1), null));     // Catch: Throwable -> L22
    L20:
        r1.recycle();
        return;
    L10:
        if (r1.hasValue(R.styleable.CheckedTextView_android_checkMark) == false) goto L15;
        int r15 = r1.getResourceId(R.styleable.CheckedTextView_android_checkMark, 0);     // Catch: Throwable -> L22
        if (r15 == 0) goto L15;
        CheckedTextView r16 = this.mView;     // Catch: Throwable -> L22
        r16.setCheckMarkDrawable(AppCompatResources.getDrawable(r16.getContext(), r15));     // Catch: Throwable -> L22
        goto L15
    }

    void setSupportCheckMarkTintList(ColorStateList r1) {
        this.mCheckMarkTintList = r1;
        this.mHasCheckMarkTint = true;
        applyCheckMarkTint();
    }

    ColorStateList getSupportCheckMarkTintList() {
        return this.mCheckMarkTintList;
    }

    void setSupportCheckMarkTintMode(PorterDuff.Mode r1) {
        this.mCheckMarkTintMode = r1;
        this.mHasCheckMarkTintMode = true;
        applyCheckMarkTint();
    }

    PorterDuff.Mode getSupportCheckMarkTintMode() {
        return this.mCheckMarkTintMode;
    }

    void onSetCheckMarkDrawable() {
        if (this.mSkipNextApply == false) goto L6;
        this.mSkipNextApply = false;
        return;
    L6:
        this.mSkipNextApply = true;
        applyCheckMarkTint();
    }

    void applyCheckMarkTint() {
        Drawable r0 = CheckedTextViewCompat.getCheckMarkDrawable(this.mView);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mHasCheckMarkTint == false) goto L7;
    L8:
        Drawable r1 = DrawableCompat.wrap(r0).mutate();
        if (this.mHasCheckMarkTint == false) goto L12;
        DrawableCompat.setTintList(r1, this.mCheckMarkTintList);
    L12:
        if (this.mHasCheckMarkTintMode == false) goto L15;
        DrawableCompat.setTintMode(r1, this.mCheckMarkTintMode);
    L15:
        if (r1.isStateful() == false) goto L17;
        r1.setState(this.mView.getDrawableState());
    L17:
        this.mView.setCheckMarkDrawable(r1);
        return;
    L7:
        if (this.mHasCheckMarkTintMode == true) goto L8;
    }
}
