package com.sticky.emokeyboard;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class KeyboardViewSavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<KeyboardViewSavedState> CREATOR = new Parcelable.Creator<KeyboardViewSavedState>() { // from class: com.sticky.emokeyboard.KeyboardViewSavedState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeyboardViewSavedState createFromParcel(Parcel parcel) {
            return new KeyboardViewSavedState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeyboardViewSavedState[] newArray(int i) {
            return new KeyboardViewSavedState[i];
        }
    };
    private int mCurrentStateIndex;

    public KeyboardViewSavedState(Parcelable parcelable) {
        super(parcelable);
    }

    private KeyboardViewSavedState(Parcel parcel) {
        super(parcel);
        this.mCurrentStateIndex = parcel.readInt();
    }

    public void setCurrentStateIndex(Integer num) {
        this.mCurrentStateIndex = num == null ? -1 : num.intValue();
    }

    public Integer getCurrentStateIndex() {
        int i = this.mCurrentStateIndex;
        if (i == -1) {
            return null;
        }
        return Integer.valueOf(i);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        try {
            parcel.writeInt(this.mCurrentStateIndex);
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception writeToParcel " + e.getMessage(), e);
        }
    }
}
