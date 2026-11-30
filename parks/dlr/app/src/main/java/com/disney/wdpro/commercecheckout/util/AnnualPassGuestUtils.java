package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a-\u0010\u0007\u001a\u00020\u00062\u001e\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"", "Lcom/disney/wdpro/commercecheckout/util/SerializablePair;", "Lcom/disney/wdpro/bookingservices/checkout/UserDataContainer;", "Lcom/google/common/base/p;", "", "userDataContainers", "", "hasDuplicatedItems", "(Ljava/util/List;)Z", "Lcom/disney/wdpro/bookingservices/product/AgeGroup;", "ageGroup", "getAgeRangeDescription", "(Lcom/disney/wdpro/bookingservices/product/AgeGroup;)Ljava/lang/String;", "AGE_GROUP_CHILD", "Ljava/lang/String;", "AGE_GROUP_ADULT", "AGE_GROUP_ALL_AGES", "commerce-checkout-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "AnnualPassGuestUtils")
@SourceDebugExtension({"SMAP\nAnnualPassGuestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnualPassGuestUtils.kt\ncom/disney/wdpro/commercecheckout/util/AnnualPassGuestUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1563#2:47\n1634#2,3:48\n1869#2:51\n1788#2,4:52\n1870#2:56\n*S KotlinDebug\n*F\n+ 1 AnnualPassGuestUtils.kt\ncom/disney/wdpro/commercecheckout/util/AnnualPassGuestUtils\n*L\n18#1:47\n18#1:48,3\n20#1:51\n21#1:52,4\n20#1:56\n*E\n"})
public final class AnnualPassGuestUtils {

    @NotNull
    public static final String AGE_GROUP_ADULT = "(Ages 10+)";

    @NotNull
    public static final String AGE_GROUP_ALL_AGES = "(Ages 3+)";

    @NotNull
    public static final String AGE_GROUP_CHILD = "(Ages 3-9)";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AgeGroup.ALL_AGES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String getAgeRangeDescription(@Nullable AgeGroup ageGroup) {
        if (ageGroup == null) {
            return "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[ageGroup.ordinal()];
        if (i == 1) {
            return "(Ages 10+)";
        }
        if (i != 2) {
            return i != 3 ? "" : "(Ages 3+)";
        }
        return AGE_GROUP_CHILD;
    }

    public static final boolean hasDuplicatedItems(@NotNull List<SerializablePair<UserDataContainer, p<String>>> list) {
        int i;
        Intrinsics.checkNotNullParameter(list, "userDataContainers");
        List<SerializablePair<UserDataContainer, p<String>>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((UserDataContainer) ((SerializablePair) it.next()).first);
        }
        List<UserDataContainer> list3 = CollectionsKt.toList(arrayList);
        Iterator it2 = list3.iterator();
        do {
            i = 0;
            if (!it2.hasNext()) {
                return false;
            }
            UserDataContainer userDataContainer = (UserDataContainer) it2.next();
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (UserDataContainer userDataContainer2 : list3) {
                    if (userDataContainer2.isMe() == userDataContainer.isMe() && Intrinsics.areEqual(userDataContainer2.getSwid(), userDataContainer.getSwid())) {
                        SettablePersonName personName = userDataContainer2.getPersonName();
                        p firstName = personName != null ? personName.getFirstName() : null;
                        SettablePersonName personName2 = userDataContainer.getPersonName();
                        if (Intrinsics.areEqual(firstName, personName2 != null ? personName2.getFirstName() : null)) {
                            SettablePersonName personName3 = userDataContainer2.getPersonName();
                            p lastName = personName3 != null ? personName3.getLastName() : null;
                            SettablePersonName personName4 = userDataContainer.getPersonName();
                            if (Intrinsics.areEqual(lastName, personName4 != null ? personName4.getLastName() : null) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
            }
        } while (i <= 1);
        return true;
    }
}
