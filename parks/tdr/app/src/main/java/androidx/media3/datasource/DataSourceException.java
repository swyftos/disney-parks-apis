package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9937a;

    public DataSourceException(int i5) {
        this.f9937a = i5;
    }

    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f9937a == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(Throwable th, int i5) {
        super(th);
        this.f9937a = i5;
    }

    public DataSourceException(String str, int i5) {
        super(str);
        this.f9937a = i5;
    }

    public DataSourceException(String str, Throwable th, int i5) {
        super(str, th);
        this.f9937a = i5;
    }
}
