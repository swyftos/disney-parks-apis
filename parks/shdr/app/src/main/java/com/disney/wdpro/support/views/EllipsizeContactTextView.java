package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class EllipsizeContactTextView extends AvenirTextView {
    private static final int DEFAULT_MAX_LINE = 1;
    private static final String ELLIPSIS = "…";
    private int endMaxLength;
    private boolean isGravityCenter;
    private int maxLines;
    private String originalText;

    public EllipsizeContactTextView(Context context) {
        this(context, null);
    }

    public EllipsizeContactTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EllipsizeContactTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxLines = 1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.EllipsizeContactTextView, 0, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.EllipsizeContactTextView_android_maxLines, 1);
        this.isGravityCenter = typedArrayObtainStyledAttributes.getBoolean(R.styleable.EllipsizeContactTextView_isGravityCenter, false);
        if (i2 != 1) {
            this.maxLines = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.EllipsizeContactTextView_endMaxLength, 0);
        if (i3 != 0) {
            this.endMaxLength = i3;
        }
        typedArrayObtainStyledAttributes.recycle();
        setMaxLines(i2);
        setGravity(this.isGravityCenter ? 17 : 3);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Layout layout = getLayout();
        if (layout != null) {
            if (layout.getLineCount() <= this.maxLines) {
                setText(this.originalText);
                return;
            }
            String string = getText().toString();
            String strSubstring = string.substring(0, string.length() - this.endMaxLength);
            String strSubstring2 = string.substring(strSubstring.length(), string.length());
            if (TextUtils.isEmpty(strSubstring) || strSubstring.length() <= 1) {
                return;
            }
            setText((strSubstring.substring(0, strSubstring.length() - 2) + ELLIPSIS) + strSubstring2);
            measure(i, i2);
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.originalText = String.valueOf(charSequence);
    }
}
