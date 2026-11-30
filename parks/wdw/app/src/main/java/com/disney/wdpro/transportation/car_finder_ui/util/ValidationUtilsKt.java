package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a%\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u001a\f\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u0002¨\u0006\f"}, d2 = {"checkNotNullValues", "", "", "optionalFields", "", "", "(Ljava/lang/Object;[Ljava/lang/String;)V", "", "", "checkNotNull", "isNullOrEmpty", "", "car-locator-ui_release"}, k = 2, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nValidationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/ValidationUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,48:1\n1869#2:49\n1870#2:51\n1869#2,2:52\n1869#2,2:54\n1740#2,3:58\n1#3:50\n216#4,2:56\n*S KotlinDebug\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/ValidationUtilsKt\n*L\n8#1:49\n8#1:51\n15#1:52,2\n25#1:54,2\n44#1:58,3\n33#1:56,2\n*E\n"})
public final class ValidationUtilsKt {
    public static final void checkNotNull(@Nullable Object obj) {
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
    }

    public static final void checkNotNullValues(@Nullable Object obj) {
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (KProperty1 kProperty1 : KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(obj.getClass()))) {
            if (kProperty1.getGetter().call(new Object[]{obj}) == null) {
                throw new IllegalStateException((Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "." + kProperty1.getName() + " is Required").toString());
            }
        }
    }

    public static final boolean isNullOrEmpty(@Nullable Object obj) {
        if (obj != null) {
            Collection<KProperty1> memberProperties = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(obj.getClass()));
            if ((memberProperties instanceof Collection) && memberProperties.isEmpty()) {
                return true;
            }
            for (KProperty1 kProperty1 : memberProperties) {
                if (kProperty1.getGetter().call(new Object[]{obj}) != null && !Intrinsics.areEqual(kProperty1.getGetter().call(new Object[]{obj}), "")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void checkNotNullValues(@Nullable Object obj, @NotNull String... strArr) {
        Intrinsics.checkNotNullParameter(strArr, "optionalFields");
        if (obj != null) {
            for (KProperty1 kProperty1 : KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(obj.getClass()))) {
                if (!ArraysKt.contains(strArr, kProperty1.getName()) && kProperty1.getGetter().call(new Object[]{obj}) == null) {
                    throw new IllegalStateException((Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "." + kProperty1.getName() + " is Required").toString());
                }
            }
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static final void checkNotNullValues(@Nullable List<? extends Object> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    checkNotNullValues(it.next());
                }
                return;
            }
            throw new IllegalStateException("Check failed.");
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static final void checkNotNullValues(@Nullable Map<String, ? extends Object> map) {
        if (map != null) {
            if (!map.isEmpty()) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    checkNotNull(entry.getKey());
                    checkNotNullValues(entry.getValue());
                }
                return;
            }
            throw new IllegalStateException("Check failed.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
