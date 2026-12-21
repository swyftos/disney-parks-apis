package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.model.adapter_items.AffiliationItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MembershipsAndPassesUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0014\u001a\u000e\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0018\u00010\b2\u0016\u0010\u0017\u001a\u0012\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\f\u0012\b\u0012\u00060\u0012j\u0002`\u00130\b2\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u00060\u0012j\u0002`\u00130\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ]\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00182\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001d¢\u0006\u0004\b)\u0010%J\u001d\u0010*\u001a\u00020\u00182\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "affiliation", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/service/model/Avatar;", "avatars", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/commons/Time;", "time", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "getManagedGuestMembershipsAndPasses", "(Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;Landroid/content/Context;Ljava/util/List;Lcom/disney/wdpro/profile_ui/MEPConfig;Lcom/disney/wdpro/commons/Time;)Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "Lcom/disney/wdpro/profile_ui/utils/Affiliation;", "affiliations", "Lkotlin/Function1;", "", "transform", "", "getAffiliations", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "filterCaliforniaAffiliations", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/Affiliations;", "guestAffiliations", "Lcom/disney/wdpro/service/model/Profile;", Guest.PROFILE, "getMembershipsAndPassesList", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/Affiliations;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/profile_ui/MEPConfig;Lcom/disney/wdpro/commons/Time;)Ljava/util/List;", "primaryAffiliations", "getUserAffiliationsTypes", "(Lcom/disney/wdpro/service/model/Affiliations;)Ljava/lang/String;", "managedGuestAffiliations", "getManagedGuestsAffiliationsTypes", "(Ljava/util/List;)Ljava/lang/String;", "getUserAffiliationsPassTypeAndOrigin", "getManagedGuestsAffiliationsPassTypeAndOrigin", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipsAndPassesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipsAndPassesUtils.kt\ncom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1#2:167\n1#2:189\n1#2:210\n1655#3,8:168\n766#3:176\n857#3,2:177\n1603#3,9:179\n1855#3:188\n1856#3:190\n1612#3:191\n819#3:192\n847#3,2:193\n1855#3,2:195\n766#3:197\n857#3,2:198\n1603#3,9:200\n1855#3:209\n1856#3:211\n1612#3:212\n1360#3:213\n1446#3,5:214\n1360#3:219\n1446#3,5:220\n766#3:225\n857#3,2:226\n288#3,2:228\n288#3,2:230\n288#3,2:232\n*S KotlinDebug\n*F\n+ 1 MembershipsAndPassesUtils.kt\ncom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils\n*L\n54#1:189\n88#1:210\n50#1:168,8\n52#1:176\n52#1:177,2\n54#1:179,9\n54#1:188\n54#1:190\n54#1:191\n63#1:192\n63#1:193,2\n67#1:195,2\n87#1:197\n87#1:198,2\n88#1:200,9\n88#1:209\n88#1:211\n88#1:212\n127#1:213\n127#1:214,5\n140#1:219\n140#1:220,5\n149#1:225\n149#1:226,2\n158#1:228,2\n159#1:230,2\n160#1:232,2\n*E\n"})
public final class MembershipsAndPassesUtils {
    public static final MembershipsAndPassesUtils INSTANCE = new MembershipsAndPassesUtils();

    private MembershipsAndPassesUtils() {
    }

