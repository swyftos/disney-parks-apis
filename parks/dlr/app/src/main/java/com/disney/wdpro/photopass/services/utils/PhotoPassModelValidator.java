package com.disney.wdpro.photopass.services.utils;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.utils.PhotoPassModelValidator;
import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.h1;
import com.google.common.primitives.j;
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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.ReflectJvmMapping;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0016\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0004\b\u0003\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00062\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/utils/PhotoPassModelValidator;", "Lcom/disney/wdpro/httpclient/x;", "", "<init>", "()V", "", "Ljava/lang/Class;", "classesToExclude", "(Ljava/util/List;)V", "Ljava/lang/reflect/Field;", "field", "", "isNullable", "(Ljava/lang/reflect/Field;)Z", "type", "excludeClassFromValidation", "(Ljava/lang/Class;)Z", "types", "isAssignable", "(Ljava/lang/Class;Ljava/util/List;)Z", "excludeField", "model", "", "validateField", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "validate", "(Ljava/lang/Object;)V", "", "Ljava/util/List;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class PhotoPassModelValidator implements x<Object> {

    @NotNull
    private final List<Class<?>> classesToExclude;

    public PhotoPassModelValidator() {
        this.classesToExclude = CollectionsKt.mutableListOf(new Class[]{String.class, Map.class, Collection.class, BigDecimal.class, BigInteger.class, URL.class, URI.class, Calendar.class, Date.class, InetAddress.class});
    }

    private final boolean excludeClassFromValidation(Class<?> type) {
        return type.isPrimitive() || j.c(type) || type.isEnum() || type.isArray() || isAssignable(type, this.classesToExclude);
    }

    private final boolean excludeField(Field field) {
        Excluder excluder = Excluder.DEFAULT;
        return excluder.excludeClass(field.getType(), false) || excluder.excludeField(field, false);
    }

    private final boolean isAssignable(final Class<?> type, List<? extends Class<?>> types) {
        final Function1 function1 = new Function1() { // from class: l40.h
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhotoPassModelValidator.isAssignable$lambda$0(type, (Class) obj));
            }
        };
        return h1.c(types, new t() { // from class: l40.i
            public final boolean apply(Object obj) {
                return PhotoPassModelValidator.isAssignable$lambda$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAssignable$lambda$0(Class cls, Class cls2) {
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAssignable$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final boolean isNullable(Field field) {
        KProperty kotlinProperty;
        KType returnType;
        KType returnType2;
        KProperty kotlinProperty2 = ReflectJvmMapping.getKotlinProperty(field);
        if (kotlinProperty2 != null && (returnType2 = kotlinProperty2.getReturnType()) != null) {
            returnType2.isMarkedNullable();
        }
        return p.class.isAssignableFrom(field.getType()) || !((kotlinProperty = ReflectJvmMapping.getKotlinProperty(field)) == null || (returnType = kotlinProperty.getReturnType()) == null || !returnType.isMarkedNullable());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private final void validateField(Field field, Object model) throws JsonParseException {
        if (excludeField(field)) {
            return;
        }
        try {
            field.setAccessible(true);
            if (field.get(model) == null) {
                if (isNullable(field)) {
                    field.set(model, p.a());
                    return;
                }
                throw new JsonParseException("Missing field in JSON: " + field);
            }
        } catch (IllegalAccessException | IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    public void validate(@NotNull Object model) throws JsonParseException {
        Intrinsics.checkNotNullParameter(model, "model");
        s.u(model, "The model to validate cannot be null.", new Object[0]);
        if (excludeClassFromValidation(model.getClass())) {
            return;
        }
        Class<?> superclass = model.getClass();
        while (!Intrinsics.areEqual(superclass, Object.class)) {
            for (Field field : superclass.getDeclaredFields()) {
                Intrinsics.checkNotNull(field);
                validateField(field, model);
            }
            superclass = superclass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPassModelValidator(@NotNull List<? extends Class<?>> list) {
        this();
        Intrinsics.checkNotNullParameter(list, "classesToExclude");
        this.classesToExclude.addAll(list);
    }
}
