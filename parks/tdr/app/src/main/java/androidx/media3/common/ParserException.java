package androidx.media3.common;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ParserException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9831b;

    protected ParserException(String str, Throwable th, boolean z4, int i5) {
        super(str, th);
        this.f9830a = z4;
        this.f9831b = i5;
    }

    public static ParserException a(String str, Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    public static ParserException b(String str, Throwable th) {
        return new ParserException(str, th, true, 0);
    }

    public static ParserException c(String str) {
        return new ParserException(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f9830a + ", dataType=" + this.f9831b + "}";
    }
}
