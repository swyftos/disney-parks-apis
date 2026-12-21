package p165m6;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p190o6.l;
import p229r6.a;
import p229r6.b;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class n {
    public static k a(Reader reader) throws JsonSyntaxException, JsonIOException {
        try {
            a aVar = new a(reader);
            k kVarB = b(aVar);
            if (!kVarB.n() && aVar.N0() != b.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return kVarB;
        } catch (MalformedJsonException e10) {
            throw new JsonSyntaxException(e10);
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        } catch (NumberFormatException e12) {
            throw new JsonSyntaxException(e12);
        }
    }

    public static k b(a aVar) throws JsonSyntaxException, JsonIOException {
        boolean zT = aVar.T();
        aVar.Z0(true);
        try {
            try {
                k kVarA = l.a(aVar);
                aVar.Z0(zT);
                return kVarA;
            } catch (OutOfMemoryError e10) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e10);
            } catch (StackOverflowError e11) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e11);
            }
        } catch (Throwable th) {
            aVar.Z0(zT);
            throw th;
        }
    }

    public static k c(String str) throws JsonSyntaxException {
        return a(new StringReader(str));
    }
}
