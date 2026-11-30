package j3;

import android.text.Editable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0019\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ7\u0010\u0018\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001f\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b!\u0010\rJ\u0010\u0010\"\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\"\u0010\rJ0\u0010$\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u00132\u000e\u0010#\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b&\u0010'J0\u0010+\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010(0(2\u0006\u0010#\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b+\u0010,J0\u0010-\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010(0(2\u0006\u0010#\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b-\u0010,J0\u0010.\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u00132\u000e\u0010#\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b.\u0010%J \u0010/\u001a\u00020\t2\u000e\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001¢\u0006\u0004\b/\u0010'R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00101R\u0016\u00103\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00105¨\u00067"}, d2 = {"Lj3/h;", "Lorg/xml/sax/ContentHandler;", "contentHandler", "Landroid/text/Editable;", "output", "<init>", "(Lorg/xml/sax/ContentHandler;Landroid/text/Editable;)V", "Lorg/xml/sax/Attributes;", "attributes", "", "c", "(Lorg/xml/sax/Attributes;)V", "b", "()V", "g", "f", "e", "d", "a", "", "uri", "localName", "qName", "atts", "startElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V", "endElement", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/xml/sax/Locator;", "kotlin.jvm.PlatformType", "p0", "setDocumentLocator", "(Lorg/xml/sax/Locator;)V", "startDocument", "endDocument", "p1", "startPrefixMapping", "(Ljava/lang/String;Ljava/lang/String;)V", "endPrefixMapping", "(Ljava/lang/String;)V", "", "", "p2", "characters", "([CII)V", "ignorableWhitespace", "processingInstruction", "skippedEntity", "Lorg/xml/sax/ContentHandler;", "Landroid/text/Editable;", "I", "bulletIndentation", "Lj3/l;", "Lj3/l;", "currentBulletSpan", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtml.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/AnnotationContentHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,378:1\n1#2:379\n3829#3:380\n4344#3,2:381\n35#4,5:383\n*S KotlinDebug\n*F\n+ 1 Html.android.kt\nandroidx/compose/ui/text/AnnotationContentHandler\n*L\n308#1:380\n308#1:381,2\n309#1:383,5\n*E\n"})
final class h implements ContentHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ContentHandler contentHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Editable output;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int bulletIndentation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private BulletSpanWithLevel currentBulletSpan;

    public h(@NotNull ContentHandler contentHandler, @NotNull Editable editable) {
        this.contentHandler = contentHandler;
        this.output = editable;
    }

    private final void a() {
        BulletSpanWithLevel bulletSpanWithLevel = this.currentBulletSpan;
        if (bulletSpanWithLevel != null) {
            this.output.setSpan(bulletSpanWithLevel, bulletSpanWithLevel.getStart(), this.output.length(), 33);
        }
        this.currentBulletSpan = null;
    }

    private final void b() {
        Editable editable = this.output;
        Object[] spans = editable.getSpans(0, editable.length(), i.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (this.output.getSpanFlags((i) obj) == 17) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = (i) arrayList.get(i6);
            int spanStart = this.output.getSpanStart(iVar);
            int length = this.output.length();
            this.output.removeSpan(iVar);
            if (spanStart != length) {
                this.output.setSpan(iVar, spanStart, length, 33);
            }
        }
    }

    private final void c(Attributes attributes) {
        int length = attributes.getLength();
        for (int i6 = 0; i6 < length; i6++) {
            String localName = attributes.getLocalName(i6);
            if (localName == null) {
                localName = "";
            }
            String value = attributes.getValue(i6);
            String str = value != null ? value : "";
            if (localName.length() > 0 && str.length() > 0) {
                int length2 = this.output.length();
                this.output.setSpan(new i(localName, str), length2, length2, 17);
            }
        }
    }

    private final void d() {
        a();
    }

    private final void e() {
        a();
        this.currentBulletSpan = new BulletSpanWithLevel(Bullet.INSTANCE.a(), this.bulletIndentation, this.output.length());
    }

    private final void f() {
        a();
        this.bulletIndentation--;
    }

    private final void g() {
        a();
        this.bulletIndentation++;
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] p6, int p7, int p8) throws SAXException {
        this.contentHandler.characters(p6, p7, p8);
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.contentHandler.endDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(@Nullable String uri, @Nullable String localName, @Nullable String qName) throws SAXException {
        if (localName != null) {
            int iHashCode = localName.hashCode();
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && localName.equals("ul")) {
                        f();
                        return;
                    }
                } else if (localName.equals("li")) {
                    d();
                    return;
                }
            } else if (localName.equals("annotation")) {
                b();
                return;
            }
        }
        this.contentHandler.endElement(uri, localName, qName);
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String p6) throws SAXException {
        this.contentHandler.endPrefixMapping(p6);
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] p6, int p7, int p8) throws SAXException {
        this.contentHandler.ignorableWhitespace(p6, p7, p8);
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(String p6, String p7) throws SAXException {
        this.contentHandler.processingInstruction(p6, p7);
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator p6) {
        this.contentHandler.setDocumentLocator(p6);
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String p6) throws SAXException {
        this.contentHandler.skippedEntity(p6);
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.contentHandler.startDocument();
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(@Nullable String uri, @Nullable String localName, @Nullable String qName, @Nullable Attributes atts) throws SAXException {
        if (localName != null) {
            int iHashCode = localName.hashCode();
            if (iHashCode != -1555043537) {
                if (iHashCode != 3453) {
                    if (iHashCode == 3735 && localName.equals("ul")) {
                        g();
                        return;
                    }
                } else if (localName.equals("li")) {
                    e();
                    return;
                }
            } else if (localName.equals("annotation")) {
                if (atts != null) {
                    c(atts);
                    return;
                }
                return;
            }
        }
        this.contentHandler.startElement(uri, localName, qName, atts);
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String p6, String p7) throws SAXException {
        this.contentHandler.startPrefixMapping(p6, p7);
    }
}
