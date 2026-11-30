package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3;
    public static final long BT_FOLDER_TYPE_GENRES = 4;
    public static final long BT_FOLDER_TYPE_MIXED = 0;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5;
    public static final long BT_FOLDER_TYPE_TITLES = 1;
    public static final long BT_FOLDER_TYPE_YEARS = 6;
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = null;
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2;
    public static final long STATUS_DOWNLOADING = 1;
    public static final long STATUS_NOT_DOWNLOADED = 0;
    private static final String TAG = "MediaDescriptionCompat";
    private final CharSequence mDescription;
    private MediaDescription mDescriptionFwk;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    private static class Api21Impl {
        private Api21Impl() {
        }

        static MediaDescription.Builder createBuilder() {
            return new MediaDescription.Builder();
        }

        static void setMediaId(MediaDescription.Builder r0, String r1) {
            r0.setMediaId(r1);
        }

        static void setTitle(MediaDescription.Builder r0, CharSequence r1) {
            r0.setTitle(r1);
        }

        static void setSubtitle(MediaDescription.Builder r0, CharSequence r1) {
            r0.setSubtitle(r1);
        }

        static void setDescription(MediaDescription.Builder r0, CharSequence r1) {
            r0.setDescription(r1);
        }

        static void setIconBitmap(MediaDescription.Builder r0, Bitmap r1) {
            r0.setIconBitmap(r1);
        }

        static void setIconUri(MediaDescription.Builder r0, Uri r1) {
            r0.setIconUri(r1);
        }

        static void setExtras(MediaDescription.Builder r0, Bundle r1) {
            r0.setExtras(r1);
        }

        static MediaDescription build(MediaDescription.Builder r0) {
            return r0.build();
        }

        static String getMediaId(MediaDescription r0) {
            return r0.getMediaId();
        }

        static CharSequence getTitle(MediaDescription r0) {
            return r0.getTitle();
        }

        static CharSequence getSubtitle(MediaDescription r0) {
            return r0.getSubtitle();
        }

        static CharSequence getDescription(MediaDescription r0) {
            return r0.getDescription();
        }

        static Bitmap getIconBitmap(MediaDescription r0) {
            return r0.getIconBitmap();
        }

        static Uri getIconUri(MediaDescription r0) {
            return r0.getIconUri();
        }

        static Bundle getExtras(MediaDescription r0) {
            return r0.getExtras();
        }
    }

    private static class Api23Impl {
        private Api23Impl() {
        }

        static void setMediaUri(MediaDescription.Builder r0, Uri r1) {
            r0.setMediaUri(r1);
        }

        static Uri getMediaUri(MediaDescription r0) {
            return r0.getMediaUri();
        }
    }

    public static final class Builder {
        private CharSequence mDescription;
        private Bundle mExtras;
        private Bitmap mIcon;
        private Uri mIconUri;
        private String mMediaId;
        private Uri mMediaUri;
        private CharSequence mSubtitle;
        private CharSequence mTitle;

        public Builder() {
        }

        public Builder setMediaId(String r1) {
            this.mMediaId = r1;
            return this;
        }

        public Builder setTitle(CharSequence r1) {
            this.mTitle = r1;
            return this;
        }

        public Builder setSubtitle(CharSequence r1) {
            this.mSubtitle = r1;
            return this;
        }

        public Builder setDescription(CharSequence r1) {
            this.mDescription = r1;
            return this;
        }

        public Builder setIconBitmap(Bitmap r1) {
            this.mIcon = r1;
            return this;
        }

        public Builder setIconUri(Uri r1) {
            this.mIconUri = r1;
            return this;
        }

        public Builder setExtras(Bundle r1) {
            this.mExtras = r1;
            return this;
        }

        public Builder setMediaUri(Uri r1) {
            this.mMediaUri = r1;
            return this;
        }

        public MediaDescriptionCompat build() {
            return new MediaDescriptionCompat(this.mMediaId, this.mTitle, this.mSubtitle, this.mDescription, this.mIcon, this.mIconUri, this.mExtras, this.mMediaUri);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    MediaDescriptionCompat(String r1, CharSequence r2, CharSequence r3, CharSequence r4, Bitmap r5, Uri r6, Bundle r7, Uri r8) {
        this.mMediaId = r1;
        this.mTitle = r2;
        this.mSubtitle = r3;
        this.mDescription = r4;
        this.mIcon = r5;
        this.mIconUri = r6;
        this.mExtras = r7;
        this.mMediaUri = r8;
    }

    MediaDescriptionCompat(Parcel r3) {
        this.mMediaId = r3.readString();
        this.mTitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        this.mSubtitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        this.mDescription = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        ClassLoader r0 = getClass().getClassLoader();
        this.mIcon = (Bitmap) r3.readParcelable(r0);
        this.mIconUri = (Uri) r3.readParcelable(r0);
        this.mExtras = r3.readBundle(r0);
        this.mMediaUri = (Uri) r3.readParcelable(r0);
    }

    public String getMediaId() {
        return this.mMediaId;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getDescription() {
        return this.mDescription;
    }

    public Bitmap getIconBitmap() {
        return this.mIcon;
    }

    public Uri getIconUri() {
        return this.mIconUri;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Uri getMediaUri() {
        return this.mMediaUri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        ((MediaDescription) getMediaDescription()).writeToParcel(r1, r2);
    }

    public String toString() {
        return this.mTitle + ", " + this.mSubtitle + ", " + this.mDescription;
    }

    public Object getMediaDescription() {
        MediaDescription r0 = this.mDescriptionFwk;
        if (r0 != null) goto L6;
        MediaDescription.Builder r1 = Api21Impl.createBuilder();
        Api21Impl.setMediaId(r1, this.mMediaId);
        Api21Impl.setTitle(r1, this.mTitle);
        Api21Impl.setSubtitle(r1, this.mSubtitle);
        Api21Impl.setDescription(r1, this.mDescription);
        Api21Impl.setIconBitmap(r1, this.mIcon);
        Api21Impl.setIconUri(r1, this.mIconUri);
        Api21Impl.setExtras(r1, this.mExtras);
        Api23Impl.setMediaUri(r1, this.mMediaUri);
        MediaDescription r2 = Api21Impl.build(r1);
        this.mDescriptionFwk = r2;
        return r2;
    L6:
        return r0;
    }

    public static MediaDescriptionCompat fromMediaDescription(Object r8) {
        Bundle r0 = null;
        if (r8 == null) goto L25;
        Builder r1 = new Builder();
        MediaDescription r9 = (MediaDescription) r8;
        r1.setMediaId(Api21Impl.getMediaId(r9));
        r1.setTitle(Api21Impl.getTitle(r9));
        r1.setSubtitle(Api21Impl.getSubtitle(r9));
        r1.setDescription(Api21Impl.getDescription(r9));
        r1.setIconBitmap(Api21Impl.getIconBitmap(r9));
        r1.setIconUri(Api21Impl.getIconUri(r9));
        Bundle r2 = Api21Impl.getExtras(r9);
        if (r2 == null) goto L8;
        r2 = MediaSessionCompat.unparcelWithClassLoader(r2);
    L8:
        if (r2 == null) goto L10;
        Uri r4 = (Uri) r2.getParcelable(DESCRIPTION_KEY_MEDIA_URI);
    L11:
        if (r4 != null) goto L13;
    L18:
        r0 = r2;
    L19:
        r1.setExtras(r0);
        if (r4 == null) goto L22;
        r1.setMediaUri(r4);
    L23:
        MediaDescriptionCompat r3 = r1.build();
        r3.mDescriptionFwk = r9;
        return r3;
    L22:
        r1.setMediaUri(Api23Impl.getMediaUri(r9));
        goto L23
    L13:
        if (r2.containsKey(DESCRIPTION_KEY_NULL_BUNDLE_FLAG) == true) goto L15;
    L17:
        r2.remove(DESCRIPTION_KEY_MEDIA_URI);
        r2.remove(DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
        goto L18
    L15:
        if (r2.size() != 2) goto L17;
    L10:
        r4 = null;
        goto L11
    L25:
        return null;
    }

    static {
        CREATOR = new AnonymousClass1();
    }
}
