package com.urbanairship.android.layout.widget;

import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public abstract class CheckableViewAdapter<V extends View> {
    protected final V view;

    public interface OnCheckedChangeListener {
        void onCheckedChange(View view, boolean z);
    }

    public abstract boolean isChecked();

    public abstract void setChecked(boolean z);

    public abstract void setEnabled(boolean z);

    public abstract void setOnCheckedChangeListener(@Nullable OnCheckedChangeListener onCheckedChangeListener);

    /* JADX WARN: Multi-variable type inference failed */
    private CheckableViewAdapter(View view) {
        this.view = view;
    }

    public void setContentDescription(@NonNull String str) {
        this.view.setContentDescription(str);
    }

    public void setId(@IdRes int i) {
        this.view.setId(i);
    }

    public static class Checkbox extends CheckableViewAdapter<ShapeButton> {
        /* JADX WARN: Multi-variable type inference failed */
        public Checkbox(@NonNull ShapeButton shapeButton) {
            super(shapeButton);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setOnCheckedChangeListener(@Nullable final OnCheckedChangeListener onCheckedChangeListener) {
            ((ShapeButton) this.view).setOnCheckedChangeListener(onCheckedChangeListener != null ? new ShapeButton.OnCheckedChangeListener() { // from class: com.urbanairship.android.layout.widget.CheckableViewAdapter$Checkbox$$ExternalSyntheticLambda0
                @Override // com.urbanairship.android.layout.widget.ShapeButton.OnCheckedChangeListener
                public final void onCheckedChanged(View view, boolean z) {
                    onCheckedChangeListener.onCheckedChange(view, z);
                }
            } : null);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setChecked(boolean z) {
            ((ShapeButton) this.view).setChecked(z);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setEnabled(boolean z) {
            ((ShapeButton) ((V) this.view)).setEnabled(z);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public boolean isChecked() {
            return ((ShapeButton) this.view).isChecked();
        }
    }

    public static class Switch extends CheckableViewAdapter<SwitchCompat> {
        public Switch(@NonNull SwitchCompat switchCompat) {
            super(switchCompat);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setOnCheckedChangeListener(@Nullable final OnCheckedChangeListener onCheckedChangeListener) {
            this.view.setOnCheckedChangeListener(onCheckedChangeListener != null ? new CompoundButton.OnCheckedChangeListener() { // from class: com.urbanairship.android.layout.widget.CheckableViewAdapter$Switch$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    onCheckedChangeListener.onCheckedChange(compoundButton, z);
                }
            } : null);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setChecked(boolean z) {
            this.view.setChecked(z);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public void setEnabled(boolean z) {
            this.view.setEnabled(z);
        }

        @Override // com.urbanairship.android.layout.widget.CheckableViewAdapter
        public boolean isChecked() {
            return this.view.isChecked();
        }
    }
}
