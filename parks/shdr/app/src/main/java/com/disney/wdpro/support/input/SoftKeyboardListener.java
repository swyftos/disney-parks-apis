package com.disney.wdpro.support.input;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SoftKeyboardListener {
    private OnSoftKeyboardChangeListener onSoftKeyboardChangeListener;
    private View rootView;
    private int rootViewVisibleHeight;

    public enum KeyboardStatus {
        OPEN,
        CLOSE
    }

    public interface OnSoftKeyboardChangeListener {
        void keyboardStatusChanged(KeyboardStatus keyboardStatus);
    }

    public SoftKeyboardListener(final Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        this.rootView = decorView;
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.support.input.SoftKeyboardListener.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                SoftKeyboardListener.this.rootView.getWindowVisibleDisplayFrame(rect);
                int iHeight = rect.height();
                if (SoftKeyboardListener.this.rootViewVisibleHeight == 0) {
                    SoftKeyboardListener.this.rootViewVisibleHeight = iHeight;
                    return;
                }
                if (SoftKeyboardListener.this.rootViewVisibleHeight == iHeight) {
                    return;
                }
                int dimension = (int) activity.getResources().getDimension(R.dimen.input_method_minimum_height);
                if (SoftKeyboardListener.this.rootViewVisibleHeight - iHeight > dimension) {
                    if (SoftKeyboardListener.this.onSoftKeyboardChangeListener != null) {
                        SoftKeyboardListener.this.onSoftKeyboardChangeListener.keyboardStatusChanged(KeyboardStatus.OPEN);
                    }
                    SoftKeyboardListener.this.rootViewVisibleHeight = iHeight;
                } else if (iHeight - SoftKeyboardListener.this.rootViewVisibleHeight > dimension) {
                    if (SoftKeyboardListener.this.onSoftKeyboardChangeListener != null) {
                        SoftKeyboardListener.this.onSoftKeyboardChangeListener.keyboardStatusChanged(KeyboardStatus.CLOSE);
                    }
                    SoftKeyboardListener.this.rootViewVisibleHeight = iHeight;
                }
            }
        });
    }

    public static void setListener(Activity activity, OnSoftKeyboardChangeListener onSoftKeyboardChangeListener) {
        new SoftKeyboardListener(activity).setOnSoftKeyboardChangeListener(onSoftKeyboardChangeListener);
    }

    private void setOnSoftKeyboardChangeListener(OnSoftKeyboardChangeListener onSoftKeyboardChangeListener) {
        this.onSoftKeyboardChangeListener = onSoftKeyboardChangeListener;
    }
}
