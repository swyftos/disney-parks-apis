package com.disney.wdpro.support.util;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class KeyboardUtil {
    private static final int MINIMUM_BOTTOM_PADDING = 1;
    private View containerView;
    private View contentView;
    private View decorView;
    private OnKeyboardVisibilityChangedListener listener;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;

    public interface OnKeyboardVisibilityChangedListener {
        void onKeyboardVisibilityChanged(boolean isVisible);
    }

    /* JADX INFO: renamed from: lambda$new$0$com-disney-wdpro-support-util-KeyboardUtil, reason: not valid java name */
    /* synthetic */ void m133lambda$new$0$comdisneywdprosupportutilKeyboardUtil() {
        if (this.decorView == null || this.contentView == null) {
            return;
        }
        Rect rect = new Rect();
        this.decorView.getWindowVisibleDisplayFrame(rect);
        int i = this.decorView.getContext().getResources().getDisplayMetrics().heightPixels - rect.bottom;
        if (i > 0) {
            if (this.contentView.getPaddingBottom() != i) {
                this.contentView.setPadding(0, 0, 0, 1);
                setContainerViewVisibility(8);
                notifyListener(true);
                return;
            }
            return;
        }
        if (this.contentView.getPaddingBottom() != 0) {
            this.contentView.setPadding(0, 0, 0, 0);
            setContainerViewVisibility(0);
            notifyListener(false);
        }
    }

    public KeyboardUtil(Activity activity, OnKeyboardVisibilityChangedListener listener) {
        this(activity, null, listener);
    }

    public KeyboardUtil(Activity activity, View containerView, OnKeyboardVisibilityChangedListener listener) {
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.util.KeyboardUtil$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.m133lambda$new$0$comdisneywdprosupportutilKeyboardUtil();
            }
        };
        View decorView = activity.getWindow().getDecorView();
        this.decorView = decorView;
        this.contentView = decorView.getRootView();
        this.containerView = containerView;
        this.listener = listener;
    }

    public void register() {
        this.decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    public void unregister() {
        this.decorView.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    private void notifyListener(boolean isVisible) {
        OnKeyboardVisibilityChangedListener onKeyboardVisibilityChangedListener = this.listener;
        if (onKeyboardVisibilityChangedListener != null) {
            onKeyboardVisibilityChangedListener.onKeyboardVisibilityChanged(isVisible);
        }
    }

    private void setContainerViewVisibility(int visibility) {
        View view = this.containerView;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public static void hideKeyboard(Activity activity) {
        if (activity.getCurrentFocus() != null) {
            hideKeyboard(activity.getCurrentFocus());
        }
    }

    public static void hideKeyboard(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void showKeyboard(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
    }

    public static void setSoftInputStateHidden(Window window) {
        if (window != null) {
            window.setSoftInputMode(2);
        }
    }
}
