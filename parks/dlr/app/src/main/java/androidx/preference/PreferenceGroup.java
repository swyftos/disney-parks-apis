package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.collection.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class PreferenceGroup extends Preference {
    final l1<String, Long> a;
    private final Handler b;
    private final List<Preference> c;
    private boolean d;
    private int e;
    private boolean f;
    private int g;
    private final Runnable h;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.a.clear();
            }
        }
    }

    public interface b {
    }

    public interface c {
        int i(Preference preference);

        int s(String str);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new l1<>();
        this.b = new Handler(Looper.getMainLooper());
        this.d = true;
        this.e = 0;
        this.f = false;
        this.g = Preference.DEFAULT_ORDER;
        this.h = new a();
        this.c = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.A0, i, i2);
        int i3 = s.C0;
        this.d = l4.l.b(typedArrayObtainStyledAttributes, i3, i3, true);
        if (typedArrayObtainStyledAttributes.hasValue(s.B0)) {
            int i4 = s.B0;
            R0(l4.l.d(typedArrayObtainStyledAttributes, i4, i4, Preference.DEFAULT_ORDER));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void I0(Preference preference) {
        J0(preference);
    }

    public boolean J0(Preference preference) {
        long jF;
        if (this.c.contains(preference)) {
            return true;
        }
        if (preference.r() != null) {
            PreferenceGroup preferenceGroupU = this;
            while (preferenceGroupU.u() != null) {
                preferenceGroupU = preferenceGroupU.u();
            }
            preferenceGroupU.K0(preference.r());
        }
        if (preference.t() == Integer.MAX_VALUE) {
            if (this.d) {
                int i = this.e;
                this.e = i + 1;
                preference.x0(i);
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).S0(this.d);
            }
        }
        int iBinarySearch = Collections.binarySearch(this.c, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (iBinarySearch * (-1)) - 1;
        }
        if (!Q0(preference)) {
            return false;
        }
        synchronized (this) {
            this.c.add(iBinarySearch, preference);
        }
        j jVarA = A();
        String strR = preference.r();
        if (strR == null || !this.a.containsKey(strR)) {
            jF = jVarA.f();
        } else {
            jF = ((Long) this.a.get(strR)).longValue();
            this.a.remove(strR);
        }
        preference.R(jVarA, jF);
        preference.a(this);
        if (this.f) {
            preference.P();
        }
        O();
        return true;
    }

    public <T extends Preference> T K0(CharSequence charSequence) {
        T t;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(r(), charSequence)) {
            return this;
        }
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            PreferenceGroup preferenceGroup = (T) N0(i);
            if (TextUtils.equals(preferenceGroup.r(), charSequence)) {
                return preferenceGroup;
            }
            if ((preferenceGroup instanceof PreferenceGroup) && (t = (T) preferenceGroup.K0(charSequence)) != null) {
                return t;
            }
        }
        return null;
    }

    public int L0() {
        return this.g;
    }

    public b M0() {
        return null;
    }

    @Override // androidx.preference.Preference
    public void N(boolean z) {
        super.N(z);
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            N0(i).Y(this, z);
        }
    }

    public Preference N0(int i) {
        return this.c.get(i);
    }

    public int O0() {
        return this.c.size();
    }

    @Override // androidx.preference.Preference
    public void P() {
        super.P();
        this.f = true;
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            N0(i).P();
        }
    }

    protected boolean P0() {
        return true;
    }

    protected boolean Q0(Preference preference) {
        preference.Y(this, D0());
        return true;
    }

    public void R0(int i) {
        if (i != Integer.MAX_VALUE) {
            G();
        }
        this.g = i;
    }

    public void S0(boolean z) {
        this.d = z;
    }

    void T0() {
        synchronized (this) {
            Collections.sort(this.c);
        }
    }

    @Override // androidx.preference.Preference
    public void V() {
        super.V();
        this.f = false;
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            N0(i).V();
        }
    }

    @Override // androidx.preference.Preference
    protected void Z(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.Z(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.g = savedState.a;
        super.Z(savedState.getSuperState());
    }

    @Override // androidx.preference.Preference
    protected Parcelable a0() {
        return new SavedState(super.a0(), this.g);
    }

    @Override // androidx.preference.Preference
    protected void f(Bundle bundle) {
        super.f(bundle);
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            N0(i).f(bundle);
        }
    }

    @Override // androidx.preference.Preference
    protected void g(Bundle bundle) {
        super.g(bundle);
        int iO0 = O0();
        for (int i = 0; i < iO0; i++) {
            N0(i).g(bundle);
        }
    }

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int a;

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
            this.a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }

        SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
