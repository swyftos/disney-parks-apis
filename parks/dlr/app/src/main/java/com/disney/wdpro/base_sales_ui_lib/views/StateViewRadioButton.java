package com.disney.wdpro.base_sales_ui_lib.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.view.r0;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.support.accessibility.d;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class StateViewRadioButton extends AppCompatRadioButton {
    private int idTextAppearanceChecked;
    private int idTextAppearanceUnchecked;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.disney.wdpro.base_sales_ui_lib.views.StateViewRadioButton.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int idTextAppearanceChecked;
        int idTextAppearanceUnchecked;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.idTextAppearanceChecked);
            parcel.writeInt(this.idTextAppearanceUnchecked);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.idTextAppearanceChecked = parcel.readInt();
            this.idTextAppearanceUnchecked = parcel.readInt();
        }
    }

    public StateViewRadioButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void parseAttribs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.StateViewRadioButton, 0, 0);
        try {
            this.idTextAppearanceChecked = typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateViewRadioButton_checkedAppearance, 0);
            this.idTextAppearanceUnchecked = typedArrayObtainStyledAttributes.getResourceId(R.styleable.StateViewRadioButton_uncheckedAppearance, 0);
            setTextAppearance(context, isChecked() ? this.idTextAppearanceChecked : this.idTextAppearanceUnchecked);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharSequence getContentDescription() {
        d dVar = new d(getContext());
        dVar.m(getText().toString());
        dVar.m(getContext().getString(R.string.accessibility_button_suffix));
        return dVar.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super/*android.view.View*/.onRestoreInstanceState(savedState.getSuperState());
        this.idTextAppearanceUnchecked = savedState.idTextAppearanceUnchecked;
        this.idTextAppearanceChecked = savedState.idTextAppearanceChecked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super/*android.view.View*/.onSaveInstanceState());
        savedState.idTextAppearanceChecked = this.idTextAppearanceChecked;
        savedState.idTextAppearanceUnchecked = this.idTextAppearanceUnchecked;
        return savedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChecked(boolean z) {
        setTextAppearance(getContext(), z ? this.idTextAppearanceChecked : this.idTextAppearanceUnchecked);
        super/*android.widget.CompoundButton*/.setChecked(z);
    }

    public StateViewRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        parseAttribs(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StateViewRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        parseAttribs(context, attributeSet);
        r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.base_sales_ui_lib.views.StateViewRadioButton.1
            public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
                super.onInitializeAccessibilityNodeInfo(view, jVar);
                jVar.o0(false);
                jVar.V0(StateViewRadioButton.this.isChecked());
                jVar.q0("");
            }
        });
    }
}
