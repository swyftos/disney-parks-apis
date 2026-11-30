package apptentive.com.android.platform;

import kotlin.Metadata;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransport;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: AndroidSharedPrefDataStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\fJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH&¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/platform/AndroidSharedPrefDataStore;", "", "", JingleFileTransferChild.ELEMENT, "", JingleS5BTransport.ATTR_MODE, "", "deleteSharedPrefForSDK", "(Ljava/lang/String;I)V", "keyEntry", "defaultValue", "getString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getNullableString", "", "getBoolean", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "getInt", "(Ljava/lang/String;Ljava/lang/String;I)I", "value", "putString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "putBoolean", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "getLong", "(Ljava/lang/String;Ljava/lang/String;J)J", "putLong", "(Ljava/lang/String;Ljava/lang/String;J)V", "containsKey", "(Ljava/lang/String;Ljava/lang/String;)Z", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AndroidSharedPrefDataStore {
    boolean containsKey(String file, String keyEntry);

    void deleteSharedPrefForSDK(String file, int mode);

    boolean getBoolean(String file, String keyEntry, boolean defaultValue);

    int getInt(String file, String keyEntry, int defaultValue);

    long getLong(String file, String keyEntry, long defaultValue);

    String getNullableString(String file, String keyEntry, String defaultValue);

    String getString(String file, String keyEntry, String defaultValue);

    void putBoolean(String file, String keyEntry, boolean value);

    void putLong(String file, String keyEntry, long value);

    void putString(String file, String keyEntry, String value);

    /* JADX INFO: compiled from: AndroidSharedPrefDataStore.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ String getString$default(AndroidSharedPrefDataStore androidSharedPrefDataStore, String str, String str2, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            return androidSharedPrefDataStore.getString(str, str2, str3);
        }

        public static /* synthetic */ boolean getBoolean$default(AndroidSharedPrefDataStore androidSharedPrefDataStore, String str, String str2, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoolean");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return androidSharedPrefDataStore.getBoolean(str, str2, z);
        }

        public static /* synthetic */ int getInt$default(AndroidSharedPrefDataStore androidSharedPrefDataStore, String str, String str2, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInt");
            }
            if ((i2 & 4) != 0) {
                i = -1;
            }
            return androidSharedPrefDataStore.getInt(str, str2, i);
        }
    }
}
