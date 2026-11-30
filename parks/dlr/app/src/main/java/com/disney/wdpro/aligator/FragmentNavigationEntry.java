package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class FragmentNavigationEntry extends NavigationEntry<Fragment> {
    public static final Parcelable.Creator<FragmentNavigationEntry> CREATOR = new a();
    private boolean clearHistory;
    private Integer containerId;
    private final boolean noPush;
    private final boolean subFlow;
    private final String tag;

    class a implements Parcelable.Creator<FragmentNavigationEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new FragmentNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentNavigationEntry[] newArray(int i6) {
            return new FragmentNavigationEntry[i6];
        }
    }

    public static class b extends NavigationEntry.a<b, Fragment> {
        private boolean clearHistory;
        private Integer containerId;
        private boolean noPush;
        private boolean subFlow;
        private String tag;

        public b(Fragment fragment) {
            this(null, fragment);
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public FragmentNavigationEntry build() {
            return new FragmentNavigationEntry(this);
        }

        public b l() {
            this.clearHistory = true;
            return this;
        }

        public b m() {
            this.noPush = true;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b self() {
            return this;
        }

        public b o(int i6) {
            this.containerId = Integer.valueOf(i6);
            return this;
        }

        public b p(String str) {
            this.tag = str;
            return this;
        }

        @Deprecated
        public b(c cVar, Fragment fragment) {
            super(cVar, fragment);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [P, androidx.fragment.app.Fragment] */
        public b(FragmentNavigationEntry fragmentNavigationEntry) {
            super(fragmentNavigationEntry);
            this.target = FragmentNavigationEntry.m(((Fragment) this.target).getClass(), ((Fragment) this.target).getArguments());
            this.tag = fragmentNavigationEntry.tag;
            this.subFlow = fragmentNavigationEntry.subFlow;
            this.noPush = fragmentNavigationEntry.noPush;
            this.clearHistory = fragmentNavigationEntry.clearHistory;
            this.containerId = fragmentNavigationEntry.containerId;
        }
    }

    FragmentNavigationEntry(b bVar) {
        super(bVar);
        this.tag = bVar.tag;
        this.subFlow = bVar.subFlow;
        this.noPush = bVar.noPush;
        this.clearHistory = bVar.clearHistory;
        this.containerId = bVar.containerId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Fragment m(Class cls, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) cls.newInstance();
            try {
                fragment.setArguments(bundle);
                return fragment;
            } catch (IllegalAccessException | InstantiationException unused) {
                return fragment;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
            return null;
        }
    }

    private static Fragment t(Parcel parcel) {
        return m((Class) parcel.readValue(null), (Bundle) parcel.readValue(null));
    }

    private void u(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        return getTarget().getClass();
    }

    public Integer n() {
        return this.containerId;
    }

    public String o() {
        String str = this.tag;
        return str == null ? getTarget().getClass().getSimpleName() : str;
    }

    public boolean p() {
        return this.clearHistory;
    }

    public boolean r() {
        return this.noPush;
    }

    public boolean s() {
        return this.subFlow;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        u(getTarget(), parcel);
        super.writeToParcel(parcel, i6);
        parcel.writeValue(this.tag);
        parcel.writeValue(Boolean.valueOf(this.subFlow));
        parcel.writeValue(Boolean.valueOf(this.noPush));
        parcel.writeValue(Boolean.valueOf(this.clearHistory));
    }

    FragmentNavigationEntry(Parcel parcel) {
        super(parcel, t(parcel));
        this.tag = (String) parcel.readValue(null);
        this.subFlow = ((Boolean) parcel.readValue(null)).booleanValue();
        this.noPush = ((Boolean) parcel.readValue(null)).booleanValue();
        this.clearHistory = ((Boolean) parcel.readValue(null)).booleanValue();
    }
}
