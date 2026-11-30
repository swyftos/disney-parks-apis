package cr0;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.disney.wdpro.my_plans_ui.adapter.ResortDelegateAdapter;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        b(str, sb);
        return sb.toString();
    }

    static void b(String str, StringBuilder sb) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        sb.append("\\b");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    default:
                        if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                            sb.append(cCharAt);
                        } else {
                            String hexString = Integer.toHexString(cCharAt);
                            sb.append(ResortDelegateAdapter.UNICODE_PREFIX);
                            for (int i2 = 0; i2 < 4 - hexString.length(); i2++) {
                                sb.append('0');
                            }
                            sb.append(hexString.toUpperCase());
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
    }

    public static String c(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            d(obj, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void d(Object obj, Writer writer) throws IOException {
        if (obj == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (obj instanceof String) {
            writer.write(34);
            writer.write(a((String) obj));
            writer.write(34);
            return;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.isInfinite() || d.isNaN()) {
                writer.write(BuildConfig.VERSION_NAME);
                return;
            } else {
                writer.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Float) {
            Float f = (Float) obj;
            if (f.isInfinite() || f.isNaN()) {
                writer.write(BuildConfig.VERSION_NAME);
                return;
            } else {
                writer.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Number) {
            writer.write(obj.toString());
            return;
        }
        if (obj instanceof Boolean) {
            writer.write(obj.toString());
            return;
        }
        if (obj instanceof d) {
            ((d) obj).d(writer);
            return;
        }
        if (obj instanceof b) {
            writer.write(((b) obj).toJSONString());
            return;
        }
        if (obj instanceof Map) {
            c.e((Map) obj, writer);
            return;
        }
        if (obj instanceof Collection) {
            a.e((Collection) obj, writer);
            return;
        }
        if (obj instanceof byte[]) {
            a.f((byte[]) obj, writer);
            return;
        }
        if (obj instanceof short[]) {
            a.p((short[]) obj, writer);
            return;
        }
        if (obj instanceof int[]) {
            a.j((int[]) obj, writer);
            return;
        }
        if (obj instanceof long[]) {
            a.k((long[]) obj, writer);
            return;
        }
        if (obj instanceof float[]) {
            a.i((float[]) obj, writer);
            return;
        }
        if (obj instanceof double[]) {
            a.h((double[]) obj, writer);
            return;
        }
        if (obj instanceof boolean[]) {
            a.r((boolean[]) obj, writer);
            return;
        }
        if (obj instanceof char[]) {
            a.g((char[]) obj, writer);
        } else if (obj instanceof Object[]) {
            a.o((Object[]) obj, writer);
        } else {
            d(obj.toString(), writer);
        }
    }
}
