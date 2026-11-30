package com.disney.wdpro.mmdp.data.ext.passes;

import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0005"}, d2 = {"filterActivePasses", "", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "anyActivePass", "", "mmdp-data_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPassesCollectionsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassesCollectionsExtensions.kt\ncom/disney/wdpro/mmdp/data/ext/passes/PassesCollectionsExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n774#2:21\n865#2,2:22\n1761#2,3:24\n*S KotlinDebug\n*F\n+ 1 PassesCollectionsExtensions.kt\ncom/disney/wdpro/mmdp/data/ext/passes/PassesCollectionsExtensionsKt\n*L\n13#1:21\n13#1:22,2\n19#1:24,3\n*E\n"})
public final class PassesCollectionsExtensionsKt {
    public static final boolean anyActivePass(@NotNull List<MmdpDigitalPassInformation> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<MmdpDigitalPassInformation> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((MmdpDigitalPassInformation) it.next()).isActivePass()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final List<MmdpDigitalPassInformation> filterActivePasses(@NotNull List<MmdpDigitalPassInformation> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MmdpDigitalPassInformation) obj).isActivePass()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
