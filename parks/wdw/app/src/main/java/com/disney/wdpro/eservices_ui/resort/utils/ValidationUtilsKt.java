package com.disney.wdpro.eservices_ui.resort.utils;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u001a\f\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b¨\u0006\n"}, d2 = {"validateNotNullValues", "", "", "validateNonNullValuesOnList", "", "checkNotNullValue", "validateCountdownMap", "", "", "", "resort-ui_keyRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nValidationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/ValidationUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1869#2:29\n1870#2:31\n1869#2,2:32\n1#3:30\n*S KotlinDebug\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/eservices_ui/resort/utils/ValidationUtilsKt\n*L\n8#1:29\n8#1:31\n16#1:32,2\n*E\n"})
public final class ValidationUtilsKt {
    public static final void checkNotNullValue(@Nullable Object obj) {
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
    }

    public static final boolean validateCountdownMap(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.containsKey("backgroundImage") && map.containsKey("flipperBoxBackgroundImage");
    }

    public static final void validateNonNullValuesOnList(@Nullable List<? extends Object> list) {
        if (list == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (list.isEmpty()) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            validateNotNullValues(it.next());
        }
    }

    public static final void validateNotNullValues(@Nullable Object obj) {
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (KProperty1 kProperty1 : KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(obj.getClass()))) {
            if (kProperty1.getGetter().call(new Object[]{obj}) == null) {
                throw new IllegalStateException((Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "." + kProperty1.getName() + " is Required").toString());
            }
        }
    }
}
