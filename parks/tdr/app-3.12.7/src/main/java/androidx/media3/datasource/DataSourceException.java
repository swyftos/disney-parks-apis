package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19289a;

    public DataSourceException(int i10) {
        this.f19289a = i10;
    }

    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f19289a == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(Throwable th, int i10) {
        super(th);
        this.f19289a = i10;
    }

    public DataSourceException(String str, int i10) {
        super(str);
        this.f19289a = i10;
    }

    public DataSourceException(String str, Throwable th, int i10) {
        super(str, th);
        this.f19289a = i10;
    }
}
