package com.disney.wdpro.aligator;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class IntentNavigationEntry extends NavigationEntry<Intent> {
    public static final Parcelable.Creator<IntentNavigationEntry> CREATOR = new a();
    public static final String EXTRA_SCREEN_TYPE = "aligator_extra_activity_type";
    private Bundle activityOptionsBundle;
    private int originatorFragmentId;
    private String originatorFragmentTag;
    private int requestCode;
    private String sharedElementName;
    private int sharedElementViewId;

    class a implements Parcelable.Creator<IntentNavigationEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentNavigationEntry createFromParcel(Parcel parcel) {
            return new IntentNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentNavigationEntry[] newArray(int i6) {
            return new IntentNavigationEntry[i6];
        }
    }

    public static class b extends NavigationEntry.a<b, Intent> {
        private Bundle activityOptionsBundle;
        private int code;
        private int originatorFragmentId;
        private String originatorFragmentTag;
        private String sharedElementName;
        private int sharedElementViewId;

        public b(Intent intent) {
            this(null, intent);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b l(int i6) {
            ((Intent) this.target).addFlags(i6);
            return this;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public IntentNavigationEntry build() {
            return new IntentNavigationEntry(this);
        }

        public b n() {
            return u(268468224);
        }

        public b o() {
            return l(67108864);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b self() {
            return this;
        }

        public b q() {
            return l(536870912);
        }

        public b r(Fragment fragment) {
            s.e(this.originatorFragmentTag == null, "Cannot do startFromFragment() if startFromFragmentWithTag() has already been called");
            this.originatorFragmentId = fragment.getId();
            return this;
        }

        public b s(String str) {
            s.e(this.originatorFragmentId == -1, "Cannot do startFromFragmentWithTag() if startFromFragment() has already been called");
            this.originatorFragmentTag = str;
            return this;
        }

        public b t(ActivityOptionsCompat activityOptionsCompat) {
            s.e(this.sharedElementViewId == -1 && this.sharedElementName == null, "Cannot add activity options if shared element transition has been already added.");
            this.activityOptionsBundle = activityOptionsCompat.toBundle();
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b u(int i6) {
            ((Intent) this.target).setFlags(i6);
            return this;
        }

        public b v(int i6) {
            this.code = i6;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b w(d dVar) {
            ((Intent) this.target).putExtra(IntentNavigationEntry.EXTRA_SCREEN_TYPE, dVar);
            return this;
        }

        public b x(int i6, String str) {
            s.e(this.activityOptionsBundle == null, "Cannot add shared element transition if activityOptions has been already added.");
            s.t(str, "sharedElementName cannot be null");
            this.sharedElementViewId = i6;
            this.sharedElementName = str;
            return this;
        }

        @Deprecated
        public b(c cVar, Intent intent) {
            super(cVar, intent);
            this.code = -1;
            this.originatorFragmentId = -1;
            this.sharedElementViewId = -1;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [P, android.content.Intent] */
        public b(IntentNavigationEntry intentNavigationEntry) {
            super(intentNavigationEntry);
            this.code = -1;
            this.originatorFragmentId = -1;
            this.sharedElementViewId = -1;
            this.target = new Intent(intentNavigationEntry.getTarget());
            this.code = intentNavigationEntry.requestCode;
            this.originatorFragmentId = intentNavigationEntry.originatorFragmentId;
            this.originatorFragmentTag = intentNavigationEntry.originatorFragmentTag;
            if (intentNavigationEntry.activityOptionsBundle != null) {
                this.activityOptionsBundle = (Bundle) intentNavigationEntry.activityOptionsBundle.clone();
            }
            this.sharedElementViewId = intentNavigationEntry.sharedElementViewId;
            this.sharedElementName = intentNavigationEntry.sharedElementName;
        }
    }

    IntentNavigationEntry(b bVar) {
        super(bVar);
        this.requestCode = -1;
        this.originatorFragmentId = -1;
        this.requestCode = bVar.code;
        this.originatorFragmentId = bVar.originatorFragmentId;
        this.originatorFragmentTag = bVar.originatorFragmentTag;
        this.activityOptionsBundle = bVar.activityOptionsBundle;
        this.sharedElementViewId = bVar.sharedElementViewId;
        this.sharedElementName = bVar.sharedElementName;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        ComponentName component = getTarget().getComponent();
        if (component != null) {
            return Class.forName(component.getClassName());
        }
        return null;
    }

    public Bundle m(r rVar) {
        String str;
        int i6;
        View viewFindViewById = (rVar == null || (i6 = this.sharedElementViewId) == -1) ? null : rVar.findViewById(i6);
        if (viewFindViewById != null && (str = this.sharedElementName) != null) {
            this.activityOptionsBundle = ActivityOptionsCompat.makeSceneTransitionAnimation(rVar, viewFindViewById, str).toBundle();
        }
        return this.activityOptionsBundle;
    }

    public int n() {
        return this.requestCode;
    }

    public int o() {
        return this.originatorFragmentId;
    }

    public String p() {
        return this.originatorFragmentTag;
    }

    public boolean r() {
        return (this.sharedElementViewId == -1 || this.sharedElementName == null) ? false : true;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(getTarget());
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.requestCode);
        parcel.writeInt(this.originatorFragmentId);
        parcel.writeString(this.originatorFragmentTag);
        parcel.writeBundle(this.activityOptionsBundle);
        parcel.writeInt(this.sharedElementViewId);
        parcel.writeString(this.sharedElementName);
    }

    IntentNavigationEntry(Parcel parcel) {
        super(parcel, (Intent) parcel.readValue(null));
        this.requestCode = -1;
        this.originatorFragmentId = -1;
        this.requestCode = parcel.readInt();
        this.originatorFragmentId = parcel.readInt();
        this.originatorFragmentTag = parcel.readString();
        this.activityOptionsBundle = parcel.readBundle();
        this.sharedElementViewId = parcel.readInt();
        this.sharedElementName = parcel.readString();
    }
}
