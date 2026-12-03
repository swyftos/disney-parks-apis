package com.braze.support;

import com.braze.support.k;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f15369a = new k();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final EnumSet a(Class cls, Set set) throws NoWhenBranchMatchedException {
        t.f(cls, "targetEnumClass");
        t.f(set, "sourceStringSet");
        EnumSet enumSetNoneOf = EnumSet.noneOf(cls);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            try {
                Locale locale = Locale.US;
                t.e(locale, "US");
                String upperCase = str.toUpperCase(locale);
                t.e(upperCase, "toUpperCase(...)");
                t.f(upperCase, "enumValue");
                t.f(cls, "targetEnumClass");
                enumSetNoneOf.add(Enum.valueOf(cls, upperCase));
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15369a, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.d1
                    public final Object invoke() {
                        return k.a(str);
                    }
                }, 4, (Object) null);
            }
        }
        t.c(enumSetNoneOf);
        return enumSetNoneOf;
    }

    public static final String a(String str) {
        return "Failed to create valid enum from string: " + str;
    }

    public static final Set a(EnumSet enumSet) {
        t.f(enumSet, "sourceEnumSet");
        ArrayList arrayList = new ArrayList(kotlin.collections.q.v(enumSet, 10));
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        return kotlin.collections.q.g1(arrayList);
    }
}
