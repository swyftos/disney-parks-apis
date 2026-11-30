package jd0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.sdkinternal.i;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class b {
    private static final GmsLogger b = new GmsLogger("ModelFileHelper", "");
    public static final String c = String.format("com.google.mlkit.%s.models", "translate");
    public static final String d = String.format("com.google.mlkit.%s.models", "custom");
    static final String e = String.format("com.google.mlkit.%s.models", "base");
    private final i a;

    public b(i iVar) {
        this.a = iVar;
    }
}
