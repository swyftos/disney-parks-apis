package b7;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class m1 extends e6.w {
    public final Uri c;
    public final com.google.common.collect.y0<j7.r0> d;

    public m1(String str, Uri uri, List<? extends j7.r0> list) {
        super(str, null, false, 1);
        this.c = uri;
        this.d = com.google.common.collect.y0.s(list);
    }

    @Override // e6.w, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.d.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + this.d;
    }
}
