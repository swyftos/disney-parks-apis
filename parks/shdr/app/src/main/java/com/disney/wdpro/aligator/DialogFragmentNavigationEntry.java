package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DialogFragmentNavigationEntry extends NavigationEntry {
    public static final Parcelable.Creator<DialogFragmentNavigationEntry> CREATOR = new Parcelable.Creator() { // from class: com.disney.wdpro.aligator.DialogFragmentNavigationEntry.1
        @Override // android.os.Parcelable.Creator
        public DialogFragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new DialogFragmentNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DialogFragmentNavigationEntry[] newArray(int i) {
            return new DialogFragmentNavigationEntry[i];
        }
    };
    private String tag;

    public static class Builder extends NavigationEntry.Builder {
        private String tag;

        public Builder(DialogFragment dialogFragment) {
            this(null, dialogFragment);
        }

        protected Builder(Navigator navigator, DialogFragment dialogFragment) {
            super(navigator, dialogFragment);
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public DialogFragmentNavigationEntry build() {
            return new DialogFragmentNavigationEntry(this);
        }

        public String getTag() {
            return this.tag;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public Builder withTag(String str) {
            this.tag = str;
            return this;
        }
    }

    DialogFragmentNavigationEntry(Parcel parcel) {
        super(parcel, restoreFragment(parcel));
        this.tag = (String) parcel.readValue(null);
    }

    DialogFragmentNavigationEntry(Builder builder) {
        super(builder);
        this.tag = builder.getTag();
    }

    private static DialogFragment restoreFragment(Parcel parcel) {
        try {
            DialogFragment dialogFragment = (DialogFragment) ((Class) parcel.readValue(null)).newInstance();
            try {
                dialogFragment.setArguments((Bundle) parcel.readValue(null));
                return dialogFragment;
            } catch (IllegalAccessException | InstantiationException unused) {
                return dialogFragment;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
            return null;
        }
    }

    private void storeFragment(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class getInternalTargetClass() {
        return ((DialogFragment) getTarget()).getClass();
    }

    protected String getTag() {
        return this.tag;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        storeFragment((Fragment) getTarget(), parcel);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.tag);
    }
}
