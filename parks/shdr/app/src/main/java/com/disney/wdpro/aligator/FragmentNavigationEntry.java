package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FragmentNavigationEntry extends NavigationEntry {
    public static final Parcelable.Creator<FragmentNavigationEntry> CREATOR = new Parcelable.Creator() { // from class: com.disney.wdpro.aligator.FragmentNavigationEntry.1
        @Override // android.os.Parcelable.Creator
        public FragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new FragmentNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FragmentNavigationEntry[] newArray(int i) {
            return new FragmentNavigationEntry[i];
        }
    };
    private boolean clearHistory;
    private Integer containerId;
    private final boolean noPush;
    private final boolean subFlow;
    private final String tag;

    public static class Builder extends NavigationEntry.Builder {
        private boolean clearHistory;
        private Integer containerId;
        private boolean noPush;
        private boolean subFlow;
        private String tag;

        public Builder(Fragment fragment) {
            this(null, fragment);
        }

        public Builder(Navigator navigator, Fragment fragment) {
            super(navigator, fragment);
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public FragmentNavigationEntry build() {
            return new FragmentNavigationEntry(this);
        }

        public Builder noPush() {
            this.noPush = true;
            return this;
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

    FragmentNavigationEntry(Parcel parcel) {
        super(parcel, restoreFragment(parcel));
        this.tag = (String) parcel.readValue(null);
        this.subFlow = ((Boolean) parcel.readValue(null)).booleanValue();
        this.noPush = ((Boolean) parcel.readValue(null)).booleanValue();
        this.clearHistory = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    FragmentNavigationEntry(Builder builder) {
        super(builder);
        this.tag = builder.tag;
        this.subFlow = builder.subFlow;
        this.noPush = builder.noPush;
        this.clearHistory = builder.clearHistory;
        this.containerId = builder.containerId;
    }

    private static Fragment restoreFragment(Parcel parcel) {
        try {
            Fragment fragment = (Fragment) ((Class) parcel.readValue(null)).newInstance();
            try {
                fragment.setArguments((Bundle) parcel.readValue(null));
                return fragment;
            } catch (IllegalAccessException | InstantiationException unused) {
                return fragment;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
            return null;
        }
    }

    private void storeFragment(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    public Integer getContainerId() {
        return this.containerId;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class getInternalTargetClass() {
        return ((Fragment) getTarget()).getClass();
    }

    public String getTag() {
        String str = this.tag;
        return str == null ? ((Fragment) getTarget()).getClass().getSimpleName() : str;
    }

    public boolean isClearHistory() {
        return this.clearHistory;
    }

    public boolean isNoPush() {
        return this.noPush;
    }

    public boolean isSubFlow() {
        return this.subFlow;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        storeFragment((Fragment) getTarget(), parcel);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.tag);
        parcel.writeValue(Boolean.valueOf(this.subFlow));
        parcel.writeValue(Boolean.valueOf(this.noPush));
        parcel.writeValue(Boolean.valueOf(this.clearHistory));
    }
}
