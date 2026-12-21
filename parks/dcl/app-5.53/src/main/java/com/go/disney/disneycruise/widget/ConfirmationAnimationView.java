package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ConfirmationAnimationView extends ConstraintLayout {
    private TextView descriptionTextView;
    private TextView titleTextView;

    public ConfirmationAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConfirmationAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_confirmation_animation, this);
        this.titleTextView = (TextView) findViewById(R$id.title_textView);
        this.descriptionTextView = (TextView) findViewById(R$id.description_textView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConfirmationAnimationView, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.ConfirmationAnimationView_titleText);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.ConfirmationAnimationView_descriptionText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ConfirmationAnimationView_titleTextAppearance, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ConfirmationAnimationView_descriptionTextAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        setTitleText(text);
        setDescriptionText(text2);
        setTitleTextAppearance(resourceId);
        setDescriptionTextAppearance(resourceId2);
    }

    public void setTitleText(CharSequence charSequence) {
        this.titleTextView.setText(charSequence);
    }

    public void setDescriptionText(CharSequence charSequence) {
        this.descriptionTextView.setText(charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitleTextAppearance(int i) {
        this.titleTextView.setTextAppearance(getContext(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDescriptionTextAppearance(int i) {
        this.descriptionTextView.setTextAppearance(getContext(), i);
    }
}
