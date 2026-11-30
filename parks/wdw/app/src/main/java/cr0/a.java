package cr0;

import com.disney.wdpro.my_plans_ui.BuildConfig;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public class a extends ArrayList implements b, d {
    private static final long serialVersionUID = 3957988303675231981L;

    public static String a(Collection collection) {
        StringWriter stringWriter = new StringWriter();
        try {
            e(collection, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void e(Collection collection, Writer writer) throws IOException {
        if (collection == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        writer.write(91);
        boolean z = true;
        for (Object obj : collection) {
            if (z) {
                z = false;
            } else {
                writer.write(44);
            }
            if (obj == null) {
                writer.write(BuildConfig.VERSION_NAME);
            } else {
                e.d(obj, writer);
            }
        }
        writer.write(93);
    }

    public static void f(byte[] bArr, Writer writer) throws IOException {
        if (bArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (bArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf((int) bArr[0]));
        for (int i = 1; i < bArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf((int) bArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void g(char[] cArr, Writer writer) throws IOException {
        if (cArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (cArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write("[\"");
        writer.write(e.a(String.valueOf(cArr[0])));
        for (int i = 1; i < cArr.length; i++) {
            writer.write("\",\"");
            writer.write(e.a(String.valueOf(cArr[i])));
        }
        writer.write("\"]");
    }

    public static void h(double[] dArr, Writer writer) throws IOException {
        if (dArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (dArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf(dArr[0]));
        for (int i = 1; i < dArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf(dArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void i(float[] fArr, Writer writer) throws IOException {
        if (fArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (fArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf(fArr[0]));
        for (int i = 1; i < fArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf(fArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void j(int[] iArr, Writer writer) throws IOException {
        if (iArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (iArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf(iArr[0]));
        for (int i = 1; i < iArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf(iArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void k(long[] jArr, Writer writer) throws IOException {
        if (jArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (jArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf(jArr[0]));
        for (int i = 1; i < jArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf(jArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void o(Object[] objArr, Writer writer) throws IOException {
        if (objArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (objArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        e.d(objArr[0], writer);
        for (int i = 1; i < objArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            e.d(objArr[i], writer);
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void p(short[] sArr, Writer writer) throws IOException {
        if (sArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (sArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf((int) sArr[0]));
        for (int i = 1; i < sArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf((int) sArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    public static void r(boolean[] zArr, Writer writer) throws IOException {
        if (zArr == null) {
            writer.write(BuildConfig.VERSION_NAME);
            return;
        }
        if (zArr.length == 0) {
            writer.write("[]");
            return;
        }
        writer.write(EADetailsManagerImpl.OPENING_TOKEN);
        writer.write(String.valueOf(zArr[0]));
        for (int i = 1; i < zArr.length; i++) {
            writer.write(MyPlansAnalytics.COMMA_SEPARATOR);
            writer.write(String.valueOf(zArr[i]));
        }
        writer.write(EADetailsManagerImpl.CLOSING_TOKEN);
    }

    @Override // cr0.d
    public void d(Writer writer) throws IOException {
        e(this, writer);
    }

    @Override // cr0.b
    public String toJSONString() {
        return a(this);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return toJSONString();
    }
}
