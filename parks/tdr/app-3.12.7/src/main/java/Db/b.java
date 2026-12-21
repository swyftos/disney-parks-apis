package Db;

import Eb.C0797d;
import Pa.f;
import java.io.EOFException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: utf8.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LEb/d;", "", "a", "(LEb/d;)Z", "okhttp-logging-interceptor"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b {
    public static final boolean a(C0797d c0797d) {
        C4448t.f(c0797d, "<this>");
        try {
            C0797d c0797d2 = new C0797d();
            c0797d.c0(c0797d2, 0L, f.f(c0797d.getSize(), 64L));
            for (int i10 = 0; i10 < 16 && !c0797d2.u0(); i10++) {
                int iZ0 = c0797d2.Z0();
                if (Character.isISOControl(iZ0) && !Character.isWhitespace(iZ0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
