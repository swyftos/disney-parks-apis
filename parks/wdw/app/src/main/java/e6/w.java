package e6;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class w extends IOException {
    public final boolean a;
    public final int b;

    protected w(String str, Throwable th2, boolean z, int i) {
        super(str, th2);
        this.a = z;
        this.b = i;
    }

    public static w a(String str, Throwable th2) {
        return new w(str, th2, true, 1);
    }

    public static w b(String str, Throwable th2) {
        return new w(str, th2, true, 0);
    }

    public static w c(String str, Throwable th2) {
        return new w(str, th2, true, 4);
    }

    public static w d(String str, Throwable th2) {
        return new w(str, th2, false, 4);
    }

    public static w e(String str) {
        return new w(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        if (message != null) {
            str = message + " ";
        } else {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        }
        sb.append(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
