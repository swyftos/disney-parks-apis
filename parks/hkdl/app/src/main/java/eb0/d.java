package eb0;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class d {
    public static d j(Bundle bundle) {
        return new f(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public abstract long a();

    public abstract int b();

    @Deprecated
    public abstract PendingIntent c();

    public abstract int d();

    public abstract int e();

    public abstract long f();

    abstract List g();

    abstract List h();

    abstract List i();
}
