package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.s;
import androidx.core.app.NotificationCompat;
import androidx.core.view.v;
import i.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f1113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f1114f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f1115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f1116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f1117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1118d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f1119c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f1120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1121b;

        public a(Object obj, String str) {
            this.f1120a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1121b = cls.getMethod(str, f1119c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1121b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1121b.invoke(this.f1120a, menuItem)).booleanValue();
                }
                this.f1121b.invoke(this.f1120a, menuItem);
                return true;
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f1122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1127f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1128g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1129h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1130i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1131j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f1132k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f1133l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1134m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f1135n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1136o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f1137p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1138q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f1139r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1140s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1141t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f1142u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1143v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f1144w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f1145x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f1146y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f1147z;

        public b(Menu menu) {
            this.f1122a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f1117c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f1140s).setVisible(this.f1141t).setEnabled(this.f1142u).setCheckable(this.f1139r >= 1).setTitleCondensed(this.f1133l).setIcon(this.f1134m);
            int i6 = this.f1143v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f1147z != null) {
                if (g.this.f1117c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1147z));
            }
            if (this.f1139r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    ((androidx.appcompat.view.menu.h) menuItem).t(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).h(true);
                }
            }
            String str = this.f1145x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1113e, g.this.f1115a));
                z5 = true;
            }
            int i7 = this.f1144w;
            if (i7 > 0 && !z5) {
                menuItem.setActionView(i7);
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                v.a(menuItem, bVar);
            }
            v.c(menuItem, this.B);
            v.g(menuItem, this.C);
            v.b(menuItem, this.f1135n, this.f1136o);
            v.f(menuItem, this.f1137p, this.f1138q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                v.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                v.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f1129h = true;
            i(this.f1122a.add(this.f1123b, this.f1130i, this.f1131j, this.f1132k));
        }

        public SubMenu b() {
            this.f1129h = true;
            SubMenu subMenuAddSubMenu = this.f1122a.addSubMenu(this.f1123b, this.f1130i, this.f1131j, this.f1132k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1129h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f1117c.obtainStyledAttributes(attributeSet, j.f12358o1);
            this.f1123b = typedArrayObtainStyledAttributes.getResourceId(j.f12368q1, 0);
            this.f1124c = typedArrayObtainStyledAttributes.getInt(j.f12378s1, 0);
            this.f1125d = typedArrayObtainStyledAttributes.getInt(j.f12383t1, 0);
            this.f1126e = typedArrayObtainStyledAttributes.getInt(j.f12388u1, 0);
            this.f1127f = typedArrayObtainStyledAttributes.getBoolean(j.f12373r1, true);
            this.f1128g = typedArrayObtainStyledAttributes.getBoolean(j.f12363p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            h0 h0VarU = h0.u(g.this.f1117c, attributeSet, j.f12393v1);
            this.f1130i = h0VarU.n(j.f12408y1, 0);
            this.f1131j = (h0VarU.k(j.B1, this.f1124c) & (-65536)) | (h0VarU.k(j.C1, this.f1125d) & 65535);
            this.f1132k = h0VarU.p(j.D1);
            this.f1133l = h0VarU.p(j.E1);
            this.f1134m = h0VarU.n(j.f12398w1, 0);
            this.f1135n = c(h0VarU.o(j.F1));
            this.f1136o = h0VarU.k(j.M1, NotificationCompat.FLAG_BUBBLE);
            this.f1137p = c(h0VarU.o(j.G1));
            this.f1138q = h0VarU.k(j.Q1, NotificationCompat.FLAG_BUBBLE);
            if (h0VarU.s(j.H1)) {
                this.f1139r = h0VarU.a(j.H1, false) ? 1 : 0;
            } else {
                this.f1139r = this.f1126e;
            }
            this.f1140s = h0VarU.a(j.f12413z1, false);
            this.f1141t = h0VarU.a(j.A1, this.f1127f);
            this.f1142u = h0VarU.a(j.f12403x1, this.f1128g);
            this.f1143v = h0VarU.k(j.R1, -1);
            this.f1147z = h0VarU.o(j.I1);
            this.f1144w = h0VarU.n(j.J1, 0);
            this.f1145x = h0VarU.o(j.L1);
            String strO = h0VarU.o(j.K1);
            this.f1146y = strO;
            if (strO != null && this.f1144w == 0 && this.f1145x == null) {
                this.A = (androidx.core.view.b) e(strO, g.f1114f, g.this.f1116b);
            } else {
                this.A = null;
            }
            this.B = h0VarU.p(j.N1);
            this.C = h0VarU.p(j.S1);
            if (h0VarU.s(j.P1)) {
                this.E = s.e(h0VarU.k(j.P1, -1), this.E);
            } else {
                this.E = null;
            }
            if (h0VarU.s(j.O1)) {
                this.D = h0VarU.c(j.O1);
            } else {
                this.D = null;
            }
            h0VarU.x();
            this.f1129h = false;
        }

        public void h() {
            this.f1123b = 0;
            this.f1124c = 0;
            this.f1125d = 0;
            this.f1126e = 0;
            this.f1127f = true;
            this.f1128g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f1113e = clsArr;
        f1114f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1117c = context;
        Object[] objArr = {context};
        this.f1115a = objArr;
        this.f1116b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z5 = false;
        boolean z6 = false;
        String str = null;
        while (!z5) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z6 && name2.equals(str)) {
                        z6 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z5 = true;
                    }
                }
            } else if (!z6) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z6 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f1118d == null) {
            this.f1118d = a(this.f1117c);
        }
        return this.f1118d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof p4.a)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z5 = false;
        try {
            try {
                layout = this.f1117c.getResources().getLayout(i6);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.f) {
                    androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) menu;
                    if (fVar.F()) {
                        fVar.e0();
                        z5 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z5) {
                    ((androidx.appcompat.view.menu.f) menu).d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            } catch (XmlPullParserException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } catch (Throwable th) {
            if (z5) {
                ((androidx.appcompat.view.menu.f) menu).d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
