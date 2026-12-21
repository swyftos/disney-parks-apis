package com.go.disney.disneycruise.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ConfirmationView extends ConstraintLayout {
    private FrameLayout buttonContainer;
    private ConfirmationAnimationView confirmationAnimationView;
    private Button confirmationButton;

    public ConfirmationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConfirmationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R$layout.view_confirmation, this);
        this.confirmationAnimationView = (ConfirmationAnimationView) findViewById(R$id.confirmation_animation_view);
        this.buttonContainer = (FrameLayout) findViewById(R$id.button_container);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConfirmationView, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R$styleable.ConfirmationView_titleText);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(R$styleable.ConfirmationView_descriptionText);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(R$styleable.ConfirmationView_confirmationButtonText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ConfirmationView_titleTextAppearance, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ConfirmationView_descriptionTextAppearance, -1);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ConfirmationView_confirmationButtonStyle, 0);
        typedArrayObtainStyledAttributes.recycle();
        addConfirmationButton(resourceId3);
        setTitleText(text);
        setDescriptionText(text2);
        setConfirmationButtonText(text3);
        setTitleTextAppearance(resourceId);
        setDescriptionTextAppearance(resourceId2);
    }

    public void setTitleText(CharSequence charSequence) {
        this.confirmationAnimationView.setTitleText(charSequence);
    }

    public void setDescriptionText(CharSequence charSequence) {
        this.confirmationAnimationView.setDescriptionText(charSequence);
    }

    public void setConfirmationButtonText(CharSequence charSequence) {
        this.confirmationButton.setText(charSequence);
    }

    public void setTitleTextAppearance(int i) {
        this.confirmationAnimationView.setTitleTextAppearance(i);
    }

    public void setDescriptionTextAppearance(int i) {
        this.confirmationAnimationView.setDescriptionTextAppearance(i);
    }

    public void setConfirmationButtonClickListener(View.OnClickListener onClickListener) {
        this.confirmationButton.setOnClickListener(onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addConfirmationButton(int i) {
        this.confirmationButton = new Button(getContext(), null, 0, i);
        this.buttonContainer.addView(this.confirmationButton, new ConstraintLayout.LayoutParams(new ContextThemeWrapper(getContext(), i), (AttributeSet) null));
    }
}
