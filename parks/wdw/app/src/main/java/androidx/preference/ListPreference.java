package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;

/* JADX INFO: loaded from: classes13.dex */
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
            return TextUtils.isEmpty(listPreference.Y0()) ? listPreference.j().getString(q.not_set) : listPreference.Y0();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.ListPreference, i, i2);
        this.a = l4.l.o(typedArrayObtainStyledAttributes, s.ListPreference_entries, s.ListPreference_android_entries);
        this.b = l4.l.o(typedArrayObtainStyledAttributes, s.ListPreference_entryValues, s.ListPreference_android_entryValues);
        int i3 = s.ListPreference_useSimpleSummaryProvider;
        if (l4.l.b(typedArrayObtainStyledAttributes, i3, i3, false)) {
            B0(a.b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s.Preference, i, i2);
        this.d = l4.l.m(typedArrayObtainStyledAttributes2, s.Preference_summary, s.Preference_android_summary);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private int b1() {
        return W0(this.c);
    }

    @Override // androidx.preference.Preference
    public void A0(CharSequence charSequence) {
        super.A0(charSequence);
        if (charSequence == null) {
            this.d = null;
        } else {
            this.d = charSequence.toString();
        }
    }

    @Override // androidx.preference.Preference
    public CharSequence C() {
        if (D() != null) {
            return D().a(this);
        }
        CharSequence charSequenceY0 = Y0();
        CharSequence charSequenceC = super.C();
        String str = this.d;
        if (str != null) {
            if (charSequenceY0 == null) {
                charSequenceY0 = ResidentOffersDataFactory.EMPTY_STRING;
            }
            String str2 = String.format(str, charSequenceY0);
            if (!TextUtils.equals(str2, charSequenceC)) {
                return str2;
            }
        }
        return charSequenceC;
    }

    @Override // androidx.preference.Preference
    protected Object W(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public int W0(String str) {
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

    public CharSequence[] X0() {
        return this.a;
    }

    public CharSequence Y0() {
        CharSequence[] charSequenceArr;
        int iB1 = b1();
        if (iB1 < 0 || (charSequenceArr = this.a) == null) {
            return null;
        }
        return charSequenceArr[iB1];
    }

    @Override // androidx.preference.Preference
    protected void Z(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.Z(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.Z(savedState.getSuperState());
        e1(savedState.a);
    }

    public CharSequence[] Z0() {
        return this.b;
    }

    @Override // androidx.preference.Preference
    protected Parcelable a0() {
        Parcelable parcelableA0 = super.a0();
        if (J()) {
            return parcelableA0;
        }
        SavedState savedState = new SavedState(parcelableA0);
        savedState.a = a1();
        return savedState;
    }

    public String a1() {
        return this.c;
    }

    @Override // androidx.preference.Preference
    protected void b0(Object obj) {
        e1(x((String) obj));
    }

    public void c1(CharSequence[] charSequenceArr) {
        this.a = charSequenceArr;
    }

    public void d1(CharSequence[] charSequenceArr) {
        this.b = charSequenceArr;
    }

    public void e1(String str) {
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

    public void f1(int i) {
        CharSequence[] charSequenceArr = this.b;
        if (charSequenceArr != null) {
            e1(charSequenceArr[i].toString());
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
        this(context, attributeSet, l4.l.a(context, m.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}
