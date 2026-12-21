package androidx.appcompat.view;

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
import p159m0.AbstractC4507b;
import p159m0.C4529y;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f15564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f15565f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f15566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f15567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f15568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f15569d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f15570c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f15571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f15572b;

        public a(Object obj, String str) {
            this.f15571a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f15572b = cls.getMethod(str, f15570c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f15572b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f15572b.invoke(this.f15571a, menuItem)).booleanValue();
                }
                this.f15572b.invoke(this.f15571a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        AbstractC4507b f15573A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private CharSequence f15574B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private CharSequence f15575C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private ColorStateList f15576D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f15577E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f15579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f15582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f15583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f15584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f15585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f15586h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f15587i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f15588j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f15589k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f15590l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f15591m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f15592n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f15593o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f15594p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f15595q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f15596r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f15597s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f15598t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f15599u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f15600v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f15601w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f15602x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f15603y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f15604z;

        public b(Menu menu) {
            this.f15579a = menu;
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
                Constructor<?> constructor = Class.forName(str, false, g.this.f15568c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f15597s).setVisible(this.f15598t).setEnabled(this.f15599u).setCheckable(this.f15596r >= 1).setTitleCondensed(this.f15590l).setIcon(this.f15591m);
            int i10 = this.f15600v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f15604z != null) {
                if (g.this.f15568c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f15604z));
            }
            if (this.f15596r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f15602x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f15564e, g.this.f15566a));
                z10 = true;
            }
            int i11 = this.f15601w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC4507b abstractC4507b = this.f15573A;
            if (abstractC4507b != null) {
                C4529y.a(menuItem, abstractC4507b);
            }
            C4529y.c(menuItem, this.f15574B);
            C4529y.g(menuItem, this.f15575C);
            C4529y.b(menuItem, this.f15592n, this.f15593o);
            C4529y.f(menuItem, this.f15594p, this.f15595q);
            PorterDuff.Mode mode = this.f15577E;
            if (mode != null) {
                C4529y.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f15576D;
            if (colorStateList != null) {
                C4529y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f15586h = true;
            i(this.f15579a.add(this.f15580b, this.f15587i, this.f15588j, this.f15589k));
        }

        public SubMenu b() {
            this.f15586h = true;
            SubMenu subMenuAddSubMenu = this.f15579a.addSubMenu(this.f15580b, this.f15587i, this.f15588j, this.f15589k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f15586h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f15568c.obtainStyledAttributes(attributeSet, R$styleable.MenuGroup);
            this.f15580b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MenuGroup_android_id, 0);
            this.f15581c = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_menuCategory, 0);
            this.f15582d = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_orderInCategory, 0);
            this.f15583e = typedArrayObtainStyledAttributes.getInt(R$styleable.MenuGroup_android_checkableBehavior, 0);
            this.f15584f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_visible, true);
            this.f15585g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            Y yU = Y.u(g.this.f15568c, attributeSet, R$styleable.MenuItem);
            this.f15587i = yU.n(R$styleable.MenuItem_android_id, 0);
            this.f15588j = (yU.k(R$styleable.MenuItem_android_menuCategory, this.f15581c) & (-65536)) | (yU.k(R$styleable.MenuItem_android_orderInCategory, this.f15582d) & 65535);
            this.f15589k = yU.p(R$styleable.MenuItem_android_title);
            this.f15590l = yU.p(R$styleable.MenuItem_android_titleCondensed);
            this.f15591m = yU.n(R$styleable.MenuItem_android_icon, 0);
            this.f15592n = c(yU.o(R$styleable.MenuItem_android_alphabeticShortcut));
            this.f15593o = yU.k(R$styleable.MenuItem_alphabeticModifiers, 4096);
            this.f15594p = c(yU.o(R$styleable.MenuItem_android_numericShortcut));
            this.f15595q = yU.k(R$styleable.MenuItem_numericModifiers, 4096);
            if (yU.s(R$styleable.MenuItem_android_checkable)) {
                this.f15596r = yU.a(R$styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f15596r = this.f15583e;
            }
            this.f15597s = yU.a(R$styleable.MenuItem_android_checked, false);
            this.f15598t = yU.a(R$styleable.MenuItem_android_visible, this.f15584f);
            this.f15599u = yU.a(R$styleable.MenuItem_android_enabled, this.f15585g);
            this.f15600v = yU.k(R$styleable.MenuItem_showAsAction, -1);
            this.f15604z = yU.o(R$styleable.MenuItem_android_onClick);
            this.f15601w = yU.n(R$styleable.MenuItem_actionLayout, 0);
            this.f15602x = yU.o(R$styleable.MenuItem_actionViewClass);
            String strO = yU.o(R$styleable.MenuItem_actionProviderClass);
            this.f15603y = strO;
            boolean z10 = strO != null;
            if (z10 && this.f15601w == 0 && this.f15602x == null) {
                this.f15573A = (AbstractC4507b) e(strO, g.f15565f, g.this.f15567b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f15573A = null;
            }
            this.f15574B = yU.p(R$styleable.MenuItem_contentDescription);
            this.f15575C = yU.p(R$styleable.MenuItem_tooltipText);
            if (yU.s(R$styleable.MenuItem_iconTintMode)) {
                this.f15577E = G.e(yU.k(R$styleable.MenuItem_iconTintMode, -1), this.f15577E);
            } else {
                this.f15577E = null;
            }
            if (yU.s(R$styleable.MenuItem_iconTint)) {
                this.f15576D = yU.c(R$styleable.MenuItem_iconTint);
            } else {
                this.f15576D = null;
            }
            yU.w();
            this.f15586h = false;
        }

        public void h() {
            this.f15580b = 0;
            this.f15581c = 0;
            this.f15582d = 0;
            this.f15583e = 0;
            this.f15584f = true;
            this.f15585g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f15564e = clsArr;
        f15565f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f15568c = context;
        Object[] objArr = {context};
        this.f15566a = objArr;
        this.f15567b = objArr;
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
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC4507b abstractC4507b = bVar.f15573A;
                            if (abstractC4507b == null || !abstractC4507b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f15569d == null) {
            this.f15569d = a(this.f15568c);
        }
        return this.f15569d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof p054e0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f15568c.getResources().getLayout(i10);
                    c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
