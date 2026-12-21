package com.google.gson.internal;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p165m6.b;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p177n6.d;
import p229r6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Excluder implements w, Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Excluder f32116g = new Excluder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f32117a = -1.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32118b = 136;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32119c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f32120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<p165m6.a> f32121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<p165m6.a> f32122f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v<T> f32123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f32124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f32125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f32126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TypeToken f32127e;

        a(boolean z10, boolean z11, e eVar, TypeToken typeToken) {
            this.f32124b = z10;
            this.f32125c = z11;
            this.f32126d = eVar;
            this.f32127e = typeToken;
        }

        private v<T> e() {
            v<T> vVar = this.f32123a;
            if (vVar != null) {
                return vVar;
            }
            v<T> vVarN = this.f32126d.n(Excluder.this, this.f32127e);
            this.f32123a = vVarN;
            return vVarN;
        }

        @Override // p165m6.v
        public T b(p229r6.a aVar) throws IOException {
            if (!this.f32124b) {
                return e().b(aVar);
            }
            aVar.e1();
            return null;
        }

        @Override // p165m6.v
        public void d(c cVar, T t10) throws IOException {
            if (this.f32125c) {
                cVar.W();
            } else {
                e().d(cVar, t10);
            }
        }
    }

    public Excluder() {
        List<p165m6.a> list = Collections.EMPTY_LIST;
        this.f32121e = list;
        this.f32122f = list;
    }

    private boolean f(Class<?> cls) {
        if (this.f32117a == -1.0d || q((d) cls.getAnnotation(d.class), (p177n6.e) cls.getAnnotation(p177n6.e.class))) {
            return (!this.f32119c && m(cls)) || l(cls);
        }
        return true;
    }

    private boolean g(Class<?> cls, boolean z10) {
        Iterator<p165m6.a> it = (z10 ? this.f32121e : this.f32122f).iterator();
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
        return dVar == null || dVar.value() <= this.f32117a;
    }

    private boolean p(p177n6.e eVar) {
        return eVar == null || eVar.value() > this.f32117a;
    }

    private boolean q(d dVar, p177n6.e eVar) {
        return o(dVar) && p(eVar);
    }

    @Override // p165m6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        boolean zF = f(rawType);
        boolean z10 = zF || g(rawType, true);
        boolean z11 = zF || g(rawType, false);
        if (z10 || z11) {
            return new a(z11, z10, eVar, typeToken);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(Class<?> cls, boolean z10) {
        return f(cls) || g(cls, z10);
    }

    public boolean j(Field field, boolean z10) {
        p177n6.a aVar;
        if ((this.f32118b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f32117a != -1.0d && !q((d) field.getAnnotation(d.class), (p177n6.e) field.getAnnotation(p177n6.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f32120d && ((aVar = (p177n6.a) field.getAnnotation(p177n6.a.class)) == null || (!z10 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f32119c && m(field.getType())) || l(field.getType())) {
            return true;
        }
        List<p165m6.a> list = z10 ? this.f32121e : this.f32122f;
        if (list.isEmpty()) {
            return false;
        }
        b bVar = new b(field);
        Iterator<p165m6.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return true;
            }
        }
        return false;
    }

    public Excluder r(p165m6.a aVar, boolean z10, boolean z11) {
        Excluder excluderClone = clone();
        if (z10) {
            ArrayList arrayList = new ArrayList(this.f32121e);
            excluderClone.f32121e = arrayList;
            arrayList.add(aVar);
        }
        if (z11) {
            ArrayList arrayList2 = new ArrayList(this.f32122f);
            excluderClone.f32122f = arrayList2;
            arrayList2.add(aVar);
        }
        return excluderClone;
    }

    public Excluder s(double d10) {
        Excluder excluderClone = clone();
        excluderClone.f32117a = d10;
        return excluderClone;
    }
}
