package jp0;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends HashMap implements Map, b, d {
    private static final long serialVersionUID = -503443796854799292L;

    public static String b(String str) {
        return e.a(str);
    }

    public static String d(Map map) {
        StringWriter stringWriter = new StringWriter();
        try {
            h(map, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void h(Map map, Writer writer) throws IOException {
        if (map == null) {
            writer.write(AbstractJsonLexerKt.NULL);
            return;
        }
        writer.write(123);
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                writer.write(44);
            }
            writer.write(34);
            writer.write(b(String.valueOf(entry.getKey())));
            writer.write(34);
            writer.write(58);
            e.d(entry.getValue(), writer);
        }
        writer.write(125);
    }

    @Override // jp0.d
    public void c(Writer writer) throws IOException {
        h(this, writer);
    }

    @Override // jp0.b
    public String toJSONString() {
        return d(this);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return toJSONString();
    }
}
