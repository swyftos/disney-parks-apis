package hb0;

import fb0.w0;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class c {
    private static final w0 c = new w0("LocalTestingConfigParser");
    private final XmlPullParser a;
    private final h b = i.c();

    c(XmlPullParser xmlPullParser) {
        this.a = xmlPullParser;
    }

    public static i a(File file) {
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return i.a;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                final c cVar = new c(xmlPullParserNewPullParser);
                cVar.e("local-testing-config", new m() { // from class: hb0.l
                    @Override // hb0.m
                    public final void zza() throws XmlPullParserException, IOException {
                        this.a.d();
                    }
                });
                i iVarE = cVar.b.e();
                fileReader.close();
                return iVarE;
            } catch (Throwable th) {
                try {
                    fileReader.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e) {
            c.d("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e.getMessage());
            return i.a;
        }
    }

    public static /* synthetic */ void b(final c cVar) throws XmlPullParserException, IOException {
        for (int i = 0; i < cVar.a.getAttributeCount(); i++) {
            if ("defaultErrorCode".equals(cVar.a.getAttributeName(i))) {
                cVar.b.a(gb0.a.a(cVar.a.getAttributeValue(i)));
            }
        }
        cVar.e("split-install-error", new m() { // from class: hb0.j
            @Override // hb0.m
            public final void zza() throws XmlPullParserException {
                c.c(this.a);
            }
        });
    }

    public static /* synthetic */ void c(c cVar) throws XmlPullParserException {
        String attributeValue = null;
        String attributeValue2 = null;
        for (int i = 0; i < cVar.a.getAttributeCount(); i++) {
            if ("module".equals(cVar.a.getAttributeName(i))) {
                attributeValue = cVar.a.getAttributeValue(i);
            }
            if ("errorCode".equals(cVar.a.getAttributeName(i))) {
                attributeValue2 = cVar.a.getAttributeValue(i);
            }
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", "split-install-error"), cVar.a, null);
        }
        cVar.b.d().put(attributeValue, Integer.valueOf(gb0.a.a(attributeValue2)));
        while (cVar.a.next() != 3) {
        }
    }

    private final void e(String str, m mVar) throws XmlPullParserException, IOException {
        while (true) {
            int next = this.a.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (this.a.getEventType() == 2) {
                if (!this.a.getName().equals(str)) {
                    throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", str, this.a.getName()), this.a, null);
                }
                mVar.zza();
            }
        }
    }

    final /* synthetic */ void d() throws XmlPullParserException, IOException {
        e("split-install-errors", new m() { // from class: hb0.k
            @Override // hb0.m
            public final void zza() throws XmlPullParserException, IOException {
                c.b(this.a);
            }
        });
    }
}
