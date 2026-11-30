package com.disney.wdpro.aligator;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DeepLinkNavigationEntry extends NavigationEntry<Uri> {
    public static final Parcelable.Creator<DeepLinkNavigationEntry> CREATOR = new a();
    private final Bundle bundle;
    private boolean launchWithImplicitIntent;

    class a implements Parcelable.Creator<DeepLinkNavigationEntry> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeepLinkNavigationEntry createFromParcel(Parcel parcel) {
            return new DeepLinkNavigationEntry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeepLinkNavigationEntry[] newArray(int i) {
            return new DeepLinkNavigationEntry[i];
        }
    }

    public static class b extends NavigationEntry.a<b, Uri> {
        private Bundle bundle;
        private boolean launchWithImplicitIntent;
        private Uri.Builder uri;

        public b() {
            this(null, new Uri.Builder().build());
        }

        public b h(String str) {
            this.uri.appendPath(str);
            return this;
        }

        public b i(String str, String str2) {
            this.uri.appendQueryParameter(str, str2);
            return this;
        }

        public b j(String str) {
            this.uri.authority(str);
            return this;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [P, android.net.Uri] */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public DeepLinkNavigationEntry build2() {
            this.target = this.uri.build();
            return new DeepLinkNavigationEntry(this);
        }

        public b l() {
            this.launchWithImplicitIntent = true;
            return this;
        }

        public b m(String str) {
            this.uri.scheme(str);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.aligator.NavigationEntry.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b self() {
            return this;
        }

        public b o(Bundle bundle) {
            this.bundle = bundle;
            return self();
        }

        public b(Uri uri) {
            this(null, uri);
        }

        public b(String str) {
            this(null, Uri.parse(str));
        }

        protected b(c cVar, Uri uri) {
            super(cVar, uri);
            this.bundle = null;
            this.uri = uri.buildUpon();
        }
    }

    DeepLinkNavigationEntry(b bVar) {
        super(bVar);
        this.launchWithImplicitIntent = bVar.launchWithImplicitIntent;
        this.bundle = bVar.bundle;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry
    public Class<?> getInternalTargetClass() {
        return getTarget().getClass();
    }

    public Bundle h() {
        return this.bundle;
    }

    public boolean i() {
        return this.launchWithImplicitIntent;
    }

    @Override // com.disney.wdpro.aligator.NavigationEntry, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(getTarget());
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.launchWithImplicitIntent));
        parcel.writeBundle(this.bundle);
    }

    DeepLinkNavigationEntry(Parcel parcel) {
        super(parcel, (Uri) parcel.readValue(null));
        this.launchWithImplicitIntent = ((Boolean) parcel.readValue(null)).booleanValue();
        this.bundle = parcel.readBundle(null);
    }
}
