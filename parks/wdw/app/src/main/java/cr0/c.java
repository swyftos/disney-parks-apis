package cr0;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class c extends HashMap implements Map, b, d {
    private static final long serialVersionUID = -503443796854799292L;

    public static String b(String str) {
        return e.a(str);
    }

    public static String c(Map map) {
        StringWriter stringWriter = new StringWriter();
        try {
            e(map, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void e(Map map, Writer writer) throws IOException {
        if (map == null) {
            writer.write(BuildConfig.VERSION_NAME);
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

    @Override // cr0.d
    public void d(Writer writer) throws IOException {
        e(this, writer);
    }

    @Override // cr0.b
    public String toJSONString() {
        return c(this);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return toJSONString();
    }
}
