package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.dlog.DLog;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FragmentNavigationEntry extends NavigationEntry<Fragment> {
    public static final Parcelable.Creator<FragmentNavigationEntry> CREATOR = new Parcelable.Creator<FragmentNavigationEntry>() { // from class: com.disney.wdpro.aligator.FragmentNavigationEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new FragmentNavigationEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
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

    FragmentNavigationEntry(Builder builder) {
        super(builder);
        this.tag = builder.tag;
        this.subFlow = builder.subFlow;
        this.noPush = builder.noPush;
        this.clearHistory = builder.clearHistory;
        this.containerId = builder.containerId;
    }

    public String getTag() {
        String str = this.tag;
        return str == null ? getTarget().getClass().getSimpleName() : str;
    }

    public boolean isSubFlow() {
        return this.subFlow;
    }

    public boolean isClearHistory() {
        return this.clearHistory;
    }

    public boolean isNoPush() {
        return this.noPush;
    }

    public Integer getContainerId() {
        return this.containerId;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        return getTarget().getClass();
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        storeFragment(getTarget(), parcel);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.tag);
        parcel.writeValue(Boolean.valueOf(this.subFlow));
        parcel.writeValue(Boolean.valueOf(this.noPush));
        parcel.writeValue(Boolean.valueOf(this.clearHistory));
    }

    private void storeFragment(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    FragmentNavigationEntry(Parcel parcel) {
        super(parcel, restoreFragment(parcel));
        this.tag = (String) parcel.readValue(null);
        this.subFlow = ((Boolean) parcel.readValue(null)).booleanValue();
        this.noPush = ((Boolean) parcel.readValue(null)).booleanValue();
        this.clearHistory = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public static class Builder extends NavigationEntry.Builder<Builder, Fragment> {
        private boolean clearHistory;
        private Integer containerId;
        private boolean noPush;
        private boolean subFlow;
        private String tag;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public Builder(Fragment fragment) {
            this(null, fragment);
        }

        @Deprecated
        public Builder(Navigator navigator, Fragment fragment) {
            super(navigator, fragment);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [P, androidx.fragment.app.Fragment] */
        public Builder(FragmentNavigationEntry fragmentNavigationEntry) {
            super(fragmentNavigationEntry);
            this.target = FragmentNavigationEntry.createFragment(((Fragment) this.target).getClass(), ((Fragment) this.target).getArguments());
            this.tag = fragmentNavigationEntry.tag;
            this.subFlow = fragmentNavigationEntry.subFlow;
            this.noPush = fragmentNavigationEntry.noPush;
            this.clearHistory = fragmentNavigationEntry.clearHistory;
            this.containerId = fragmentNavigationEntry.containerId;
        }

        public Builder withTag(String str) {
            this.tag = str;
            return this;
        }

        public Builder noPush() {
            this.noPush = true;
            return this;
        }

        public Builder clearHistory() {
            this.clearHistory = true;
            return this;
        }

        public Builder withContainerId(int i) {
            this.containerId = Integer.valueOf(i);
            return this;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build */
        public NavigationEntry<Fragment> build2() {
            return new FragmentNavigationEntry(this);
        }

        public void startSubFlow() {
            this.subFlow = true;
            navigate();
        }
    }

    private static Fragment restoreFragment(Parcel parcel) {
        return createFragment((Class) parcel.readValue(null), (Bundle) parcel.readValue(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Fragment createFragment(Class cls, Bundle bundle) {
        Fragment fragment = null;
        try {
            Fragment fragment2 = (Fragment) cls.newInstance();
            try {
                fragment2.setArguments(bundle);
                return fragment2;
            } catch (IllegalAccessException e) {
                e = e;
                fragment = fragment2;
                DLog.e(e, "Error restoring fragment", new Object[0]);
                return fragment;
            } catch (InstantiationException e2) {
                e = e2;
                fragment = fragment2;
                DLog.e(e, "Error restoring fragment", new Object[0]);
                return fragment;
            }
        } catch (IllegalAccessException e3) {
            e = e3;
        } catch (InstantiationException e4) {
            e = e4;
        }
    }
}
