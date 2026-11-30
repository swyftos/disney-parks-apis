package com.braze.support;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j {
    public static final j a = new j();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final EnumSet a(Class cls, Set set) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cls, "targetEnumClass");
        Intrinsics.checkNotNullParameter(set, "sourceStringSet");
        EnumSet enumSetNoneOf = EnumSet.noneOf(cls);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            try {
                Locale locale = Locale.US;
                Intrinsics.checkNotNullExpressionValue(locale, "US");
                String upperCase = str.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                Intrinsics.checkNotNullParameter(upperCase, "enumValue");
                Intrinsics.checkNotNullParameter(cls, "targetEnumClass");
                enumSetNoneOf.add(Enum.valueOf(cls, upperCase));
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.b3
                    public final Object invoke() {
                        return com.braze.support.j.a(str);
                    }
                }, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(enumSetNoneOf);
        return enumSetNoneOf;
    }

    public static final String a(String str) {
        return "Failed to create valid enum from string: " + str;
    }

    public static final Set a(EnumSet enumSet) {
        Intrinsics.checkNotNullParameter(enumSet, "sourceEnumSet");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSet, 10));
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        return CollectionsKt.toSet(arrayList);
    }
}
