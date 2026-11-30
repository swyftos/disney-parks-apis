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

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f1110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f1111f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f1113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f1114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1115d;

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f1116c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f1117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1118b;

        public a(Object obj, String str) {
            this.f1117a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1118b = cls.getMethod(str, f1116c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1118b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1118b.invoke(this.f1117a, menuItem)).booleanValue();
                }
                this.f1118b.invoke(this.f1117a, menuItem);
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
        private Menu f1119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1125g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1126h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1127i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1128j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f1129k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f1130l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1131m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f1132n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1133o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f1134p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1135q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f1136r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1137s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1138t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f1139u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1140v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f1141w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f1142x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f1143y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f1144z;

        public b(Menu menu) {
            this.f1119a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, g.this.f1114c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z5 = false;
            menuItem.setChecked(this.f1137s).setVisible(this.f1138t).setEnabled(this.f1139u).setCheckable(this.f1136r >= 1).setTitleCondensed(this.f1130l).setIcon(this.f1131m);
            int i6 = this.f1140v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f1144z != null) {
                if (g.this.f1114c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1144z));
            }
            if (this.f1136r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    ((androidx.appcompat.view.menu.h) menuItem).t(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).h(true);
                }
            }
            String str = this.f1142x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1110e, g.this.f1112a));
                z5 = true;
            }
            int i7 = this.f1141w;
            if (i7 > 0 && !z5) {
                menuItem.setActionView(i7);
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                v.a(menuItem, bVar);
            }
            v.c(menuItem, this.B);
            v.g(menuItem, this.C);
            v.b(menuItem, this.f1132n, this.f1133o);
            v.f(menuItem, this.f1134p, this.f1135q);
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
            this.f1126h = true;
            i(this.f1119a.add(this.f1120b, this.f1127i, this.f1128j, this.f1129k));
        }

        public SubMenu b() {
            this.f1126h = true;
            SubMenu subMenuAddSubMenu = this.f1119a.addSubMenu(this.f1120b, this.f1127i, this.f1128j, this.f1129k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1126h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f1114c.obtainStyledAttributes(attributeSet, j.MenuGroup);
            this.f1120b = typedArrayObtainStyledAttributes.getResourceId(j.MenuGroup_android_id, 0);
            this.f1121c = typedArrayObtainStyledAttributes.getInt(j.MenuGroup_android_menuCategory, 0);
            this.f1122d = typedArrayObtainStyledAttributes.getInt(j.MenuGroup_android_orderInCategory, 0);
            this.f1123e = typedArrayObtainStyledAttributes.getInt(j.MenuGroup_android_checkableBehavior, 0);
            this.f1124f = typedArrayObtainStyledAttributes.getBoolean(j.MenuGroup_android_visible, true);
            this.f1125g = typedArrayObtainStyledAttributes.getBoolean(j.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            h0 h0VarU = h0.u(g.this.f1114c, attributeSet, j.MenuItem);
            this.f1127i = h0VarU.n(j.MenuItem_android_id, 0);
            this.f1128j = (h0VarU.k(j.MenuItem_android_menuCategory, this.f1121c) & (-65536)) | (h0VarU.k(j.MenuItem_android_orderInCategory, this.f1122d) & 65535);
            this.f1129k = h0VarU.p(j.MenuItem_android_title);
            this.f1130l = h0VarU.p(j.MenuItem_android_titleCondensed);
            this.f1131m = h0VarU.n(j.MenuItem_android_icon, 0);
            this.f1132n = c(h0VarU.o(j.MenuItem_android_alphabeticShortcut));
            this.f1133o = h0VarU.k(j.MenuItem_alphabeticModifiers, NotificationCompat.FLAG_BUBBLE);
            this.f1134p = c(h0VarU.o(j.MenuItem_android_numericShortcut));
            this.f1135q = h0VarU.k(j.MenuItem_numericModifiers, NotificationCompat.FLAG_BUBBLE);
            if (h0VarU.s(j.MenuItem_android_checkable)) {
                this.f1136r = h0VarU.a(j.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f1136r = this.f1123e;
            }
            this.f1137s = h0VarU.a(j.MenuItem_android_checked, false);
            this.f1138t = h0VarU.a(j.MenuItem_android_visible, this.f1124f);
            this.f1139u = h0VarU.a(j.MenuItem_android_enabled, this.f1125g);
            this.f1140v = h0VarU.k(j.MenuItem_showAsAction, -1);
            this.f1144z = h0VarU.o(j.MenuItem_android_onClick);
            this.f1141w = h0VarU.n(j.MenuItem_actionLayout, 0);
            this.f1142x = h0VarU.o(j.MenuItem_actionViewClass);
            String strO = h0VarU.o(j.MenuItem_actionProviderClass);
            this.f1143y = strO;
            if (strO != null && this.f1141w == 0 && this.f1142x == null) {
                this.A = (androidx.core.view.b) e(strO, g.f1111f, g.this.f1113b);
            } else {
                this.A = null;
            }
            this.B = h0VarU.p(j.MenuItem_contentDescription);
            this.C = h0VarU.p(j.MenuItem_tooltipText);
            if (h0VarU.s(j.MenuItem_iconTintMode)) {
                this.E = s.e(h0VarU.k(j.MenuItem_iconTintMode, -1), this.E);
            } else {
                this.E = null;
            }
            if (h0VarU.s(j.MenuItem_iconTint)) {
                this.D = h0VarU.c(j.MenuItem_iconTint);
            } else {
                this.D = null;
            }
            h0VarU.x();
            this.f1126h = false;
        }

        public void h() {
            this.f1120b = 0;
            this.f1121c = 0;
            this.f1122d = 0;
            this.f1123e = 0;
            this.f1124f = true;
            this.f1125g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f1110e = clsArr;
        f1111f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1114c = context;
        Object[] objArr = {context};
        this.f1112a = objArr;
        this.f1113b = objArr;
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
        if (this.f1115d == null) {
            this.f1115d = a(this.f1114c);
        }
        return this.f1115d;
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
                layout = this.f1114c.getResources().getLayout(i6);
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
