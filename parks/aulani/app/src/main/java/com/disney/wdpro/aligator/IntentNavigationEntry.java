package com.disney.wdpro.aligator;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
    public static final String EXTRA_SCREEN_TYPE = "aligator_extra_activity_type";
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
        int i = this.sharedElementViewId;
        if (i != -1) {
            this.activityOptionsBundle = ActivityOptionsCompat.makeSceneTransitionAnimation(fragmentActivity, fragmentActivity.findViewById(i), this.sharedElementName).toBundle();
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

        /* JADX WARN: Type inference failed for: r0v1, types: [P, android.content.Intent] */
        public Builder(IntentNavigationEntry intentNavigationEntry) {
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

        public Builder startFromFragment(Fragment fragment) {
            Preconditions.checkArgument(this.originatorFragmentTag == null, "Cannot do startFromFragment() if startFromFragmentWithTag() has already been called");
            this.originatorFragmentId = fragment.getId();
            return this;
        }

        public Builder startFromFragmentWithTag(String str) {
            Preconditions.checkArgument(this.originatorFragmentId == -1, "Cannot do startFromFragmentWithTag() if startFromFragment() has already been called");
            this.originatorFragmentTag = str;
            return this;
        }

        public Builder withActivityOptions(ActivityOptionsCompat activityOptionsCompat) {
            Preconditions.checkArgument(this.sharedElementViewId == -1 && this.sharedElementName == null, "Cannot add activity options if shared element transition has been already added.");
            this.activityOptionsBundle = activityOptionsCompat.toBundle();
            return this;
        }

        public Builder withSharedElementTransition(int i, String str) {
            Preconditions.checkArgument(this.activityOptionsBundle == null, "Cannot add shared element transition if activityOptions has been already added.");
            Preconditions.checkNotNull(str, "sharedElementName cannot be null");
            this.sharedElementViewId = i;
            this.sharedElementName = str;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder withScreenType(ScreenType screenType) {
            ((Intent) this.target).putExtra(IntentNavigationEntry.EXTRA_SCREEN_TYPE, screenType);
            return this;
        }

        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public NavigationEntry<Intent> build2() {
            return new IntentNavigationEntry(this);
        }
    }
}
