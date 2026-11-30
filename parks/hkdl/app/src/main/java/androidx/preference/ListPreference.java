package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class ListPreference extends DialogPreference {
    private CharSequence[] a;
    private CharSequence[] b;
    private String c;
    private String d;
    private boolean e;

    public static final class a implements Preference.f<ListPreference> {
        private static a a;

        private a() {
        }

        public static a b() {
            if (a == null) {
                a = new a();
            }
            return a;
        }

        @Override // androidx.preference.Preference.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence a(ListPreference listPreference) {
            return TextUtils.isEmpty(listPreference.W0()) ? listPreference.l().getString(q.c) : listPreference.W0();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.y, i, i2);
        this.a = h4.l.o(typedArrayObtainStyledAttributes, s.B, s.z);
        this.b = h4.l.o(typedArrayObtainStyledAttributes, s.C, s.A);
        int i3 = s.D;
        if (h4.l.b(typedArrayObtainStyledAttributes, i3, i3, false)) {
            z0(a.b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s.J, i, i2);
        this.d = h4.l.m(typedArrayObtainStyledAttributes2, s.r0, s.R);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private int Z0() {
        return U0(this.c);
    }

    @Override // androidx.preference.Preference
    public CharSequence C() {
        if (D() != null) {
            return D().a(this);
        }
        CharSequence charSequenceW0 = W0();
        CharSequence charSequenceC = super.C();
        String str = this.d;
        if (str != null) {
            if (charSequenceW0 == null) {
                charSequenceW0 = "";
            }
            String str2 = String.format(str, charSequenceW0);
            if (!TextUtils.equals(str2, charSequenceC)) {
                return str2;
            }
        }
        return charSequenceC;
    }

    public int U0(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.b) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.b[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] V0() {
        return this.a;
    }

    @Override // androidx.preference.Preference
    protected Object W(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public CharSequence W0() {
        CharSequence[] charSequenceArr;
        int iZ0 = Z0();
        if (iZ0 < 0 || (charSequenceArr = this.a) == null) {
            return null;
        }
        return charSequenceArr[iZ0];
    }

    public CharSequence[] X0() {
        return this.b;
    }

    public String Y0() {
        return this.c;
    }

    @Override // androidx.preference.Preference
    protected void Z(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.Z(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.Z(savedState.getSuperState());
        c1(savedState.a);
    }

    @Override // androidx.preference.Preference
    protected Parcelable a0() {
        Parcelable parcelableA0 = super.a0();
        if (J()) {
            return parcelableA0;
        }
        SavedState savedState = new SavedState(parcelableA0);
        savedState.a = Y0();
        return savedState;
    }

    public void a1(CharSequence[] charSequenceArr) {
        this.a = charSequenceArr;
    }

    @Override // androidx.preference.Preference
    protected void b0(Object obj) {
        c1(x((String) obj));
    }

    public void b1(CharSequence[] charSequenceArr) {
        this.b = charSequenceArr;
    }

    public void c1(String str) {
        boolean zEquals = TextUtils.equals(this.c, str);
        if (zEquals && this.e) {
            return;
        }
        this.c = str;
        this.e = true;
        h0(str);
        if (zEquals) {
            return;
        }
        M();
    }

    public void d1(int i) {
        CharSequence[] charSequenceArr = this.b;
        if (charSequenceArr != null) {
            c1(charSequenceArr[i].toString());
        }
    }

    @Override // androidx.preference.Preference
    public void y0(CharSequence charSequence) {
        super.y0(charSequence);
        if (charSequence == null) {
            this.d = null;
        } else {
            this.d = charSequence.toString();
        }
    }

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String a;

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
            this.a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h4.l.a(context, m.b, R.attr.dialogPreferenceStyle));
    }
}
