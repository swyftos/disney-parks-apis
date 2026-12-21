package p144kotlin.reflect.jvm.internal.impl.resolve;

import A.g;
import A.h;
import Ka.l;
import java.util.Collection;
import java.util.LinkedList;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p144kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import p337za.G;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(Collection<? extends H> collection, l<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        C4448t.f(collection, "<this>");
        C4448t.f(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetCreate = SmartSet.Companion.create();
        while (!linkedList.isEmpty()) {
            Object objL0 = C4423q.l0(linkedList);
            final SmartSet smartSetCreate2 = SmartSet.Companion.create();
            Collection<g> collectionExtractMembersOverridableInBothWays = OverridingUtil.extractMembersOverridableInBothWays(objL0, linkedList, descriptorByHandle, new l(smartSetCreate2) { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$$Lambda$1
                private final SmartSet arg$0;

                {
                    this.arg$0 = smartSetCreate2;
                }

                @Override // Ka.l
                public Object invoke(Object obj) {
                    return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup$lambda$2(this.arg$0, obj);
                }
            });
            C4448t.e(collectionExtractMembersOverridableInBothWays, "extractMembersOverridableInBothWays(...)");
            if (collectionExtractMembersOverridableInBothWays.size() == 1 && smartSetCreate2.isEmpty()) {
                Object objN0 = C4423q.N0(collectionExtractMembersOverridableInBothWays);
                C4448t.e(objN0, "single(...)");
                smartSetCreate.add(objN0);
            } else {
                h hVar = (Object) OverridingUtil.selectMostSpecificMember(collectionExtractMembersOverridableInBothWays, descriptorByHandle);
                CallableDescriptor callableDescriptorInvoke = descriptorByHandle.invoke(hVar);
                for (g gVar : collectionExtractMembersOverridableInBothWays) {
                    C4448t.c(gVar);
                    if (!OverridingUtil.isMoreSpecific(callableDescriptorInvoke, descriptorByHandle.invoke(gVar))) {
                        smartSetCreate2.add(gVar);
                    }
                }
                if (!smartSetCreate2.isEmpty()) {
                    smartSetCreate.addAll(smartSetCreate2);
                }
                smartSetCreate.add(hVar);
            }
        }
        return smartSetCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G selectMostSpecificInEachOverridableGroup$lambda$2(SmartSet smartSet, Object obj) {
        C4448t.c(obj);
        smartSet.add(obj);
        return G.f62060a;
    }
}
