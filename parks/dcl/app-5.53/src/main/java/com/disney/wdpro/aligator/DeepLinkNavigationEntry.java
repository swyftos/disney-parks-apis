package com.disney.wdpro.aligator;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DeepLinkNavigationEntry extends NavigationEntry<Uri> {
    public static final Parcelable.Creator<DeepLinkNavigationEntry> CREATOR = new Parcelable.Creator<DeepLinkNavigationEntry>() { // from class: com.disney.wdpro.aligator.DeepLinkNavigationEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeepLinkNavigationEntry createFromParcel(Parcel parcel) {
            return new DeepLinkNavigationEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeepLinkNavigationEntry[] newArray(int i) {
            return new DeepLinkNavigationEntry[i];
        }
    };
    private final Bundle bundle;
    private boolean launchWithImplicitIntent;

    DeepLinkNavigationEntry(Builder builder) {
        super(builder);
        this.launchWithImplicitIntent = builder.launchWithImplicitIntent;
        this.bundle = builder.bundle;
    }

    DeepLinkNavigationEntry(Parcel parcel) {
        super(parcel, (Uri) parcel.readValue(null));
        this.launchWithImplicitIntent = ((Boolean) parcel.readValue(null)).booleanValue();
        this.bundle = parcel.readBundle(null);
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() {
        return getTarget().getClass();
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(getTarget());
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.launchWithImplicitIntent));
        parcel.writeBundle(this.bundle);
    }

    public boolean willLaunchWithImplicitIntent() {
        return this.launchWithImplicitIntent;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public static class Builder extends NavigationEntry.Builder<Builder, Uri> {
        private Bundle bundle;
        private boolean launchWithImplicitIntent;
        private Uri.Builder uri;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        public Builder self() {
            return this;
        }

        public Builder() {
            this(null, new Uri.Builder().build());
        }

        public Builder(Uri uri) {
            this(null, uri);
        }

        protected Builder(Navigator navigator, Uri uri) {
            super(navigator, uri);
            this.bundle = null;
            this.uri = uri.buildUpon();
        }

        public Builder launchWithImplicitIntent() {
            this.launchWithImplicitIntent = true;
            return this;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [P, android.net.Uri] */
        @Override // com.disney.wdpro.aligator.NavigationEntry.Builder
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public NavigationEntry<Uri> build2() {
            this.target = this.uri.build();
            return new DeepLinkNavigationEntry(this);
        }
    }
}
