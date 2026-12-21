package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$style;
import com.disney.wdpro.support.R$styleable;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Loader extends RelativeLayout {
    private boolean customLayoutParams;
    private final int distanceToBottom;
    private final int loaderImageMarginTopText;
    private final int loaderMessageFont;
    private final int loaderMessageStyle;
    private final int loaderSize;
    private String message;
    private final ProgressWheel spinnerImageView;
    private TextView textView;
    private ImageView warningImageView;

    public Loader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.customLayoutParams = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R$styleable.Loader, 0, 0);
        this.message = typedArrayObtainStyledAttributes.getString(R$styleable.Loader_loader_message);
        this.loaderMessageStyle = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Loader_loader_message_style, R$style.TWDCFont_Light_B2_D);
        this.loaderMessageFont = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Loader_loader_message_font, R$font.twdc_font_light);
        this.distanceToBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Loader_distance_to_bottom, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.Loader_progress_wheel_background, -1);
        this.loaderImageMarginTopText = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Loader_loader_image_margin_top, getResources().getDimensionPixelSize(R$dimen.loader_image_margin_top));
        this.loaderSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Loader_progress_wheel_size, getResources().getDimensionPixelSize(R$dimen.loader_width));
        ProgressWheel progressWheel = new ProgressWheel(context, attrs);
        this.spinnerImageView = progressWheel;
        if (color != -1) {
            progressWheel.setBackgroundColor(color);
        }
        if (!isInEditMode()) {
            initializeCustomPadding(typedArrayObtainStyledAttributes);
            initialize();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initializeCustomPadding(TypedArray attributes) {
        if (attributes == null) {
            return;
        }
        if (attributes.hasValue(R$styleable.Loader_padding)) {
            int[] iArr = new int[4];
            int dimensionPixelSize = attributes.getDimensionPixelSize(R$styleable.Loader_padding, 0);
            for (int i = 0; i < 4; i++) {
                iArr[i] = dimensionPixelSize;
            }
            initializeCustomPadding(iArr);
            return;
        }
        boolean zHasValue = attributes.hasValue(R$styleable.Loader_padding_left);
        boolean zHasValue2 = attributes.hasValue(R$styleable.Loader_padding_top);
        boolean zHasValue3 = attributes.hasValue(R$styleable.Loader_padding_right);
        boolean zHasValue4 = attributes.hasValue(R$styleable.Loader_padding_bottom);
        if (zHasValue || zHasValue2 || zHasValue3 || zHasValue4) {
            initializeCustomPadding(new int[]{attributes.getDimensionPixelSize(R$styleable.Loader_padding_left, 0), attributes.getDimensionPixelSize(R$styleable.Loader_padding_top, 0), attributes.getDimensionPixelSize(R$styleable.Loader_padding_right, 0), attributes.getDimensionPixelSize(R$styleable.Loader_padding_bottom, 0)});
        }
    }

    private void initializeCustomPadding(int[] paddingValues) {
        setPadding(paddingValues[0], paddingValues[1], paddingValues[2], paddingValues[3]);
        this.customLayoutParams = true;
    }

    private void initialize() {
        if (!this.customLayoutParams) {
            setPadding(0, getResources().getDimensionPixelSize(R$dimen.loader_padding_top), 0, 0);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.textView = new TextView(getContext());
        layoutParams.addRule(14);
        ViewUtil.setIdToView(this.textView);
        this.textView.setTextAppearance(this.loaderMessageStyle);
        this.textView.setTypeface(DisneyFonts.getTypeface(getContext(), this.loaderMessageFont));
        this.textView.setGravity(17);
        this.textView.setLayoutParams(layoutParams);
        String str = this.message;
        if (str != null) {
            this.textView.setText(GlueTextUtilKt.asGlueText(str));
        }
        int i = this.loaderSize;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i);
        if (this.message != null) {
            layoutParams2.setMargins(0, this.loaderImageMarginTopText, 0, 0);
        }
        layoutParams2.addRule(13);
        layoutParams2.addRule(3, this.textView.getId());
        this.spinnerImageView.setLayoutParams(layoutParams2);
        ViewUtil.setIdToView(this.spinnerImageView);
        ImageView imageView = new ImageView(getContext());
        this.warningImageView = imageView;
        imageView.setLayoutParams(layoutParams2);
        this.warningImageView.setVisibility(8);
        this.warningImageView.setImageResource(R$drawable.ic_alert_gray_big);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(0, this.distanceToBottom);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.spinnerImageView.getId());
        View view = new View(getContext());
        view.setLayoutParams(layoutParams3);
        addView(this.textView);
        addView(this.spinnerImageView);
        addView(this.warningImageView);
        addView(view);
    }

    @Override // android.view.View
    public float getPivotX() {
        return this.spinnerImageView.getPivotX();
    }

    @Override // android.view.View
    public float getPivotY() {
        return this.spinnerImageView.getPivotY();
    }

    public void setMessage(String title) {
        if (title != null) {
            this.textView.setText(title);
            ((RelativeLayout.LayoutParams) this.spinnerImageView.getLayoutParams()).setMargins(0, this.loaderImageMarginTopText, 0, 0);
            this.spinnerImageView.invalidate();
            this.textView.invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.spinnerImageView.setVisibility(visibility);
        this.textView.setVisibility(visibility);
    }
}
