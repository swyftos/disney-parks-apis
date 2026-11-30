package com.braze.support.delegates;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements ReadWriteProperty {
    public Object a;

    public static final String a(Object obj, KProperty kProperty) {
        return "Cannot assign " + obj + " to only-set-once property " + kProperty.getName();
    }

    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return this.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setValue(Object obj, final KProperty kProperty, final Object obj2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(obj, "thisRef");
        Intrinsics.checkNotNullParameter(kProperty, "property");
        Object obj3 = this.a;
        if (obj3 == null) {
            this.a = obj2;
        } else {
            if (Intrinsics.areEqual(obj3, obj2)) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: xf.a
                public final Object invoke() {
                    return com.braze.support.delegates.a.a(obj2, kProperty);
                }
            }, 7, (Object) null);
        }
    }
}
