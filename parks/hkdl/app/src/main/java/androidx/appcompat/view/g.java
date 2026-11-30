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
import androidx.core.view.u;
import i.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f1193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f1194f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f1195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f1196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f1197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1198d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f1199c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f1200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1201b;

        public a(Object obj, String str) {
            this.f1200a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1201b = cls.getMethod(str, f1199c);
            } catch (Exception e7) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e7);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1201b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1201b.invoke(this.f1200a, menuItem)).booleanValue();
                }
                this.f1201b.invoke(this.f1200a, menuItem);
                return true;
            } catch (Exception e7) {
                throw new RuntimeException(e7);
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
        private Menu f1202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1211j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f1212k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f1213l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1214m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f1215n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1216o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f1217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1218q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f1219r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1220s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1221t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f1222u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1223v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f1224w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f1225x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f1226y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f1227z;

        public b(Menu menu) {
            this.f1202a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, g.this.f1197c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z6 = false;
            menuItem.setChecked(this.f1220s).setVisible(this.f1221t).setEnabled(this.f1222u).setCheckable(this.f1219r >= 1).setTitleCondensed(this.f1213l).setIcon(this.f1214m);
            int i6 = this.f1223v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f1227z != null) {
                if (g.this.f1197c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1227z));
            }
            if (this.f1219r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    ((androidx.appcompat.view.menu.h) menuItem).t(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).h(true);
                }
            }
            String str = this.f1225x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1193e, g.this.f1195a));
                z6 = true;
            }
            int i7 = this.f1224w;
            if (i7 > 0 && !z6) {
                menuItem.setActionView(i7);
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                u.a(menuItem, bVar);
            }
            u.c(menuItem, this.B);
            u.g(menuItem, this.C);
            u.b(menuItem, this.f1215n, this.f1216o);
            u.f(menuItem, this.f1217p, this.f1218q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                u.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                u.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f1209h = true;
            i(this.f1202a.add(this.f1203b, this.f1210i, this.f1211j, this.f1212k));
        }

        public SubMenu b() {
            this.f1209h = true;
            SubMenu subMenuAddSubMenu = this.f1202a.addSubMenu(this.f1203b, this.f1210i, this.f1211j, this.f1212k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1209h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f1197c.obtainStyledAttributes(attributeSet, j.f16973o1);
            this.f1203b = typedArrayObtainStyledAttributes.getResourceId(j.f16983q1, 0);
            this.f1204c = typedArrayObtainStyledAttributes.getInt(j.f16993s1, 0);
            this.f1205d = typedArrayObtainStyledAttributes.getInt(j.f16998t1, 0);
            this.f1206e = typedArrayObtainStyledAttributes.getInt(j.f17003u1, 0);
            this.f1207f = typedArrayObtainStyledAttributes.getBoolean(j.f16988r1, true);
            this.f1208g = typedArrayObtainStyledAttributes.getBoolean(j.f16978p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            h0 h0VarU = h0.u(g.this.f1197c, attributeSet, j.f17008v1);
            this.f1210i = h0VarU.n(j.f17023y1, 0);
            this.f1211j = (h0VarU.k(j.B1, this.f1204c) & (-65536)) | (h0VarU.k(j.C1, this.f1205d) & 65535);
            this.f1212k = h0VarU.p(j.D1);
            this.f1213l = h0VarU.p(j.E1);
            this.f1214m = h0VarU.n(j.f17013w1, 0);
            this.f1215n = c(h0VarU.o(j.F1));
            this.f1216o = h0VarU.k(j.M1, 4096);
            this.f1217p = c(h0VarU.o(j.G1));
            this.f1218q = h0VarU.k(j.Q1, 4096);
            if (h0VarU.s(j.H1)) {
                this.f1219r = h0VarU.a(j.H1, false) ? 1 : 0;
            } else {
                this.f1219r = this.f1206e;
            }
            this.f1220s = h0VarU.a(j.f17028z1, false);
            this.f1221t = h0VarU.a(j.A1, this.f1207f);
            this.f1222u = h0VarU.a(j.f17018x1, this.f1208g);
            this.f1223v = h0VarU.k(j.R1, -1);
            this.f1227z = h0VarU.o(j.I1);
            this.f1224w = h0VarU.n(j.J1, 0);
            this.f1225x = h0VarU.o(j.L1);
            String strO = h0VarU.o(j.K1);
            this.f1226y = strO;
            if (strO != null && this.f1224w == 0 && this.f1225x == null) {
                this.A = (androidx.core.view.b) e(strO, g.f1194f, g.this.f1196b);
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
            this.f1209h = false;
        }

        public void h() {
            this.f1203b = 0;
            this.f1204c = 0;
            this.f1205d = 0;
            this.f1206e = 0;
            this.f1207f = true;
            this.f1208g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f1193e = clsArr;
        f1194f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1197c = context;
        Object[] objArr = {context};
        this.f1195a = objArr;
        this.f1196b = objArr;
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
        boolean z6 = false;
        boolean z7 = false;
        String str = null;
        while (!z6) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z7 && name2.equals(str)) {
                        z7 = false;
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
                        z6 = true;
                    }
                }
            } else if (!z7) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z7 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f1198d == null) {
            this.f1198d = a(this.f1197c);
        }
        return this.f1198d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof l4.a)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z6 = false;
        try {
            try {
                layout = this.f1197c.getResources().getLayout(i6);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.f) {
                    androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) menu;
                    if (fVar.F()) {
                        fVar.e0();
                        z6 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z6) {
                    ((androidx.appcompat.view.menu.f) menu).d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            } catch (XmlPullParserException e8) {
                throw new InflateException("Error inflating menu XML", e8);
            }
        } catch (Throwable th) {
            if (z6) {
                ((androidx.appcompat.view.menu.f) menu).d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
