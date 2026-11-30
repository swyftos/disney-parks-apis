package bp;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lbp/v;", "", "<init>", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "a", "(Landroid/content/SharedPreferences;)V", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v {
    public static final v INSTANCE = new v();

    private v() {
    }

    public final void a(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (sharedPreferences.getInt("KEY_PREFERENCES_VERSION", 1) < 2) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.putInt("KEY_PREFERENCES_VERSION", 2);
            editorEdit.apply();
        }
    }
}
