package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class CustomContentAction {
    static final String KEY_ID = "androidx.browser.customtabs.customcontentaction.ID";
    static final String KEY_LABEL = "androidx.browser.customtabs.customcontentaction.LABEL";
    static final String KEY_PENDING_INTENT = "androidx.browser.customtabs.customcontentaction.PENDING_INTENT";
    static final String KEY_TARGET_TYPE = "androidx.browser.customtabs.customcontentaction.TARGET_TYPE";
    private final int mId;
    private final String mLabel;
    private final PendingIntent mPendingIntent;
    private final int mTargetType;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomContentAction$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private final int mId;
        private final String mLabel;
        private final PendingIntent mPendingIntent;
        private final int mTargetType;

        public Builder(int r2, String r3, PendingIntent r4, int r5) {
            if (r3.isEmpty() == true) goto L17;
            if (r2 < 0) goto L15;
            if (r5 != 1) goto L8;
        L12:
            this.mId = r2;
            this.mLabel = r3;
            this.mPendingIntent = r4;
            this.mTargetType = r5;
            return;
        L8:
            if (r5 == 2) goto L12;
            throw new IllegalArgumentException("Invalid target type: " + r5);
        L15:
            throw new IllegalArgumentException("Id cannot be set to negative numbers.");
        L17:
            throw new IllegalArgumentException("Label cannot be empty.");
        }

        public CustomContentAction build() {
            return new CustomContentAction(this.mId, this.mLabel, this.mPendingIntent, this.mTargetType, null);
        }
    }

    /* synthetic */ CustomContentAction(int r1, String r2, PendingIntent r3, int r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    private CustomContentAction(int r1, String r2, PendingIntent r3, int r4) {
        this.mId = r1;
        this.mLabel = r2;
        this.mPendingIntent = r3;
        this.mTargetType = r4;
    }

    public int getId() {
        return this.mId;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public int getTargetType() {
        return this.mTargetType;
    }

    Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putInt(KEY_ID, this.mId);
        r0.putString(KEY_LABEL, this.mLabel);
        r0.putParcelable(KEY_PENDING_INTENT, this.mPendingIntent);
        r0.putInt(KEY_TARGET_TYPE, this.mTargetType);
        return r0;
    }

    static CustomContentAction fromBundle(Bundle r6) {
        if (r6.containsKey(KEY_ID) == true) goto L5;
        return null;
    L5:
        int r0 = r6.getInt(KEY_ID);
        String r1 = r6.getString(KEY_LABEL);
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return null;
    L9:
        if (Build.VERSION.SDK_INT < 33) goto L11;
        PendingIntent r3 = (PendingIntent) r6.getParcelable(KEY_PENDING_INTENT, PendingIntent.class);
    L12:
        if (r3 != null) goto L14;
        return null;
    L14:
        int r7 = r6.getInt(KEY_TARGET_TYPE, 0);
        if (r7 == 1) goto L20;
        if (r7 == 2) goto L20;
        return null;
    L20:
        return new CustomContentAction(r0, r1, r3, r7);
    L11:
        r3 = (PendingIntent) r6.getParcelable(KEY_PENDING_INTENT);
        goto L12
    }
}
