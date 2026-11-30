package gb0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes30.dex */
public class t {
    int a;
    private a b;
    int[][] c = new int[10][];
    a[] d = new a[10];

    public static class a {
        public b a;

        a(b bVar) {
            this.a = bVar;
        }
    }

    public static class b {
        c a;
        float b;

        b(c cVar, float f) {
            this.a = cVar;
            this.b = f;
        }

        public int a(int i) {
            float f;
            c cVar = this.a;
            if (cVar == c.PERCENT) {
                f = this.b * i;
            } else {
                if (cVar != c.PIXELS) {
                    return 0;
                }
                f = this.b;
            }
            return (int) f;
        }
    }

    public enum c {
        PERCENT,
        PIXELS
    }

    private void a(int[] iArr, a aVar) {
        int i = this.a;
        if (i == 0 || iArr.length == 0) {
            this.b = aVar;
        }
        if (i >= this.c.length) {
            f(i, i + 10);
        }
        int[][] iArr2 = this.c;
        int i2 = this.a;
        iArr2[i2] = iArr;
        this.d[i2] = aVar;
        this.a = i2 + 1;
    }

    public static t b(Context context, TypedArray typedArray, int i) {
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                t tVar = new t();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    tVar.h(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return tVar;
            } catch (Throwable th) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            return null;
        }
    }

    private b d(TypedArray typedArray, int i, b bVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new b(c.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new b(c.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bVar;
    }

    private void f(int i, int i2) {
        int[][] iArr = new int[i2][];
        System.arraycopy(this.c, 0, iArr, 0, i);
        this.c = iArr;
        a[] aVarArr = new a[i2];
        System.arraycopy(this.d, 0, aVarArr, 0, i);
        this.d = aVarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.c;
        for (int i = 0; i < this.a; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    private void h(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, qa0.m.StateListSizeChange) : theme.obtainStyledAttributes(attributeSet, qa0.m.StateListSizeChange, 0, 0);
                b bVarD = d(typedArrayObtainAttributes, qa0.m.StateListSizeChange_widthChange, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != qa0.c.widthChange) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                a(StateSet.trimStateSet(iArr, i), new a(bVarD));
            }
        }
    }

    public int c(int i) {
        float fMax;
        int i2 = -i;
        for (int i3 = 0; i3 < this.a; i3++) {
            b bVar = this.d[i3].a;
            c cVar = bVar.a;
            if (cVar == c.PIXELS) {
                fMax = Math.max(i2, bVar.b);
            } else {
                if (cVar == c.PERCENT) {
                    fMax = Math.max(i2, i * bVar.b);
                }
            }
            i2 = (int) fMax;
        }
        return i2;
    }

    public a e(int[] iArr) {
        int iG = g(iArr);
        if (iG < 0) {
            iG = g(StateSet.WILD_CARD);
        }
        return iG < 0 ? this.b : this.d[iG];
    }
}
