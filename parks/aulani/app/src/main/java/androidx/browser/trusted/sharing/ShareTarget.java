package androidx.browser.trusted.sharing;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ShareTarget {
    public static final String ENCODING_TYPE_MULTIPART = "multipart/form-data";
    public static final String ENCODING_TYPE_URL_ENCODED = "application/x-www-form-urlencoded";
    public static final String KEY_ACTION = "androidx.browser.trusted.sharing.KEY_ACTION";
    public static final String KEY_ENCTYPE = "androidx.browser.trusted.sharing.KEY_ENCTYPE";
    public static final String KEY_METHOD = "androidx.browser.trusted.sharing.KEY_METHOD";
    public static final String KEY_PARAMS = "androidx.browser.trusted.sharing.KEY_PARAMS";
    public static final String METHOD_GET = "GET";
    public static final String METHOD_POST = "POST";
    public final String action;
    public final String encodingType;
    public final String method;
    public final Params params;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EncodingType {
    }

    public static final class FileFormField {
        public static final String KEY_ACCEPTED_TYPES = "androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES";
        public static final String KEY_NAME = "androidx.browser.trusted.sharing.KEY_FILE_NAME";
        public final List<String> acceptedTypes;
        public final String name;

        public FileFormField(String r1, List<String> r2) {
            this.name = r1;
            this.acceptedTypes = Collections.unmodifiableList(r2);
        }

        Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putString(KEY_NAME, this.name);
            r0.putStringArrayList(KEY_ACCEPTED_TYPES, new ArrayList(this.acceptedTypes));
            return r0;
        }

        static FileFormField fromBundle(Bundle r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            String r1 = r3.getString(KEY_NAME);
            ArrayList<String> r4 = r3.getStringArrayList(KEY_ACCEPTED_TYPES);
            if (r1 == null) goto L11;
            if (r4 != null) goto L10;
            return null;
        L10:
            return new FileFormField(r1, r4);
        L11:
            return null;
        }
    }

    public static class Params {
        public static final String KEY_FILES = "androidx.browser.trusted.sharing.KEY_FILES";
        public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
        public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
        public final List<FileFormField> files;
        public final String text;
        public final String title;

        public Params(String r1, String r2, List<FileFormField> r3) {
            this.title = r1;
            this.text = r2;
            this.files = r3;
        }

        Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.title);
            r0.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.text);
            if (this.files == null) goto L9;
            ArrayList<? extends Parcelable> r1 = new ArrayList();
            Iterator<FileFormField> r3 = this.files.iterator();
        L6:
            if (r3.hasNext() == false) goto L8;
            r1.add(r3.next().toBundle());
            goto L6
        L8:
            r0.putParcelableArrayList(KEY_FILES, r1);
        L9:
            return r0;
        }

        static Params fromBundle(Bundle r4) {
            ArrayList r0 = null;
            if (r4 != null) goto L5;
            return null;
        L5:
            ArrayList r1 = r4.getParcelableArrayList(KEY_FILES);
            if (r1 == null) goto L12;
            r0 = new ArrayList();
            Iterator r2 = r1.iterator();
        L9:
            if (r2.hasNext() == false) goto L12;
            r0.add(FileFormField.fromBundle((Bundle) r2.next()));
        L12:
            return new Params(r4.getString("androidx.browser.trusted.sharing.KEY_TITLE"), r4.getString("androidx.browser.trusted.sharing.KEY_TEXT"), r0);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestMethod {
    }

    public ShareTarget(String r1, String r2, String r3, Params r4) {
        this.action = r1;
        this.method = r2;
        this.encodingType = r3;
        this.params = r4;
    }

    public Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putString(KEY_ACTION, this.action);
        r0.putString(KEY_METHOD, this.method);
        r0.putString(KEY_ENCTYPE, this.encodingType);
        r0.putBundle(KEY_PARAMS, this.params.toBundle());
        return r0;
    }

    public static ShareTarget fromBundle(Bundle r4) {
        String r0 = r4.getString(KEY_ACTION);
        String r1 = r4.getString(KEY_METHOD);
        String r2 = r4.getString(KEY_ENCTYPE);
        Params r5 = Params.fromBundle(r4.getBundle(KEY_PARAMS));
        if (r0 == null) goto L8;
        if (r5 != null) goto L7;
        return null;
    L7:
        return new ShareTarget(r0, r1, r2, r5);
    L8:
        return null;
    }
}
