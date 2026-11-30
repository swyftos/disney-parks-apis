package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CustomToggleButton extends LinearLayout {
    private CustomToggleButtonActions customToggleButtonActionsListener;
    private TextView headerTextView;
    private TextView subHeaderTextView;
    private RadioButton toggleButtonLeft;
    private RadioButton toggleButtonRight;

    public interface CustomToggleButtonActions {
        void onToggleButtonLeftSelected();

        void onToggleButtonRightSelected();
    }

    public CustomToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_custom_toggle_button, (ViewGroup) this, true);
        this.toggleButtonLeft = (RadioButton) viewInflate.findViewById(R.id.toggle_button_left);
        this.toggleButtonRight = (RadioButton) viewInflate.findViewById(R.id.toggle_button_right);
        this.headerTextView = (TextView) viewInflate.findViewById(R.id.toggle_header);
        this.subHeaderTextView = (TextView) viewInflate.findViewById(R.id.toggle_subheader);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CustomToggleButton, 0, 0);
        try {
            this.headerTextView.setText(typedArrayObtainStyledAttributes.getString(R.styleable.CustomToggleButton_headerText));
            this.subHeaderTextView.setText(typedArrayObtainStyledAttributes.getString(R.styleable.CustomToggleButton_subheaderText));
            this.toggleButtonLeft.setText(typedArrayObtainStyledAttributes.getString(R.styleable.CustomToggleButton_leftButtonText));
            this.toggleButtonRight.setText(typedArrayObtainStyledAttributes.getString(R.styleable.CustomToggleButton_rightButtonText));
            if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomToggleButton_leftButtonSelected, false) && typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomToggleButton_rightButtonSelected, false)) {
                z = false;
            }
            s.e(z, "Only one button can be selected at the same time");
            this.toggleButtonLeft.setChecked(typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomToggleButton_leftButtonSelected, false));
            this.toggleButtonRight.setChecked(typedArrayObtainStyledAttributes.getBoolean(R.styleable.CustomToggleButton_rightButtonSelected, false));
            typedArrayObtainStyledAttributes.recycle();
            this.toggleButtonLeft.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.views.CustomToggleButton.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CustomToggleButton.this.toggleButtonLeft.setChecked(true);
                    CustomToggleButton.this.customToggleButtonActionsListener.onToggleButtonLeftSelected();
                }
            });
            this.toggleButtonRight.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.views.CustomToggleButton.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CustomToggleButton.this.toggleButtonRight.setChecked(true);
                    CustomToggleButton.this.customToggleButtonActionsListener.onToggleButtonRightSelected();
                }
            });
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public boolean isButtonLeftSelected() {
        return this.toggleButtonLeft.isChecked();
    }

    public void setCustomToggleButtonActionsListener(CustomToggleButtonActions customToggleButtonActions) {
        this.customToggleButtonActionsListener = customToggleButtonActions;
    }

    public void setHeaderText(int i) {
        this.headerTextView.setText(i);
    }

    public void setSubheaderText(int i) {
        this.subHeaderTextView.setText(i);
    }

    public void setToggleButtonLeftText(int i) {
        this.toggleButtonLeft.setText(i);
    }

    public void setToggleButtonRightText(int i) {
        this.toggleButtonRight.setText(i);
    }

    public void setHeaderText(CharSequence charSequence) {
        this.headerTextView.setText(charSequence);
    }

    public void setSubheaderText(CharSequence charSequence) {
        this.subHeaderTextView.setText(charSequence);
    }

    public void setToggleButtonLeftText(CharSequence charSequence) {
        this.toggleButtonLeft.setText(charSequence);
    }

    public void setToggleButtonRightText(CharSequence charSequence) {
        this.toggleButtonRight.setText(charSequence);
    }
}
