package com.disney.wdpro.aligator;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class IntentNavigationEntry extends NavigationEntry<Intent> {
    public static final Parcelable.Creator<IntentNavigationEntry> CREATOR = new Parcelable.Creator<IntentNavigationEntry>() { // from class: com.disney.wdpro.aligator.IntentNavigationEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntentNavigationEntry createFromParcel(Parcel parcel) {
            return new IntentNavigationEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IntentNavigationEntry[] newArray(int i) {
            return new IntentNavigationEntry[i];
        }
    };
    private Bundle activityOptionsBundle;
    private int originatorFragmentId;
    private String originatorFragmentTag;
    private int requestCode;
    private String sharedElementName;
    private int sharedElementViewId;

    IntentNavigationEntry(Builder builder) {
        super(builder);
        this.requestCode = -1;
        this.originatorFragmentId = -1;
        this.requestCode = builder.code;
        this.originatorFragmentId = builder.originatorFragmentId;
        this.originatorFragmentTag = builder.originatorFragmentTag;
        this.activityOptionsBundle = builder.activityOptionsBundle;
        this.sharedElementViewId = builder.sharedElementViewId;
        this.sharedElementName = builder.sharedElementName;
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

    public int getRequestCode() {
        return this.requestCode;
    }

    public int getStartFromFragmentId() {
        return this.originatorFragmentId;
    }

    public String getStartFromFragmentWithTag() {
        return this.originatorFragmentTag;
    }

    public Bundle getActivityOptionsBundle(FragmentActivity fragmentActivity) {
        String str;
        int i;
        View viewFindViewById = (fragmentActivity == null || (i = this.sharedElementViewId) == -1) ? null : fragmentActivity.findViewById(i);
        if (viewFindViewById != null && (str = this.sharedElementName) != null) {
            this.activityOptionsBundle = ActivityOptionsCompat.makeSceneTransitionAnimation(fragmentActivity, viewFindViewById, str).toBundle();
        }
        return this.activityOptionsBundle;
    }

    public boolean hasSharedElementTransition() {
        return (this.sharedElementViewId == -1 || this.sharedElementName == null) ? false : true;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() throws ClassNotFoundException {
        ComponentName component = getTarget().getComponent();
        if (component != null) {
            return Class.forName(component.getClassName());
        }
        return null;
    }

    public static class Builder extends NavigationEntry.Builder<Builder, Intent> {
        private Bundle activityOptionsBundle;
        private int code;
        private int originatorFragmentId;
        private String originatorFragmentTag;
        private String sharedElementName;
        private int sharedElementViewId;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public Builder(Intent intent) {
            this(null, intent);
        }

        @Deprecated
        public Builder(Navigator navigator, Intent intent) {
            super(navigator, intent);
            this.code = -1;
            this.originatorFragmentId = -1;
            this.sharedElementViewId = -1;
        }

        public Builder withRequestCode(int i) {
            this.code = i;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder withFlags(int i) {
            ((Intent) this.target).setFlags(i);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder addFlags(int i) {
            ((Intent) this.target).addFlags(i);
            return this;
        }

        public Builder clearTop() {
            return addFlags(67108864);
        }

        public Builder singleTop() {
            return addFlags(536870912);
        }

        public Builder clearStack() {
            return withFlags(268468224);
        }

        public Builder withActivityOptions(ActivityOptionsCompat activityOptionsCompat) {
            Preconditions.checkArgument(this.sharedElementViewId == -1 && this.sharedElementName == null, "Cannot add activity options if shared element transition has been already added.");
            this.activityOptionsBundle = activityOptionsCompat.toBundle();
            return this;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build */
        public NavigationEntry<Intent> build2() {
            return new IntentNavigationEntry(this);
        }
    }
}
