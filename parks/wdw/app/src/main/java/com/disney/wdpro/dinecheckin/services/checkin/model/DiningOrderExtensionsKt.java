package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.TermsAndContidions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"getGuestPolicyModelList", "", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel$Policy;", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiningOrderExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningOrderExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningOrderExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,16:1\n777#2:17\n873#2,2:18\n1696#2,8:20\n1586#2:28\n1661#2,3:29\n*S KotlinDebug\n*F\n+ 1 DiningOrderExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningOrderExtensionsKt\n*L\n16#1:17\n16#1:18,2\n16#1:20,8\n16#1:28\n16#1:29,3\n*E\n"})
public final class DiningOrderExtensionsKt {
    @NotNull
    public static final List<GuestPoliciesModel.Policy> getGuestPolicyModelList(@NotNull DiningOrder diningOrder) {
        List policies;
        Intrinsics.checkNotNullParameter(diningOrder, "<this>");
        TermsAndContidions termsAndConditions = diningOrder.getTermsAndConditions();
        if (termsAndConditions == null || (policies = termsAndConditions.getPolicies()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : policies) {
            TermsAndContidions.Policy policy = (TermsAndContidions.Policy) obj;
            if (policy.getCategory() != null && policy.getText() != null) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<TermsAndContidions.Policy> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((TermsAndContidions.Policy) obj2).getText())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (TermsAndContidions.Policy policy2 : arrayList2) {
            String category = policy2.getCategory();
            Intrinsics.checkNotNullExpressionValue(category, "getCategory(...)");
            String text = policy2.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            arrayList3.add(new GuestPoliciesModel.Policy(category, text));
        }
        return arrayList3;
    }
}
