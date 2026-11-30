package ld;

import java.io.File;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public interface j {

    public enum a {
        PHONE,
        TABLET,
        WATCH,
        UNKNOWN
    }

    public interface b {
        int a();

        int b();
    }

    String a();

    String b();

    String c();

    String d();

    String e();

    Locale f();

    String g();

    InputStream getAsset(String str);

    String getDevice();

    a getDeviceType();

    String h();

    String i();

    b j();

    String k();

    String l();

    String m();

    Locale n();

    int o();

    String p();

    String q();

    String r();

    File s();

    String t();

    String u();

    String v(String str);
}