    public final List<MembershipsAndPassesItem> getMembershipsAndPassesList(Context context, Affiliations affiliations, List<ManagedGuestAffiliation> guestAffiliations, List<Avatar> avatars, Profile profile, MEPConfig mepConfig, Time time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profile, Guest.PROFILE);
        Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
        Intrinsics.checkNotNullParameter(time, "time");
        ArrayList arrayList = new ArrayList();
        List<Affiliations.Affiliation> affiliationsList = affiliations != null ? affiliations.getAffiliationsList() : null;
        List<Affiliations.Affiliation> list = affiliationsList;
        if (list != null && !list.isEmpty()) {
            Affiliations.INSTANCE.sortAffiliationsByType(affiliationsList);
            MembershipsAndPassesItem membershipsAndPassesItem = new MembershipsAndPassesItem(profile.getName());
            membershipsAndPassesItem.setUserFullName(ProfileUtils.getUserFullNameWithMeTag(profile, context));
            Avatar avatar = profile.getAvatar();
            String imageAvatar = avatar != null ? avatar.getImageAvatar() : null;
            membershipsAndPassesItem.setAvatarURL(imageAvatar == null || StringsKt.isBlank(imageAvatar) ? null : imageAvatar);
            MembershipsAndPassesUtils membershipsAndPassesUtils = INSTANCE;
            Intrinsics.checkNotNull(affiliationsList);
            List<Affiliations.Affiliation> listFilterCaliforniaAffiliations = membershipsAndPassesUtils.filterCaliforniaAffiliations(affiliationsList);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listFilterCaliforniaAffiliations) {
                if (hashSet.add(((Affiliations.Affiliation) obj).getAffiliationType())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (Affiliations.Affiliation.AffiliationType.INSTANCE.enumValue(((Affiliations.Affiliation) obj2).getAffiliationType()) != Affiliations.Affiliation.AffiliationType.RESIDENCY) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                AffiliationItem affiliationItemFromAffiliationToAffiliationItem = MembershipsAndPassesItem.INSTANCE.fromAffiliationToAffiliationItem((Affiliations.Affiliation) it.next(), context, time, mepConfig);
                if (affiliationItemFromAffiliationToAffiliationItem != null) {
                    arrayList4.add(affiliationItemFromAffiliationToAffiliationItem);
                }
            }
            membershipsAndPassesItem.setListAffiliations(arrayList4);
            arrayList.add(membershipsAndPassesItem);
        }
        List<ManagedGuestAffiliation> list2 = guestAffiliations;
        if (list2 != null && !list2.isEmpty()) {
            Intrinsics.checkNotNull(guestAffiliations);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : guestAffiliations) {
                List<Affiliations.Affiliation> affiliations2 = ((ManagedGuestAffiliation) obj3).getAffiliations();
                if (affiliations2 != null && !affiliations2.isEmpty()) {
                    arrayList5.add(obj3);
                }
            }
            final C03352 c03352 = new Function2<ManagedGuestAffiliation, ManagedGuestAffiliation, Integer>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getMembershipsAndPassesList.2
                public final Integer invoke(ManagedGuestAffiliation managedGuestAffiliation, ManagedGuestAffiliation managedGuestAffiliation2) {
                    Intrinsics.checkNotNullParameter(managedGuestAffiliation, "affil1");
                    Intrinsics.checkNotNullParameter(managedGuestAffiliation2, "affil2");
                    ManagedGuestAffiliation.ManagedGuestProfile profile2 = managedGuestAffiliation.getProfile();
                    Intrinsics.checkNotNull(profile2);
                    String fullName = profile2.getFullName();
                    Intrinsics.checkNotNull(fullName);
                    ManagedGuestAffiliation.ManagedGuestProfile profile3 = managedGuestAffiliation2.getProfile();
                    Intrinsics.checkNotNull(profile3);
                    String fullName2 = profile3.getFullName();
                    Intrinsics.checkNotNull(fullName2);
                    return Integer.valueOf(StringsKt.compareTo(fullName, fullName2, true));
                }
            };
            Iterator it2 = CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj4, Object obj5) {
                    return MembershipsAndPassesUtils.getMembershipsAndPassesList$lambda$6(c03352, obj4, obj5);
                }
            }).iterator();
            while (it2.hasNext()) {
                Context context2 = context;
                List<Avatar> list3 = avatars;
                MEPConfig mEPConfig = mepConfig;
                Time time2 = time;
                MembershipsAndPassesItem managedGuestMembershipsAndPasses = INSTANCE.getManagedGuestMembershipsAndPasses((ManagedGuestAffiliation) it2.next(), context2, list3, mEPConfig, time2);
                if (managedGuestMembershipsAndPasses != null) {
                    arrayList.add(managedGuestMembershipsAndPasses);
                }
                context = context2;
                avatars = list3;
                mepConfig = mEPConfig;
                time = time2;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getMembershipsAndPassesList$lambda$6(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final MembershipsAndPassesItem getManagedGuestMembershipsAndPasses(ManagedGuestAffiliation affiliation, Context context, List<Avatar> avatars, MEPConfig mepConfig, Time time) {
        Affiliations.INSTANCE.sortAffiliationsByType(affiliation.getAffiliations());
        List<Affiliations.Affiliation> affiliations = affiliation.getAffiliations();
        Intrinsics.checkNotNull(affiliations);
        ArrayList arrayList = new ArrayList();
        for (Object obj : affiliations) {
            if (Affiliations.Affiliation.AffiliationType.INSTANCE.enumValue(((Affiliations.Affiliation) obj).getAffiliationType()) != Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AffiliationItem affiliationItemFromAffiliationToAffiliationItem = MembershipsAndPassesItem.INSTANCE.fromAffiliationToAffiliationItem((Affiliations.Affiliation) it.next(), context, time, mepConfig);
            if (affiliationItemFromAffiliationToAffiliationItem != null) {
                arrayList2.add(affiliationItemFromAffiliationToAffiliationItem);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return null;
        }
        ManagedGuestAffiliation.ManagedGuestProfile profile = affiliation.getProfile();
        Intrinsics.checkNotNull(profile);
        MembershipsAndPassesItem membershipsAndPassesItem = new MembershipsAndPassesItem(profile.getManagedGuestProfileName());
        ManagedGuestAffiliation.ManagedGuestProfile profile2 = affiliation.getProfile();
        Intrinsics.checkNotNull(profile2);
        membershipsAndPassesItem.setUserFullName(ProfileUtils.getManagedGuestFullName(profile2, context));
        ManagedGuestAffiliation.ManagedGuestProfile profile3 = affiliation.getProfile();
        Intrinsics.checkNotNull(profile3);
        membershipsAndPassesItem.setAvatarURL(AvatarUtils.findAvatar(profile3.getAvatarId(), avatars));
        membershipsAndPassesItem.setListAffiliations(arrayList2);
        return membershipsAndPassesItem;
    }

    public final String getUserAffiliationsTypes(Affiliations primaryAffiliations) {
        Intrinsics.checkNotNullParameter(primaryAffiliations, "primaryAffiliations");
        if (!primaryAffiliations.getAffiliationsList().isEmpty()) {
            return CollectionsKt.joinToString$default(primaryAffiliations.getAffiliationsList(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Affiliations.Affiliation, CharSequence>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getUserAffiliationsTypes.1
                public final CharSequence invoke(Affiliations.Affiliation affiliation) {
                    Intrinsics.checkNotNullParameter(affiliation, "it");
                    String affiliationType = affiliation.getAffiliationType();
                    Intrinsics.checkNotNull(affiliationType);
                    return affiliationType;
                }
            }, 30, (Object) null);
        }
        return "None";
    }

    public final String getManagedGuestsAffiliationsTypes(List<ManagedGuestAffiliation> managedGuestAffiliations) {
        ArrayList arrayList;
        if (managedGuestAffiliations != null) {
            arrayList = new ArrayList();
            Iterator<T> it = managedGuestAffiliations.iterator();
            while (it.hasNext()) {
                List<Affiliations.Affiliation> affiliations = ((ManagedGuestAffiliation) it.next()).getAffiliations();
                Intrinsics.checkNotNull(affiliations);
                CollectionsKt.addAll(arrayList, affiliations);
            }
        } else {
            arrayList = null;
        }
        return getAffiliations(arrayList, new Function1<Affiliations.Affiliation, CharSequence>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getManagedGuestsAffiliationsTypes.2
            public final CharSequence invoke(Affiliations.Affiliation affiliation) {
                Intrinsics.checkNotNullParameter(affiliation, "it");
                String affiliationType = affiliation.getAffiliationType();
                Intrinsics.checkNotNull(affiliationType);
                return affiliationType;
            }
        });
    }

    public final String getUserAffiliationsPassTypeAndOrigin(Affiliations primaryAffiliations) {
        Intrinsics.checkNotNullParameter(primaryAffiliations, "primaryAffiliations");
        return getAffiliations(primaryAffiliations.getAffiliationsList(), new Function1<Affiliations.Affiliation, CharSequence>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getUserAffiliationsPassTypeAndOrigin.1
            public final CharSequence invoke(Affiliations.Affiliation affiliation) {
                Intrinsics.checkNotNullParameter(affiliation, "it");
                return affiliation.getOrigin() + affiliation.getPassType();
            }
        });
    }

    public final String getManagedGuestsAffiliationsPassTypeAndOrigin(List<ManagedGuestAffiliation> managedGuestAffiliations) {
        ArrayList arrayList;
        if (managedGuestAffiliations != null) {
            arrayList = new ArrayList();
            Iterator<T> it = managedGuestAffiliations.iterator();
            while (it.hasNext()) {
                List<Affiliations.Affiliation> affiliations = ((ManagedGuestAffiliation) it.next()).getAffiliations();
                Intrinsics.checkNotNull(affiliations);
                CollectionsKt.addAll(arrayList, affiliations);
            }
        } else {
            arrayList = null;
        }
        return getAffiliations(arrayList, new Function1<Affiliations.Affiliation, CharSequence>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getManagedGuestsAffiliationsPassTypeAndOrigin.2
            public final CharSequence invoke(Affiliations.Affiliation affiliation) {
                Intrinsics.checkNotNullParameter(affiliation, "it");
                return affiliation.getOrigin() + affiliation.getPassType();
            }
        });
    }

    private final String getAffiliations(List<Affiliations.Affiliation> affiliations, final Function1<? super Affiliations.Affiliation, ? extends CharSequence> transform) {
        List<Affiliations.Affiliation> list = affiliations;
        if (list != null && !list.isEmpty()) {
            Intrinsics.checkNotNull(affiliations);
            ArrayList arrayList = new ArrayList();
            for (Object obj : affiliations) {
                if (Intrinsics.areEqual(((Affiliations.Affiliation) obj).getAffiliationType(), Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue())) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Affiliations.Affiliation, CharSequence>() { // from class: com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils.getAffiliations.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public final CharSequence invoke(Affiliations.Affiliation affiliation) {
                    Intrinsics.checkNotNullParameter(affiliation, "it");
                    return (CharSequence) transform.invoke(affiliation);
                }
            }, 30, (Object) null);
        }
        return "None";
    }

    private final List<Affiliations.Affiliation> filterCaliforniaAffiliations(List<Affiliations.Affiliation> affiliations) {
        Object obj;
        Object next;
        Object next2;
        List<Affiliations.Affiliation> list = affiliations;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Affiliations.Affiliation) next).getAffiliationType(), Affiliations.Affiliation.AffiliationType.CAL_RESIDENT.name()));
        Affiliations.Affiliation affiliation = (Affiliations.Affiliation) next;
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((Affiliations.Affiliation) next2).getAffiliationType(), Affiliations.Affiliation.AffiliationType.SOCAL_RESIDENT.name()));
        Affiliations.Affiliation affiliation2 = (Affiliations.Affiliation) next2;
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((Affiliations.Affiliation) obj2).getAffiliationType(), Affiliations.Affiliation.AffiliationType.NOCAL_RESIDENT.name())) {
                obj = obj2;
                break;
            }
        }
        Affiliations.Affiliation affiliation3 = (Affiliations.Affiliation) obj;
        List<Affiliations.Affiliation> mutableList = CollectionsKt.toMutableList(affiliations);
        if (affiliation != null && affiliation2 != null) {
            mutableList.remove(affiliation);
        }
        if (affiliation != null && affiliation3 != null) {
            mutableList.remove(affiliation3);
        }
        return mutableList;
    }
}
