package com.newrelic.com.google.gson;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static k a(ii0.a aVar) throws t, l {
        boolean zU = aVar.U();
        aVar.S0(true);
        try {
            try {
                k kVarA = di0.l.a(aVar);
                aVar.S0(zU);
                return kVarA;
            } catch (OutOfMemoryError e) {
                throw new o("Failed parsing JSON source: " + aVar + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new o("Failed parsing JSON source: " + aVar + " to Json", e2);
            }
        } catch (Throwable th) {
            aVar.S0(zU);
            throw th;
        }
    }

    public static k b(Reader reader) throws t, l {
        try {
            ii0.a aVar = new ii0.a(reader);
            k kVarA = a(aVar);
            if (!kVarA.l() && aVar.z0() != ii0.b.END_DOCUMENT) {
                throw new t("Did not consume the entire document.");
            }
            return kVarA;
        } catch (ii0.d e) {
            throw new t(e);
        } catch (IOException e2) {
            throw new l(e2);
        } catch (NumberFormatException e3) {
            throw new t(e3);
        }
    }

    public static k c(String str) throws t {
        return b(new StringReader(str));
    }
}
