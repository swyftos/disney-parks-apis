package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f737i;

    static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i6) {
            return new MediaDescriptionCompat[i6];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f743f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f744g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f745h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f738a, this.f739b, this.f740c, this.f741d, this.f742e, this.f743f, this.f744g, this.f745h);
        }

        public b b(CharSequence charSequence) {
            this.f741d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f744g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f742e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f743f = uri;
            return this;
        }

        public b f(String str) {
            this.f738a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f745h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f740c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f739b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f729a = str;
        this.f730b = charSequence;
        this.f731c = charSequence2;
        this.f732d = charSequence3;
        this.f733e = bitmap;
        this.f734f = uri;
        this.f735g = bundle;
        this.f736h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        bVar.f(android.support.v4.media.a.f(obj));
        bVar.i(android.support.v4.media.a.h(obj));
        bVar.h(android.support.v4.media.a.g(obj));
        bVar.b(android.support.v4.media.a.b(obj));
        bVar.d(android.support.v4.media.a.d(obj));
        bVar.e(android.support.v4.media.a.e(obj));
        Bundle bundleC = android.support.v4.media.a.c(obj);
        if (bundleC != null) {
            MediaSessionCompat.a(bundleC);
            uri = (Uri) bundleC.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleC;
        } else if (!bundleC.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleC.size() != 2) {
            bundleC.remove("android.support.v4.media.description.MEDIA_URI");
            bundleC.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleC;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else {
            bVar.g(android.support.v4.media.b.a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.f737i = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f737i;
        if (obj != null) {
            return obj;
        }
        Object objB = android.support.v4.media.a.C0008a.b();
        android.support.v4.media.a.C0008a.g(objB, this.f729a);
        android.support.v4.media.a.C0008a.i(objB, this.f730b);
        android.support.v4.media.a.C0008a.h(objB, this.f731c);
        android.support.v4.media.a.C0008a.c(objB, this.f732d);
        android.support.v4.media.a.C0008a.e(objB, this.f733e);
        android.support.v4.media.a.C0008a.f(objB, this.f734f);
        android.support.v4.media.a.C0008a.d(objB, this.f735g);
        android.support.v4.media.b.a.a(objB, this.f736h);
        Object objA = android.support.v4.media.a.C0008a.a(objB);
        this.f737i = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f730b) + ", " + ((Object) this.f731c) + ", " + ((Object) this.f732d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        android.support.v4.media.a.i(b(), parcel, i6);
    }
}
