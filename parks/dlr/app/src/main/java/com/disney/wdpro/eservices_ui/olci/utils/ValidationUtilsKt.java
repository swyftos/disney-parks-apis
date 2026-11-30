package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"areAllFieldsNull", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nValidationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/ValidationUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1740#2,3:52\n*S KotlinDebug\n*F\n+ 1 ValidationUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/ValidationUtilsKt\n*L\n45#1:52,3\n*E\n"})
public final class ValidationUtilsKt {
    public static final boolean areAllFieldsNull(@NotNull CheckInData checkInData) {
        Intrinsics.checkNotNullParameter(checkInData, "<this>");
        Collection memberProperties = KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(checkInData.getClass()));
        if ((memberProperties instanceof Collection) && memberProperties.isEmpty()) {
            return true;
        }
        Iterator it = memberProperties.iterator();
        while (it.hasNext()) {
            if (((KProperty1) it.next()).getGetter().call(new Object[]{checkInData}) != null) {
                return false;
            }
        }
        return true;
    }
}
