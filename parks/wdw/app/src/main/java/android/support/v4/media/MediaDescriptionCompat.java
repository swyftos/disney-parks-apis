package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f661i;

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
        private String f662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f667f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f668g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f669h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f662a, this.f663b, this.f664c, this.f665d, this.f666e, this.f667f, this.f668g, this.f669h);
        }

        public b b(CharSequence charSequence) {
            this.f665d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f668g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f666e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f667f = uri;
            return this;
        }

        public b f(String str) {
            this.f662a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f669h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f664c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f663b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f653a = str;
        this.f654b = charSequence;
        this.f655c = charSequence2;
        this.f656d = charSequence3;
        this.f657e = bitmap;
        this.f658f = uri;
        this.f659g = bundle;
        this.f660h = uri2;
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
        mediaDescriptionCompatA.f661i = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f661i;
        if (obj != null) {
            return obj;
        }
        Object objB = android.support.v4.media.a.C0007a.b();
        android.support.v4.media.a.C0007a.g(objB, this.f653a);
        android.support.v4.media.a.C0007a.i(objB, this.f654b);
        android.support.v4.media.a.C0007a.h(objB, this.f655c);
        android.support.v4.media.a.C0007a.c(objB, this.f656d);
        android.support.v4.media.a.C0007a.e(objB, this.f657e);
        android.support.v4.media.a.C0007a.f(objB, this.f658f);
        android.support.v4.media.a.C0007a.d(objB, this.f659g);
        android.support.v4.media.b.a.a(objB, this.f660h);
        Object objA = android.support.v4.media.a.C0007a.a(objB);
        this.f661i = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f654b) + ", " + ((Object) this.f655c) + ", " + ((Object) this.f656d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        android.support.v4.media.a.i(b(), parcel, i6);
    }
}
