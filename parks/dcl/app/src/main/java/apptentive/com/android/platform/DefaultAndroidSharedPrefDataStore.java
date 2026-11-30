package apptentive.com.android.platform;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransport;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: DefaultAndroidSharedPrefDataStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lapptentive/com/android/platform/DefaultAndroidSharedPrefDataStore;", "Lapptentive/com/android/platform/AndroidSharedPrefDataStore;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", JingleFileTransferChild.ELEMENT, "", JingleS5BTransport.ATTR_MODE, "", "deleteSharedPrefForSDK", "(Ljava/lang/String;I)V", "keyEntry", "", "containsKey", "(Ljava/lang/String;Ljava/lang/String;)Z", "defaultValue", "getBoolean", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "getInt", "(Ljava/lang/String;Ljava/lang/String;I)I", "getString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getNullableString", "", "getLong", "(Ljava/lang/String;Ljava/lang/String;J)J", "value", "putBoolean", "(Ljava/lang/String;Ljava/lang/String;Z)V", "putString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "putLong", "(Ljava/lang/String;Ljava/lang/String;J)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultAndroidSharedPrefDataStore implements AndroidSharedPrefDataStore {
    private final Context context;

    public DefaultAndroidSharedPrefDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public void deleteSharedPrefForSDK(String file, int mode) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (this.context.getSharedPreferences(file, mode) != null) {
            this.context.getSharedPreferences(file, 0).edit().clear().apply();
        }
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public boolean containsKey(String file, String keyEntry) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        return this.context.getSharedPreferences(file, 0).contains(keyEntry);
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public boolean getBoolean(String file, String keyEntry, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        return this.context.getSharedPreferences(file, 0).getBoolean(keyEntry, defaultValue);
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public int getInt(String file, String keyEntry, int defaultValue) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        return this.context.getSharedPreferences(file, 0).getInt(keyEntry, defaultValue);
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public String getString(String file, String keyEntry, String defaultValue) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = this.context.getSharedPreferences(file, 0).getString(keyEntry, defaultValue);
        return string == null ? "" : string;
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public String getNullableString(String file, String keyEntry, String defaultValue) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        return this.context.getSharedPreferences(file, 0).getString(keyEntry, defaultValue);
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public long getLong(String file, String keyEntry, long defaultValue) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        return this.context.getSharedPreferences(file, 0).getLong(keyEntry, defaultValue);
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public void putBoolean(String file, String keyEntry, boolean value) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        this.context.getSharedPreferences(file, 0).edit().putBoolean(keyEntry, value).apply();
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public void putString(String file, String keyEntry, String value) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        this.context.getSharedPreferences(file, 0).edit().putString(keyEntry, value).apply();
    }

    @Override // apptentive.com.android.platform.AndroidSharedPrefDataStore
    public void putLong(String file, String keyEntry, long value) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(keyEntry, "keyEntry");
        this.context.getSharedPreferences(file, 0).edit().putLong(keyEntry, value).apply();
    }
}
