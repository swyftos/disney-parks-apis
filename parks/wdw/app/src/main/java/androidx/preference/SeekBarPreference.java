package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes13.dex */
public class SeekBarPreference extends Preference {
    int a;
    int b;
    private int c;
    private int d;
    boolean e;
    SeekBar f;
    private TextView g;
    boolean h;
    private boolean i;
    boolean j;
    private final SeekBar.OnSeekBarChangeListener k;
    private final View.OnKeyListener l;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.j || !seekBarPreference.e) {
                    seekBarPreference.O0(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.P0(i + seekBarPreference2.b);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.e = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.e = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.b != seekBarPreference.a) {
                seekBarPreference.O0(seekBar);
            }
        }
    }

    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SeekBar seekBar;
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.h && (i == 21 || i == 22)) || i == 23 || i == 66 || (seekBar = seekBarPreference.f) == null) {
                return false;
            }
            return seekBar.onKeyDown(i, keyEvent);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.k = new a();
        this.l = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.SeekBarPreference, i, i2);
        this.b = typedArrayObtainStyledAttributes.getInt(s.SeekBarPreference_min, 0);
        K0(typedArrayObtainStyledAttributes.getInt(s.SeekBarPreference_android_max, 100));
        L0(typedArrayObtainStyledAttributes.getInt(s.SeekBarPreference_seekBarIncrement, 0));
        this.h = typedArrayObtainStyledAttributes.getBoolean(s.SeekBarPreference_adjustable, true);
        this.i = typedArrayObtainStyledAttributes.getBoolean(s.SeekBarPreference_showSeekBarValue, false);
        this.j = typedArrayObtainStyledAttributes.getBoolean(s.SeekBarPreference_updatesContinuously, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void N0(int i, boolean z) {
        int i2 = this.b;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.c;
        if (i > i3) {
            i = i3;
        }
        if (i != this.a) {
            this.a = i;
            P0(i);
            g0(i);
            if (z) {
                M();
            }
        }
    }

    public final void K0(int i) {
        int i2 = this.b;
        if (i < i2) {
            i = i2;
        }
        if (i != this.c) {
            this.c = i;
            M();
        }
    }

    public final void L0(int i) {
        if (i != this.d) {
            this.d = Math.min(this.c - this.b, Math.abs(i));
            M();
        }
    }

    public void M0(int i) {
        N0(i, true);
    }

    void O0(SeekBar seekBar) {
        int progress = this.b + seekBar.getProgress();
        if (progress != this.a) {
            if (c(Integer.valueOf(progress))) {
                N0(progress, false);
            } else {
                seekBar.setProgress(this.a - this.b);
                P0(this.a);
            }
        }
    }

    void P0(int i) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }

    @Override // androidx.preference.Preference
    public void S(l lVar) {
        super.S(lVar);
        lVar.itemView.setOnKeyListener(this.l);
        this.f = (SeekBar) lVar.c(o.seekbar);
        TextView textView = (TextView) lVar.c(o.seekbar_value);
        this.g = textView;
        if (this.i) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.g = null;
        }
        SeekBar seekBar = this.f;
        if (seekBar == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.k);
        this.f.setMax(this.c - this.b);
        int i = this.d;
        if (i != 0) {
            this.f.setKeyProgressIncrement(i);
        } else {
            this.d = this.f.getKeyProgressIncrement();
        }
        this.f.setProgress(this.a - this.b);
        P0(this.a);
        this.f.setEnabled(I());
    }

    @Override // androidx.preference.Preference
    protected Object W(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    protected void Z(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.Z(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.Z(savedState.getSuperState());
        this.a = savedState.a;
        this.b = savedState.b;
        this.c = savedState.c;
        M();
    }

    @Override // androidx.preference.Preference
    protected Parcelable a0() {
        Parcelable parcelableA0 = super.a0();
        if (J()) {
            return parcelableA0;
        }
        SavedState savedState = new SavedState(parcelableA0);
        savedState.a = this.a;
        savedState.b = this.b;
        savedState.c = this.c;
        return savedState;
    }

    @Override // androidx.preference.Preference
    protected void b0(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        M0(w(((Integer) obj).intValue()));
    }

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int a;
        int b;
        int c;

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
            this.b = parcel.readInt();
            this.c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.seekBarPreferenceStyle);
    }
}
