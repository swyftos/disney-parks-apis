package gb0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes30.dex */
public class s {
    final int a;
    final n b;
    final int[][] c;
    final n[] d;
    final r e;
    final r f;
    final r g;
    final r h;

    public static final class b {
        private int a;
        private n b;
        private int[][] c;
        private n[] d;
        private r e;
        private r f;
        private r g;
        private r h;

        private boolean k(int i, int i2) {
            return (i | i2) == i;
        }

        private void l(int i, int i2) {
            int[][] iArr = new int[i2][];
            System.arraycopy(this.c, 0, iArr, 0, i);
            this.c = iArr;
            n[] nVarArr = new n[i2];
            System.arraycopy(this.d, 0, nVarArr, 0, i);
            this.d = nVarArr;
        }

        private void m() {
            this.b = new n();
            this.c = new int[10][];
            this.d = new n[10];
        }

        public b i(int[] iArr, n nVar) {
            int i = this.a;
            if (i == 0 || iArr.length == 0) {
                this.b = nVar;
            }
            if (i >= this.c.length) {
                l(i, i + 10);
            }
            int[][] iArr2 = this.c;
            int i2 = this.a;
            iArr2[i2] = iArr;
            this.d[i2] = nVar;
            this.a = i2 + 1;
            return this;
        }

        public s j() {
            if (this.a == 0) {
                return null;
            }
            return new s(this);
        }

        public b n(r rVar, int i) {
            if (k(i, 1)) {
                this.e = rVar;
            }
            if (k(i, 2)) {
                this.f = rVar;
            }
            if (k(i, 4)) {
                this.g = rVar;
            }
            if (k(i, 8)) {
                this.h = rVar;
            }
            return this;
        }

        public b(s sVar) {
            int i = sVar.a;
            this.a = i;
            this.b = sVar.b;
            int[][] iArr = sVar.c;
            int[][] iArr2 = new int[iArr.length][];
            this.c = iArr2;
            this.d = new n[sVar.d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(sVar.d, 0, this.d, 0, this.a);
            this.e = sVar.e;
            this.f = sVar.f;
            this.g = sVar.g;
            this.h = sVar.h;
        }

        public b(n nVar) {
            m();
            i(StateSet.WILD_CARD, nVar);
        }

        private b(Context context, int i) {
            int next;
            m();
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            s.g(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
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
                m();
            }
        }
    }

    public static s b(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).j();
        }
        return null;
    }

    private int e(int[] iArr) {
        int[][] iArr2 = this.c;
        for (int i = 0; i < this.a; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(b bVar, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, qa0.m.MaterialShape) : theme.obtainStyledAttributes(attributeSet, qa0.m.MaterialShape, 0, 0);
                n nVarM = n.b(context, typedArrayObtainAttributes.getResourceId(qa0.m.MaterialShape_shapeAppearance, 0), typedArrayObtainAttributes.getResourceId(qa0.m.MaterialShape_shapeAppearanceOverlay, 0)).m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != qa0.c.shapeAppearance && attributeNameResource != qa0.c.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                bVar.i(StateSet.trimStateSet(iArr, i), nVarM);
            }
        }
    }

    public static int h(int i) {
        int i2 = i & 5;
        return ((i & 10) >> 1) | (i2 << 1);
    }

    public n c(boolean z) {
        if (!z || (this.e == null && this.f == null && this.g == null && this.h == null)) {
            return this.b;
        }
        n.b bVarW = this.b.w();
        r rVar = this.e;
        if (rVar != null) {
            bVarW.E(rVar.e());
        }
        r rVar2 = this.f;
        if (rVar2 != null) {
            bVarW.I(rVar2.e());
        }
        r rVar3 = this.g;
        if (rVar3 != null) {
            bVarW.w(rVar3.e());
        }
        r rVar4 = this.h;
        if (rVar4 != null) {
            bVarW.A(rVar4.e());
        }
        return bVarW.m();
    }

    protected n d(int[] iArr) {
        int iE = e(iArr);
        if (iE < 0) {
            iE = e(StateSet.WILD_CARD);
        }
        if (this.e == null && this.f == null && this.g == null && this.h == null) {
            return this.d[iE];
        }
        n.b bVarW = this.d[iE].w();
        r rVar = this.e;
        if (rVar != null) {
            bVarW.E(rVar.d(iArr));
        }
        r rVar2 = this.f;
        if (rVar2 != null) {
            bVarW.I(rVar2.d(iArr));
        }
        r rVar3 = this.g;
        if (rVar3 != null) {
            bVarW.w(rVar3.d(iArr));
        }
        r rVar4 = this.h;
        if (rVar4 != null) {
            bVarW.A(rVar4.d(iArr));
        }
        return bVarW.m();
    }

    public boolean f() {
        r rVar;
        r rVar2;
        r rVar3;
        r rVar4;
        return this.a > 1 || ((rVar = this.e) != null && rVar.h()) || (((rVar2 = this.f) != null && rVar2.h()) || (((rVar3 = this.g) != null && rVar3.h()) || ((rVar4 = this.h) != null && rVar4.h())));
    }

    public b i() {
        return new b(this);
    }

    private s(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
    }
}
