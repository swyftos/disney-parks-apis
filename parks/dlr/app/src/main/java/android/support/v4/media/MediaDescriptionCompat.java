package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f662i;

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
        private String f663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f668f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f670h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f663a, this.f664b, this.f665c, this.f666d, this.f667e, this.f668f, this.f669g, this.f670h);
        }

        public b b(CharSequence charSequence) {
            this.f666d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f669g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f667e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f668f = uri;
            return this;
        }

        public b f(String str) {
            this.f663a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f670h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f665c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f664b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f654a = str;
        this.f655b = charSequence;
        this.f656c = charSequence2;
        this.f657d = charSequence3;
        this.f658e = bitmap;
        this.f659f = uri;
        this.f660g = bundle;
        this.f661h = uri2;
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
        mediaDescriptionCompatA.f662i = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f662i;
        if (obj != null) {
            return obj;
        }
        Object objB = android.support.v4.media.a.C0007a.b();
        android.support.v4.media.a.C0007a.g(objB, this.f654a);
        android.support.v4.media.a.C0007a.i(objB, this.f655b);
        android.support.v4.media.a.C0007a.h(objB, this.f656c);
        android.support.v4.media.a.C0007a.c(objB, this.f657d);
        android.support.v4.media.a.C0007a.e(objB, this.f658e);
        android.support.v4.media.a.C0007a.f(objB, this.f659f);
        android.support.v4.media.a.C0007a.d(objB, this.f660g);
        android.support.v4.media.b.a.a(objB, this.f661h);
        Object objA = android.support.v4.media.a.C0007a.a(objB);
        this.f662i = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f655b) + ", " + ((Object) this.f656c) + ", " + ((Object) this.f657d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        android.support.v4.media.a.i(b(), parcel, i6);
    }
}
