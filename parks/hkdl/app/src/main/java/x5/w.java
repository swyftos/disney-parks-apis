package x5;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class w extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23407b;

    protected w(String str, Throwable th, boolean z6, int i6) {
        super(str, th);
        this.f23406a = z6;
        this.f23407b = i6;
    }

    public static w a(String str, Throwable th) {
        return new w(str, th, true, 1);
    }

    public static w b(String str, Throwable th) {
        return new w(str, th, true, 0);
    }

    public static w c(String str, Throwable th) {
        return new w(str, th, true, 4);
    }

    public static w d(String str, Throwable th) {
        return new w(str, th, false, 4);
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
            str = "";
        }
        sb.append(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.f23406a);
        sb.append(", dataType=");
        sb.append(this.f23407b);
        sb.append("}");
        return sb.toString();
    }
}
