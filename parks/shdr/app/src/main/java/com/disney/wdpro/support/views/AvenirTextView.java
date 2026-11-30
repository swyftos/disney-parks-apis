package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.support.R;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AvenirTextView extends AppCompatTextView {
    private static final int SHADOWS_HEIGHT = 1;
    private List<String> fontList;
    private boolean removePaddingFont;

    public enum FontStyle {
        ROMAN,
        HEAVY
    }

    public AvenirTextView(Context context) {
        super(context);
        initAvenir(context);
    }

    public AvenirTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initAvenirCustom(context, attributeSet);
    }

    public AvenirTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initAvenirCustom(context, attributeSet);
    }

    private void initAvenir(Context context) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        this.fontList = arrayListNewArrayList;
        arrayListNewArrayList.addAll(Arrays.asList(context.getResources().getStringArray(R.array.font_name)));
    }

    private void initAvenir(Context context, int i) {
        initAvenir(context);
        if (isInEditMode()) {
            return;
        }
        Typeface typefaceCreateFromAsset = Typeface.DEFAULT;
        if (this.fontList.size() > 0) {
            typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), this.fontList.get(i));
        } else if (i == 1) {
            typefaceCreateFromAsset = Typeface.DEFAULT_BOLD;
        }
        setTypeface(typefaceCreateFromAsset);
    }

    private void initAvenirCustom(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AvenirTextView, 0, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.AvenirTextView_avenir_type, 0);
        this.removePaddingFont = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AvenirTextView_remove_padding_font, false);
        initAvenir(context, integer);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.removePaddingFont) {
            canvas.translate(0.0f, (getHeight() - getBaseline()) - 1);
        }
        super.onDraw(canvas);
    }

    public void setFontStyle(FontStyle fontStyle) {
        initAvenir(getContext(), fontStyle.ordinal());
    }

    public void setRemovePaaddingFont(boolean z) {
        this.removePaddingFont = z;
    }
}
