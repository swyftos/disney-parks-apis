package androidx.appcompat.view;

import Ta.AbstractC1293b;
import Ta.C1315y;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.G;
import androidx.appcompat.widget.Y;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f6212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f6213f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f6214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f6215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f6216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f6217d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f6218c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f6219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f6220b;

        public a(Object obj, String str) {
            this.f6219a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f6220b = cls.getMethod(str, f6218c);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f6220b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f6220b.invoke(this.f6219a, menuItem)).booleanValue();
                }
                this.f6220b.invoke(this.f6219a, menuItem);
                return true;
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        AbstractC1293b f6221A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private CharSequence f6222B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private CharSequence f6223C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private ColorStateList f6224D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f6225E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f6227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6230d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6231e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6234h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f6235i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f6236j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f6237k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f6238l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f6239m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f6240n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f6241o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f6242p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6243q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f6244r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f6245s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f6246t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f6247u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f6248v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f6249w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f6250x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f6251y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f6252z;

        public b(Menu menu) {
            this.f6227a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, g.this.f6216c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e5) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z4 = false;
            menuItem.setChecked(this.f6245s).setVisible(this.f6246t).setEnabled(this.f6247u).setCheckable(this.f6244r >= 1).setTitleCondensed(this.f6238l).setIcon(this.f6239m);
            int i5 = this.f6248v;
            if (i5 >= 0) {
                menuItem.setShowAsAction(i5);
            }
            if (this.f6252z != null) {
                if (g.this.f6216c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f6252z));
            }
            if (this.f6244r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f6250x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f6212e, g.this.f6214a));
                z4 = true;
            }
            int i6 = this.f6249w;
            if (i6 > 0) {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i6);
                }
            }
            AbstractC1293b abstractC1293b = this.f6221A;
            if (abstractC1293b != null) {
                C1315y.a(menuItem, abstractC1293b);
            }
            C1315y.c(menuItem, this.f6222B);
            C1315y.g(menuItem, this.f6223C);
            C1315y.b(menuItem, this.f6240n, this.f6241o);
            C1315y.f(menuItem, this.f6242p, this.f6243q);
            PorterDuff.Mode mode = this.f6225E;
            if (mode != null) {
                C1315y.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f6224D;
            if (colorStateList != null) {
                C1315y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f6234h = true;
            i(this.f6227a.add(this.f6228b, this.f6235i, this.f6236j, this.f6237k));
        }

        public SubMenu b() {
            this.f6234h = true;
            SubMenu subMenuAddSubMenu = this.f6227a.addSubMenu(this.f6228b, this.f6235i, this.f6236j, this.f6237k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f6234h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f6216c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
            this.f6228b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
            this.f6229c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
            this.f6230d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
            this.f6231e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
            this.f6232f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, true);
            this.f6233g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            Y yU = Y.u(g.this.f6216c, attributeSet, R$styleable.MenuItem);
            this.f6235i = yU.n(R$styleable.MenuItem_android_id, 0);
            this.f6236j = (yU.k(R$styleable.MenuItem_android_menuCategory, this.f6229c) & (-65536)) | (yU.k(R$styleable.MenuItem_android_orderInCategory, this.f6230d) & 65535);
            this.f6237k = yU.p(R$styleable.MenuItem_android_title);
            this.f6238l = yU.p(R$styleable.MenuItem_android_titleCondensed);
            this.f6239m = yU.n(R$styleable.MenuItem_android_icon, 0);
            this.f6240n = c(yU.o(R$styleable.MenuItem_android_alphabeticShortcut));
            this.f6241o = yU.k(R$styleable.MenuItem_alphabeticModifiers, 4096);
            this.f6242p = c(yU.o(R$styleable.MenuItem_android_numericShortcut));
            this.f6243q = yU.k(R$styleable.MenuItem_numericModifiers, 4096);
            if (yU.s(R$styleable.MenuItem_android_checkable)) {
                this.f6244r = yU.a(R$styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f6244r = this.f6231e;
            }
            this.f6245s = yU.a(R$styleable.MenuItem_android_checked, false);
            this.f6246t = yU.a(R$styleable.MenuItem_android_visible, this.f6232f);
            this.f6247u = yU.a(R$styleable.MenuItem_android_enabled, this.f6233g);
            this.f6248v = yU.k(R$styleable.MenuItem_showAsAction, -1);
            this.f6252z = yU.o(R$styleable.MenuItem_android_onClick);
            this.f6249w = yU.n(R$styleable.MenuItem_actionLayout, 0);
            this.f6250x = yU.o(R$styleable.MenuItem_actionViewClass);
            String strO = yU.o(R$styleable.MenuItem_actionProviderClass);
            this.f6251y = strO;
            boolean z4 = strO != null;
            if (z4 && this.f6249w == 0 && this.f6250x == null) {
                this.f6221A = (AbstractC1293b) e(strO, g.f6213f, g.this.f6215b);
            } else {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f6221A = null;
            }
            this.f6222B = yU.p(R$styleable.MenuItem_contentDescription);
            this.f6223C = yU.p(R$styleable.MenuItem_tooltipText);
            if (yU.s(R$styleable.MenuItem_iconTintMode)) {
                this.f6225E = G.e(yU.k(R$styleable.MenuItem_iconTintMode, -1), this.f6225E);
            } else {
                this.f6225E = null;
            }
            if (yU.s(R$styleable.MenuItem_iconTint)) {
                this.f6224D = yU.c(R$styleable.MenuItem_iconTint);
            } else {
                this.f6224D = null;
            }
            yU.w();
            this.f6234h = false;
        }

        public void h() {
            this.f6228b = 0;
            this.f6229c = 0;
            this.f6230d = 0;
            this.f6231e = 0;
            this.f6232f = true;
            this.f6233g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f6212e = clsArr;
        f6213f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f6216c = context;
        Object[] objArr = {context};
        this.f6214a = objArr;
        this.f6215b = objArr;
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
        boolean z4 = false;
        boolean z5 = false;
        String str = null;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z5 && name2.equals(str)) {
                        z5 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC1293b abstractC1293b = bVar.f6221A;
                            if (abstractC1293b == null || !abstractC1293b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z4 = true;
                    }
                }
            } else if (!z5) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z5 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f6217d == null) {
            this.f6217d = a(this.f6216c);
        }
        return this.f6217d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i5, Menu menu) {
        if (!(menu instanceof p027f0.a)) {
            super.inflate(i5, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f6216c.getResources().getLayout(i5);
                    c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e5) {
                    throw new InflateException("Error inflating menu XML", e5);
                }
            } catch (XmlPullParserException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
