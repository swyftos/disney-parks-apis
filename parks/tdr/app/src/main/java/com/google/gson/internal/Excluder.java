package com.google.gson.internal;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p047q6.b;
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p050r6.d;
import p064v6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Excluder implements w, Cloneable {
    public static final Excluder g = new Excluder();
    private double a = -1.0d;
    private int b = 136;
    private boolean c = true;
    private boolean d;
    private List<p047q6.a> e;
    private List<p047q6.a> f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends v<T> {
        private v<T> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ e d;
        final /* synthetic */ TypeToken e;

        a(boolean z, boolean z2, e eVar, TypeToken typeToken) {
            this.b = z;
            this.c = z2;
            this.d = eVar;
            this.e = typeToken;
        }

        private v<T> e() {
            v<T> vVar = this.a;
            if (vVar != null) {
                return vVar;
            }
            v<T> vVarM = this.d.m(Excluder.this, this.e);
            this.a = vVarM;
            return vVarM;
        }

        @Override // p047q6.v
        public T b(p064v6.a aVar) throws IOException {
            if (!this.b) {
                return e().b(aVar);
            }
            aVar.e1();
            return null;
        }

        @Override // p047q6.v
        public void d(c cVar, T t) throws IOException {
            if (this.c) {
                cVar.Y();
            } else {
                e().d(cVar, t);
            }
        }
    }

    public Excluder() {
        List<p047q6.a> list = Collections.EMPTY_LIST;
        this.e = list;
        this.f = list;
    }

    private boolean f(Class<?> cls) {
        if (this.a == -1.0d || q((d) cls.getAnnotation(d.class), (p050r6.e) cls.getAnnotation(p050r6.e.class))) {
            return (!this.c && m(cls)) || l(cls);
        }
        return true;
    }

    private boolean g(Class<?> cls, boolean z) {
        Iterator<p047q6.a> it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().b(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean l(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || n(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    private boolean m(Class<?> cls) {
        return cls.isMemberClass() && !n(cls);
    }

    private boolean n(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean o(d dVar) {
        return dVar == null || dVar.value() <= this.a;
    }

    private boolean p(p050r6.e eVar) {
        return eVar == null || eVar.value() > this.a;
    }

    private boolean q(d dVar, p050r6.e eVar) {
        return o(dVar) && p(eVar);
    }

    @Override // p047q6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        boolean zF = f(rawType);
        boolean z = zF || g(rawType, true);
        boolean z2 = zF || g(rawType, false);
        if (z || z2) {
            return new a(z2, z, eVar, typeToken);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean e(Class<?> cls, boolean z) {
        return f(cls) || g(cls, z);
    }

    public boolean j(Field field, boolean z) {
        p050r6.a aVar;
        if ((this.b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.a != -1.0d && !q((d) field.getAnnotation(d.class), (p050r6.e) field.getAnnotation(p050r6.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.d && ((aVar = (p050r6.a) field.getAnnotation(p050r6.a.class)) == null || (!z ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.c && m(field.getType())) || l(field.getType())) {
            return true;
        }
        List<p047q6.a> list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        b bVar = new b(field);
        Iterator<p047q6.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return true;
            }
        }
        return false;
    }

    public Excluder r(p047q6.a aVar, boolean z, boolean z2) {
        Excluder excluderClone = clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.e);
            excluderClone.e = arrayList;
            arrayList.add(aVar);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.f);
            excluderClone.f = arrayList2;
            arrayList2.add(aVar);
        }
        return excluderClone;
    }

    public Excluder s(double d) {
        Excluder excluderClone = clone();
        excluderClone.a = d;
        return excluderClone;
    }
}
