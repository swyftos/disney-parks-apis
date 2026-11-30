package u90;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class a {
    public float a(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
    }
}
