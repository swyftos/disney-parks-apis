package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f5663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f5664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f5665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f5666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f5667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f5668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f5669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaDescription f5670i;

    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i5) {
            return new MediaDescriptionCompat[i5];
        }
    }

    private static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f5672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f5673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f5674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f5675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f5676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f5677g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f5678h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f5671a, this.f5672b, this.f5673c, this.f5674d, this.f5675e, this.f5676f, this.f5677g, this.f5678h);
        }

        public d b(CharSequence charSequence) {
            this.f5674d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f5677g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f5675e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f5676f = uri;
            return this;
        }

        public d f(String str) {
            this.f5671a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f5678h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f5673c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f5672b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f5662a = str;
        this.f5663b = charSequence;
        this.f5664c = charSequence2;
        this.f5665d = charSequence3;
        this.f5666e = bitmap;
        this.f5667f = uri;
        this.f5668g = bundle;
        this.f5669h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        d dVar = new d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        dVar.f(b.g(mediaDescription));
        dVar.i(b.i(mediaDescription));
        dVar.h(b.h(mediaDescription));
        dVar.b(b.c(mediaDescription));
        dVar.d(b.e(mediaDescription));
        dVar.e(b.f(mediaDescription));
        Bundle bundleD = b.d(mediaDescription);
        if (bundleD != null) {
            bundleD = MediaSessionCompat.c(bundleD);
        }
        Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else {
            dVar.g(c.a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        mediaDescriptionCompatA.f5670i = mediaDescription;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        MediaDescription mediaDescription = this.f5670i;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f5662a);
        b.p(builderB, this.f5663b);
        b.o(builderB, this.f5664c);
        b.j(builderB, this.f5665d);
        b.l(builderB, this.f5666e);
        b.m(builderB, this.f5667f);
        b.k(builderB, this.f5668g);
        c.b(builderB, this.f5669h);
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f5670i = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f5663b) + ", " + ((Object) this.f5664c) + ", " + ((Object) this.f5665d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        ((MediaDescription) b()).writeToParcel(parcel, i5);
    }
}
