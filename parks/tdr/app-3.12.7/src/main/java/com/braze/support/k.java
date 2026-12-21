package com.braze.support;

import com.braze.support.k;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f24847a = new k();

    public static final EnumSet a(Class targetEnumClass, Set sourceStringSet) {
        C4448t.f(targetEnumClass, "targetEnumClass");
        C4448t.f(sourceStringSet, "sourceStringSet");
        EnumSet enumSetNoneOf = EnumSet.noneOf(targetEnumClass);
        Iterator it = sourceStringSet.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            try {
                Locale US = Locale.US;
                C4448t.e(US, "US");
                String enumValue = str.toUpperCase(US);
                C4448t.e(enumValue, "toUpperCase(...)");
                C4448t.f(enumValue, "enumValue");
                C4448t.f(targetEnumClass, "targetEnumClass");
                enumSetNoneOf.add(Enum.valueOf(targetEnumClass, enumValue));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24847a, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: b3.d1
                    @Override // Ka.a
                    public final Object invoke() {
                        return k.a(str);
                    }
                }, 4, (Object) null);
            }
        }
        C4448t.c(enumSetNoneOf);
        return enumSetNoneOf;
    }

    public static final String a(String str) {
        return "Failed to create valid enum from string: " + str;
    }

    public static final Set a(EnumSet sourceEnumSet) {
        C4448t.f(sourceEnumSet, "sourceEnumSet");
        ArrayList arrayList = new ArrayList(C4423q.v(sourceEnumSet, 10));
        Iterator it = sourceEnumSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        return C4423q.g1(arrayList);
    }
}
