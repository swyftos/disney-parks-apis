package com.disney.wdpro.aligator;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class IntentNavigationEntry extends NavigationEntry<Intent> {
    public static final Parcelable.Creator<IntentNavigationEntry> CREATOR = new a();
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
        public IntentNavigationEntry[] newArray(int i) {
            return new IntentNavigationEntry[i];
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
        public b l(int i) {
            ((Intent) this.target).addFlags(i);
            return this;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public IntentNavigationEntry build2() {
            return new IntentNavigationEntry(this);
        }

        public b n() {
            return l(67108864);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public b self() {
            return this;
        }

        public b p() {
            return l(536870912);
        }

        public b q(Fragment fragment) {
            p.e(this.originatorFragmentTag == null, "Cannot do startFromFragment() if startFromFragmentWithTag() has already been called");
            this.originatorFragmentId = fragment.getId();
            return this;
        }

        public b r(String str) {
            p.e(this.originatorFragmentId == -1, "Cannot do startFromFragmentWithTag() if startFromFragment() has already been called");
            this.originatorFragmentTag = str;
            return this;
        }

        public b s(androidx.core.app.c cVar) {
            p.e(this.sharedElementViewId == -1 && this.sharedElementName == null, "Cannot add activity options if shared element transition has been already added.");
            this.activityOptionsBundle = cVar.e();
            return this;
        }

        public b t(int i) {
            this.code = i;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b u(d dVar) {
            ((Intent) this.target).putExtra("aligator_extra_activity_type", dVar);
            return this;
        }

        public b v(int i, String str) {
            p.e(this.activityOptionsBundle == null, "Cannot add shared element transition if activityOptions has been already added.");
            p.t(str, "sharedElementName cannot be null");
            this.sharedElementViewId = i;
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

    public Bundle n(r rVar) {
        String str;
        int i;
        View viewFindViewById = (rVar == null || (i = this.sharedElementViewId) == -1) ? null : rVar.findViewById(i);
        if (viewFindViewById != null && (str = this.sharedElementName) != null) {
            this.activityOptionsBundle = androidx.core.app.c.c(rVar, viewFindViewById, str).e();
        }
        return this.activityOptionsBundle;
    }

    public int o() {
        return this.requestCode;
    }

    public int p() {
        return this.originatorFragmentId;
    }

    public String r() {
        return this.originatorFragmentTag;
    }

    public boolean s() {
        return (this.sharedElementViewId == -1 || this.sharedElementName == null) ? false : true;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(getTarget());
        super.writeToParcel(parcel, i);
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
