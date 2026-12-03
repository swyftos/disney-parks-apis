package p047q6;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p053s6.l;
import p064v6.a;
import p064v6.b;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class n {
    public static k a(Reader reader) throws JsonSyntaxException, JsonIOException {
        try {
            a aVar = new a(reader);
            k kVarB = b(aVar);
            if (!kVarB.n() && aVar.U0() != b.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return kVarB;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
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
            } catch (OutOfMemoryError e) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new JsonParseException("Failed parsing JSON source: " + aVar + " to Json", e2);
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
