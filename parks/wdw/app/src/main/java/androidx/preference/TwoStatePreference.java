package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes13.dex */
public abstract class TwoStatePreference extends Preference {
    protected boolean a;
    private CharSequence b;
    private CharSequence c;
    private boolean d;
    private boolean e;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.preference.Preference
    public boolean F0() {
        boolean z;
        if (this.e) {
            z = this.a;
        } else {
            z = !this.a;
        }
        return z || super.F0();
    }

    public boolean K0() {
        return this.a;
    }

    public void L0(boolean z) {
        boolean z2 = this.a != z;
        if (z2 || !this.d) {
            this.a = z;
            this.d = true;
            f0(z);
            if (z2) {
                N(F0());
                M();
            }
        }
    }

    public void M0(boolean z) {
        this.e = z;
    }

    public void N0(CharSequence charSequence) {
        this.c = charSequence;
        if (K0()) {
            return;
        }
        M();
    }

    public void O0(CharSequence charSequence) {
        this.b = charSequence;
        if (K0()) {
            M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    protected void P0(View view) {
        boolean z;
        int i;
        CharSequence charSequenceC;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.a || TextUtils.isEmpty(this.b)) {
                if (this.a || TextUtils.isEmpty(this.c)) {
                    z = true;
                } else {
                    textView.setText(this.c);
                }
                if (z) {
                    charSequenceC = C();
                    if (!TextUtils.isEmpty(charSequenceC)) {
                        textView.setText(charSequenceC);
                        z = false;
                    }
                }
                i = z ? 8 : 0;
                if (i != textView.getVisibility()) {
                    textView.setVisibility(i);
                }
            }
            textView.setText(this.b);
            z = false;
            if (z) {
                charSequenceC = C();
                if (!TextUtils.isEmpty(charSequenceC)) {
                    textView.setText(charSequenceC);
                    z = false;
                }
            }
            if (z) {
            }
            if (i != textView.getVisibility()) {
                textView.setVisibility(i);
            }
        }
    }

    protected void Q0(l lVar) {
        P0(lVar.c(R.id.summary));
    }

    @Override // androidx.preference.Preference
    protected void T() {
        super.T();
        boolean z = !K0();
        if (c(Boolean.valueOf(z))) {
            L0(z);
        }
    }

    @Override // androidx.preference.Preference
    protected Object W(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    protected void Z(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.Z(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.Z(savedState.getSuperState());
        L0(savedState.a);
    }

    @Override // androidx.preference.Preference
    protected Parcelable a0() {
        Parcelable parcelableA0 = super.a0();
        if (J()) {
            return parcelableA0;
        }
        SavedState savedState = new SavedState(parcelableA0);
        savedState.a = K0();
        return savedState;
    }

    @Override // androidx.preference.Preference
    protected void b0(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        L0(v(((Boolean) obj).booleanValue()));
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
