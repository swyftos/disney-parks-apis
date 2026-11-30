package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DialogFragmentNavigationEntry extends NavigationEntry<l> {
    public static final Parcelable.Creator<DialogFragmentNavigationEntry> CREATOR = new a();
    private String tag;

    class a implements Parcelable.Creator<DialogFragmentNavigationEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DialogFragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new DialogFragmentNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DialogFragmentNavigationEntry[] newArray(int i) {
            return new DialogFragmentNavigationEntry[i];
        }
    }

    public static class b extends NavigationEntry.a<b, l> {
        private String tag;

        public b(l lVar) {
            this(null, lVar);
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public DialogFragmentNavigationEntry build2() {
            return new DialogFragmentNavigationEntry(this);
        }

        public String g() {
            return this.tag;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b self() {
            return this;
        }

        public b i(String str) {
            this.tag = str;
            return this;
        }

        protected b(c cVar, l lVar) {
            super(cVar, lVar);
        }
    }

    DialogFragmentNavigationEntry(b bVar) {
        super(bVar);
        this.tag = bVar.g();
    }

    private static l h(Class cls, Bundle bundle) {
        try {
            l lVar = (l) cls.newInstance();
            try {
                lVar.setArguments(bundle);
                return lVar;
            } catch (IllegalAccessException | InstantiationException unused) {
                return lVar;
            }
        } catch (IllegalAccessException | InstantiationException unused2) {
            return null;
        }
    }

    private static l j(Parcel parcel) {
        return h((Class) parcel.readValue(null), (Bundle) parcel.readValue(null));
    }

    private void k(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        return getTarget().getClass();
    }

    protected String i() {
        return this.tag;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        k((Fragment) getTarget(), parcel);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.tag);
    }

    DialogFragmentNavigationEntry(Parcel parcel) {
        super(parcel, j(parcel));
        this.tag = (String) parcel.readValue(null);
    }
}
