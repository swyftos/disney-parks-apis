package l4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f18095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f18096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18097c;

    private d(Shader shader, ColorStateList colorStateList, int i6) {
        this.f18095a = shader;
        this.f18096b = colorStateList;
        this.f18097c = i6;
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
        return this.f18097c;
    }

    public Shader f() {
        return this.f18095a;
    }

    public boolean h() {
        return this.f18095a != null;
    }

    public boolean i() {
        ColorStateList colorStateList;
        return this.f18095a == null && (colorStateList = this.f18096b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (!i()) {
            return false;
        }
        ColorStateList colorStateList = this.f18096b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f18097c) {
            return false;
        }
        this.f18097c = colorForState;
        return true;
    }

    public void k(int i6) {
        this.f18097c = i6;
    }

    public boolean l() {
        return h() || this.f18097c != 0;
    }
}
