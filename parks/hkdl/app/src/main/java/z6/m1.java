package z6;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class m1 extends x5.w {
    public final Uri c;
    public final com.google.common.collect.j0<e7.r0> d;

    public m1(String str, Uri uri, List<? extends e7.r0> list) {
        super(str, (Throwable) null, false, 1);
        this.c = uri;
        this.d = com.google.common.collect.j0.q(list);
    }

    public String getMessage() {
        String message = super.getMessage();
        if (this.d.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + this.d;
    }
}
