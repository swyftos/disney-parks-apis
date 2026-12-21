package bo.app;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class v1 {
    public static final v1 a = new v1();
    private static final int b = (int) TimeUnit.SECONDS.toMillis(5);
    private static j2 c;

    private v1() {
    }

    public static final j2 a() {
        j2 j2Var = c;
        return j2Var == null ? new j3(new u1(b)) : j2Var;
    }
}
