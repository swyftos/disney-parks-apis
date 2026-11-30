package com.disney.wdpro.aligator;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.dlog.DLog;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class DialogFragmentNavigationEntry extends NavigationEntry<DialogFragment> {
    public static final Parcelable.Creator<DialogFragmentNavigationEntry> CREATOR = new Parcelable.Creator<DialogFragmentNavigationEntry>() { // from class: com.disney.wdpro.aligator.DialogFragmentNavigationEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialogFragmentNavigationEntry createFromParcel(Parcel parcel) {
            return new DialogFragmentNavigationEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialogFragmentNavigationEntry[] newArray(int i) {
            return new DialogFragmentNavigationEntry[i];
        }
    };
    private String tag;

    DialogFragmentNavigationEntry(Builder builder) {
        super(builder);
        this.tag = builder.getTag();
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        return getTarget().getClass();
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        storeFragment((Fragment) getTarget(), parcel);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.tag);
    }

    private void storeFragment(Fragment fragment, Parcel parcel) {
        parcel.writeValue(fragment.getClass());
        parcel.writeValue(fragment.getArguments());
    }

    DialogFragmentNavigationEntry(Parcel parcel) {
        super(parcel, restoreFragment(parcel));
        this.tag = (String) parcel.readValue(null);
    }

    protected String getTag() {
        return this.tag;
    }

    private static DialogFragment restoreFragment(Parcel parcel) {
        return createFragment((Class) parcel.readValue(null), (Bundle) parcel.readValue(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DialogFragment createFragment(Class cls, Bundle bundle) {
        DialogFragment dialogFragment = null;
        try {
            DialogFragment dialogFragment2 = (DialogFragment) cls.newInstance();
            try {
                dialogFragment2.setArguments(bundle);
                return dialogFragment2;
            } catch (IllegalAccessException e) {
                e = e;
                dialogFragment = dialogFragment2;
                DLog.e(e, "Error restoring DialogFragment", new Object[0]);
                return dialogFragment;
            } catch (InstantiationException e2) {
                e = e2;
                dialogFragment = dialogFragment2;
                DLog.e(e, "Error restoring DialogFragment", new Object[0]);
                return dialogFragment;
            }
        } catch (IllegalAccessException e3) {
            e = e3;
        } catch (InstantiationException e4) {
            e = e4;
        }
    }

    public static class Builder extends NavigationEntry.Builder<Builder, DialogFragment> {
        private String tag;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public Builder withTag(String str) {
            this.tag = str;
            return this;
        }

        public String getTag() {
            return this.tag;
        }

        public Builder(DialogFragment dialogFragment) {
            this(null, dialogFragment);
        }

        protected Builder(Navigator navigator, DialogFragment dialogFragment) {
            super(navigator, dialogFragment);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [P, androidx.fragment.app.DialogFragment] */
        public Builder(DialogFragmentNavigationEntry dialogFragmentNavigationEntry) {
            super(dialogFragmentNavigationEntry);
            this.target = DialogFragmentNavigationEntry.createFragment(((DialogFragment) this.target).getClass(), ((DialogFragment) this.target).getArguments());
            this.tag = dialogFragmentNavigationEntry.tag;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build */
        public NavigationEntry<DialogFragment> build2() {
            return new DialogFragmentNavigationEntry(this);
        }
    }
}
