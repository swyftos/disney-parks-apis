package bb0;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class a extends ApiException {
    public a(int i) {
        super(new Status(i, String.format(Locale.getDefault(), "Review Error(%d): %s", Integer.valueOf(i), db0.a.a(i))));
    }
}
