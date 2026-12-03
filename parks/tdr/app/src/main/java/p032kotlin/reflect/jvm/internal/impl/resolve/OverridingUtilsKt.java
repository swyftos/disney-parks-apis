package p032kotlin.reflect.jvm.internal.impl.resolve;

import A8.D;
import Ka.l;
import java.util.Collection;
import java.util.LinkedList;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import p032kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import p079za.G;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(Collection<? extends H> collection, l<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        C1346t.f(collection, "<this>");
        C1346t.f(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetCreate = SmartSet.Companion.create();
        while (!linkedList.isEmpty()) {
            Object objL0 = C1321q.l0(linkedList);
            final SmartSet smartSetCreate2 = SmartSet.Companion.create();
            Collection<D.DeepLinkRestaurantFound> collectionExtractMembersOverridableInBothWays = OverridingUtil.extractMembersOverridableInBothWays(objL0, linkedList, descriptorByHandle, new l(smartSetCreate2) { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$$Lambda$1
                private final SmartSet arg$0;

                {
                    this.arg$0 = smartSetCreate2;
                }

                @Override // Ka.l
                public Object invoke(Object obj) {
                    return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup$lambda$2(this.arg$0, obj);
                }
            });
            C1346t.e(collectionExtractMembersOverridableInBothWays, "extractMembersOverridableInBothWays(...)");
            if (collectionExtractMembersOverridableInBothWays.size() == 1 && smartSetCreate2.isEmpty()) {
                Object objN0 = C1321q.N0(collectionExtractMembersOverridableInBothWays);
                C1346t.e(objN0, "single(...)");
                smartSetCreate.add(objN0);
            } else {
                D.ErrorsSaved errorsSaved = (Object) OverridingUtil.selectMostSpecificMember(collectionExtractMembersOverridableInBothWays, descriptorByHandle);
                CallableDescriptor callableDescriptorInvoke = descriptorByHandle.invoke(errorsSaved);
                for (D.DeepLinkRestaurantFound deepLinkRestaurantFound : collectionExtractMembersOverridableInBothWays) {
                    C1346t.c(deepLinkRestaurantFound);
                    if (!OverridingUtil.isMoreSpecific(callableDescriptorInvoke, descriptorByHandle.invoke(deepLinkRestaurantFound))) {
                        smartSetCreate2.add(deepLinkRestaurantFound);
                    }
                }
                if (!smartSetCreate2.isEmpty()) {
                    smartSetCreate.addAll(smartSetCreate2);
                }
                smartSetCreate.add(errorsSaved);
            }
        }
        return smartSetCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G selectMostSpecificInEachOverridableGroup$lambda$2(SmartSet smartSet, Object obj) {
        C1346t.c(obj);
        smartSet.add(obj);
        return G.a;
    }
}
