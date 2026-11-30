package com.disney.wdpro.httpclient;

import com.google.common.collect.h1;
import com.google.common.collect.n1;
import com.google.gson.JsonParseException;
import com.google.gson.internal.Excluder;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements x<Object> {
    private List<Class<?>> classesToExclude;

    class a implements com.google.common.base.t<Class<?>> {
        final /* synthetic */ Class val$type;

        a(Class cls) {
            this.val$type = cls;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Class<?> cls) {
            if (cls != null) {
                return cls.isAssignableFrom(this.val$type);
            }
            return false;
        }
    }

    public i() {
        this.classesToExclude = n1.l(new Class[]{String.class, Map.class, Collection.class, BigDecimal.class, BigInteger.class, URL.class, URI.class, Calendar.class, Date.class, InetAddress.class});
    }

    private boolean a(Class<?> cls) {
        return cls.isPrimitive() || com.google.common.primitives.j.c(cls) || cls.isEnum() || cls.isArray() || c(cls, this.classesToExclude);
    }

    private boolean b(Field field) {
        Excluder excluder = Excluder.DEFAULT;
        return excluder.excludeClass(field.getType(), false) || excluder.excludeField(field, false);
    }

    private boolean c(Class<?> cls, List<Class<?>> list) {
        return h1.c(list, new a(cls));
    }

    private boolean d(Field field) {
        return com.google.common.base.p.class.isAssignableFrom(field.getType());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private void e(Field field, Object obj) throws JsonParseException {
        if (b(field)) {
            return;
        }
        try {
            field.setAccessible(true);
            if (field.get(obj) == null) {
                if (d(field)) {
                    field.set(obj, com.google.common.base.p.a());
                    return;
                }
                throw new JsonParseException("Missing field in JSON: " + field.toString());
            }
        } catch (IllegalAccessException | IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    @Override // com.disney.wdpro.httpclient.x
    public void validate(Object obj) throws JsonParseException {
        com.google.common.base.s.t(obj, "The model to validate cannot be null.");
        if (a(obj.getClass())) {
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                e(field, obj);
            }
        }
    }

    public i(List<Class<?>> list) {
        this();
        com.google.common.base.s.t(list, "The classes to exclude from the validation cannot be null");
        this.classesToExclude.addAll(list);
    }
}
