package l4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f17449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f17450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17451c;

    private d(Shader shader, ColorStateList colorStateList, int i6) {
        this.f17449a = shader;
        this.f17450b = colorStateList;
        this.f17451c = i6;
    }

    private static d a(Resources resources, int i6, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i6);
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
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return d(f.b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return c(c.b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    static d b(int i6) {
        return new d(null, null, i6);
    }

    static d c(ColorStateList colorStateList) {
        return new d(null, colorStateList, colorStateList.getDefaultColor());
    }

    static d d(Shader shader) {
        return new d(shader, null, 0);
    }

    public static d g(Resources resources, int i6, Resources.Theme theme) {
        try {
            return a(resources, i6, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    public int e() {
        return this.f17451c;
    }

    public Shader f() {
        return this.f17449a;
    }

    public boolean h() {
        return this.f17449a != null;
    }

    public boolean i() {
        ColorStateList colorStateList;
        return this.f17449a == null && (colorStateList = this.f17450b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (!i()) {
            return false;
        }
        ColorStateList colorStateList = this.f17450b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f17451c) {
            return false;
        }
        this.f17451c = colorForState;
        return true;
    }

    public void k(int i6) {
        this.f17451c = i6;
    }

    public boolean l() {
        return h() || this.f17451c != 0;
    }
}
