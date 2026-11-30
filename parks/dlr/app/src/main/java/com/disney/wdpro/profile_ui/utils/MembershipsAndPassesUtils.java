package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.AffiliationItem;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0014\u001a\u000e\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0018\u00010\b2\u0016\u0010\u0017\u001a\u0012\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\f\u0012\b\u0012\u00060\u0012j\u0002`\u00130\b2\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u00060\u0012j\u0002`\u00130\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ]\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\u001d\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001d¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u00182\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001d¢\u0006\u0004\b0\u0010,J\u001d\u00101\u001a\u00020\u00182\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b1\u0010/¨\u00062"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "affiliation", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/service/model/Avatar;", "avatars", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "getManagedGuestMembershipsAndPasses", "(Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;Landroid/content/Context;Ljava/util/List;Lcom/disney/wdpro/profile_ui/MEPConfig;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "Lcom/disney/wdpro/profile_ui/utils/Affiliation;", AnalyticsConstants.AFFILIATIONS, "Lkotlin/Function1;", "", "transform", "", "getAffiliations", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "filterCaliforniaAffiliations", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/Affiliations;", "guestAffiliations", "Lcom/disney/wdpro/service/model/Profile;", ProfileBaseFragment.PROFILE_ARG, "getMembershipsAndPassesList", "(Landroid/content/Context;Lcom/disney/wdpro/service/model/Affiliations;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/profile_ui/MEPConfig;Lcom/disney/wdpro/commons/x;)Ljava/util/List;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "affiliationsEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "getLinkMembershipItem", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "primaryAffiliations", "getUserAffiliationsTypes", "(Lcom/disney/wdpro/service/model/Affiliations;)Ljava/lang/String;", "managedGuestAffiliations", "getManagedGuestsAffiliationsTypes", "(Ljava/util/List;)Ljava/lang/String;", "getUserAffiliationsPassTypeAndOrigin", "getManagedGuestsAffiliationsPassTypeAndOrigin", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMembershipsAndPassesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipsAndPassesUtils.kt\ncom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1#2:167\n1#2:189\n1#2:210\n1669#3,8:168\n774#3:176\n865#3,2:177\n1617#3,9:179\n1869#3:188\n1870#3:190\n1626#3:191\n827#3:192\n855#3,2:193\n1869#3,2:195\n774#3:197\n865#3,2:198\n1617#3,9:200\n1869#3:209\n1870#3:211\n1626#3:212\n1374#3:213\n1460#3,5:214\n1374#3:219\n1460#3,5:220\n774#3:225\n865#3,2:226\n295#3,2:228\n295#3,2:230\n295#3,2:232\n*S KotlinDebug\n*F\n+ 1 MembershipsAndPassesUtils.kt\ncom/disney/wdpro/profile_ui/utils/MembershipsAndPassesUtils\n*L\n54#1:189\n88#1:210\n50#1:168,8\n52#1:176\n52#1:177,2\n54#1:179,9\n54#1:188\n54#1:190\n54#1:191\n63#1:192\n63#1:193,2\n67#1:195,2\n87#1:197\n87#1:198,2\n88#1:200,9\n88#1:209\n88#1:211\n88#1:212\n127#1:213\n127#1:214,5\n140#1:219\n140#1:220,5\n149#1:225\n149#1:226,2\n158#1:228,2\n159#1:230,2\n160#1:232,2\n*E\n"})
public final class MembershipsAndPassesUtils {

    @NotNull
    public static final MembershipsAndPassesUtils INSTANCE = new MembershipsAndPassesUtils();

    private MembershipsAndPassesUtils() {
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
        } while (!Intrinsics.areEqual(((Affiliations.Affiliation) next).getAffiliationType(), "CAL_RESIDENT"));
        Affiliations.Affiliation affiliation = (Affiliations.Affiliation) next;
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((Affiliations.Affiliation) next2).getAffiliationType(), "SOCAL_RESIDENT"));
        Affiliations.Affiliation affiliation2 = (Affiliations.Affiliation) next2;
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((Affiliations.Affiliation) obj2).getAffiliationType(), "NOCAL_RESIDENT")) {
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

    private final String getAffiliations(List<Affiliations.Affiliation> affiliations, final Function1<? super Affiliations.Affiliation, ? extends CharSequence> transform) {
        List<Affiliations.Affiliation> list = affiliations;
        if (list == null || list.isEmpty()) {
            return AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA;
        }
        Intrinsics.checkNotNull(affiliations);
        ArrayList arrayList = new ArrayList();
        for (Object obj : affiliations) {
            if (Intrinsics.areEqual(((Affiliations.Affiliation) obj).getAffiliationType(), Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, Constants.PIPE_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.profile_ui.utils.i
            public final Object invoke(Object obj2) {
                return MembershipsAndPassesUtils.getAffiliations$lambda$1(transform, (Affiliations.Affiliation) obj2);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getAffiliations$lambda$1(Function1 function1, Affiliations.Affiliation affiliation) {
        Intrinsics.checkNotNullParameter(affiliation, "it");
        return (CharSequence) function1.invoke(affiliation);
    }

    private final MembershipsAndPassesItem getManagedGuestMembershipsAndPasses(ManagedGuestAffiliation affiliation, Context context, List<Avatar> avatars, MEPConfig mepConfig, x time) {
        Affiliations.Companion.sortAffiliationsByType(affiliation.getAffiliations());
        List affiliations = affiliation.getAffiliations();
        Intrinsics.checkNotNull(affiliations);
        ArrayList arrayList = new ArrayList();
        for (Object obj : affiliations) {
            if (Affiliations.Affiliation.AffiliationType.Companion.enumValue(((Affiliations.Affiliation) obj).getAffiliationType()) != Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getManagedGuestsAffiliationsPassTypeAndOrigin$lambda$1(Affiliations.Affiliation affiliation) {
        Intrinsics.checkNotNullParameter(affiliation, "it");
        return affiliation.getOrigin() + affiliation.getPassType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getManagedGuestsAffiliationsTypes$lambda$1(Affiliations.Affiliation affiliation) {
        Intrinsics.checkNotNullParameter(affiliation, "it");
        String affiliationType = affiliation.getAffiliationType();
        Intrinsics.checkNotNull(affiliationType);
        return affiliationType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getMembershipsAndPassesList$lambda$2(ManagedGuestAffiliation managedGuestAffiliation, ManagedGuestAffiliation managedGuestAffiliation2) {
        Intrinsics.checkNotNullParameter(managedGuestAffiliation, "affil1");
        Intrinsics.checkNotNullParameter(managedGuestAffiliation2, "affil2");
        ManagedGuestAffiliation.ManagedGuestProfile profile = managedGuestAffiliation.getProfile();
        Intrinsics.checkNotNull(profile);
        String fullName = profile.getFullName();
        Intrinsics.checkNotNull(fullName);
        ManagedGuestAffiliation.ManagedGuestProfile profile2 = managedGuestAffiliation2.getProfile();
        Intrinsics.checkNotNull(profile2);
        String fullName2 = profile2.getFullName();
        Intrinsics.checkNotNull(fullName2);
        return StringsKt.compareTo(fullName, fullName2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getMembershipsAndPassesList$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getUserAffiliationsPassTypeAndOrigin$lambda$0(Affiliations.Affiliation affiliation) {
        Intrinsics.checkNotNullParameter(affiliation, "it");
        return affiliation.getOrigin() + affiliation.getPassType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getUserAffiliationsTypes$lambda$0(Affiliations.Affiliation affiliation) {
        Intrinsics.checkNotNullParameter(affiliation, "it");
        String affiliationType = affiliation.getAffiliationType();
        Intrinsics.checkNotNull(affiliationType);
        return affiliationType;
    }

    @NotNull
    public final LinkMembershipItem getLinkMembershipItem(@NotNull ProfileManager.AffiliationsEvent affiliationsEvent, @NotNull ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(affiliationsEvent, "affiliationsEvent");
        Intrinsics.checkNotNullParameter(profilePluginProvider, "profilePluginProvider");
        LinkMembershipItem linkMembershipItem = profilePluginProvider.getLinkMembershipItem();
        if (affiliationsEvent.isSuccess()) {
            linkMembershipItem.onAffiliationResult(affiliationsEvent.getUserAffiliations());
        }
        return linkMembershipItem;
    }

    @NotNull
    public final String getManagedGuestsAffiliationsPassTypeAndOrigin(@Nullable List<ManagedGuestAffiliation> managedGuestAffiliations) {
        ArrayList arrayList;
        if (managedGuestAffiliations != null) {
            arrayList = new ArrayList();
            Iterator<T> it = managedGuestAffiliations.iterator();
            while (it.hasNext()) {
                List affiliations = ((ManagedGuestAffiliation) it.next()).getAffiliations();
                Intrinsics.checkNotNull(affiliations);
                CollectionsKt.addAll(arrayList, affiliations);
            }
        } else {
            arrayList = null;
        }
        return getAffiliations(arrayList, new Function1() { // from class: com.disney.wdpro.profile_ui.utils.c
            public final Object invoke(Object obj) {
                return MembershipsAndPassesUtils.getManagedGuestsAffiliationsPassTypeAndOrigin$lambda$1((Affiliations.Affiliation) obj);
            }
        });
    }

    @NotNull
    public final String getManagedGuestsAffiliationsTypes(@Nullable List<ManagedGuestAffiliation> managedGuestAffiliations) {
        ArrayList arrayList;
        if (managedGuestAffiliations != null) {
            arrayList = new ArrayList();
            Iterator<T> it = managedGuestAffiliations.iterator();
            while (it.hasNext()) {
                List affiliations = ((ManagedGuestAffiliation) it.next()).getAffiliations();
                Intrinsics.checkNotNull(affiliations);
                CollectionsKt.addAll(arrayList, affiliations);
            }
        } else {
            arrayList = null;
        }
        return getAffiliations(arrayList, new Function1() { // from class: com.disney.wdpro.profile_ui.utils.g
            public final Object invoke(Object obj) {
                return MembershipsAndPassesUtils.getManagedGuestsAffiliationsTypes$lambda$1((Affiliations.Affiliation) obj);
            }
        });
    }

    @NotNull
    public final List<MembershipsAndPassesItem> getMembershipsAndPassesList(@NotNull Context context, @Nullable Affiliations affiliations, @Nullable List<ManagedGuestAffiliation> guestAffiliations, @Nullable List<Avatar> avatars, @NotNull Profile profile, @NotNull MEPConfig mepConfig, @NotNull x time) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profile, ProfileBaseFragment.PROFILE_ARG);
        Intrinsics.checkNotNullParameter(mepConfig, "mepConfig");
        Intrinsics.checkNotNullParameter(time, "time");
        ArrayList arrayList = new ArrayList();
        List<Affiliations.Affiliation> affiliationsList = affiliations != null ? affiliations.getAffiliationsList() : null;
        List<Affiliations.Affiliation> list = affiliationsList;
        if (list != null && !list.isEmpty()) {
            Affiliations.Companion.sortAffiliationsByType(affiliationsList);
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
                if (Affiliations.Affiliation.AffiliationType.Companion.enumValue(((Affiliations.Affiliation) obj2).getAffiliationType()) != Affiliations.Affiliation.AffiliationType.RESIDENCY) {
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
                List affiliations2 = ((ManagedGuestAffiliation) obj3).getAffiliations();
                if (affiliations2 != null && !affiliations2.isEmpty()) {
                    arrayList5.add(obj3);
                }
            }
            final Function2 function2 = new Function2() { // from class: com.disney.wdpro.profile_ui.utils.e
                public final Object invoke(Object obj4, Object obj5) {
                    return Integer.valueOf(MembershipsAndPassesUtils.getMembershipsAndPassesList$lambda$2((ManagedGuestAffiliation) obj4, (ManagedGuestAffiliation) obj5));
                }
            };
            Iterator it2 = CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.disney.wdpro.profile_ui.utils.f
                @Override // java.util.Comparator
                public final int compare(Object obj4, Object obj5) {
                    return MembershipsAndPassesUtils.getMembershipsAndPassesList$lambda$3(function2, obj4, obj5);
                }
            }).iterator();
            while (it2.hasNext()) {
                Context context2 = context;
                List<Avatar> list3 = avatars;
                MEPConfig mEPConfig = mepConfig;
                x xVar = time;
                MembershipsAndPassesItem managedGuestMembershipsAndPasses = INSTANCE.getManagedGuestMembershipsAndPasses((ManagedGuestAffiliation) it2.next(), context2, list3, mEPConfig, xVar);
                if (managedGuestMembershipsAndPasses != null) {
                    arrayList.add(managedGuestMembershipsAndPasses);
                }
                context = context2;
                avatars = list3;
                mepConfig = mEPConfig;
                time = xVar;
            }
        }
        return arrayList;
    }

    @NotNull
    public final String getUserAffiliationsPassTypeAndOrigin(@NotNull Affiliations primaryAffiliations) {
        Intrinsics.checkNotNullParameter(primaryAffiliations, "primaryAffiliations");
        return getAffiliations(primaryAffiliations.getAffiliationsList(), new Function1() { // from class: com.disney.wdpro.profile_ui.utils.d
            public final Object invoke(Object obj) {
                return MembershipsAndPassesUtils.getUserAffiliationsPassTypeAndOrigin$lambda$0((Affiliations.Affiliation) obj);
            }
        });
    }

    @NotNull
    public final String getUserAffiliationsTypes(@NotNull Affiliations primaryAffiliations) {
        Intrinsics.checkNotNullParameter(primaryAffiliations, "primaryAffiliations");
        return !primaryAffiliations.getAffiliationsList().isEmpty() ? CollectionsKt.joinToString$default(primaryAffiliations.getAffiliationsList(), Constants.PIPE_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.profile_ui.utils.h
            public final Object invoke(Object obj) {
                return MembershipsAndPassesUtils.getUserAffiliationsTypes$lambda$0((Affiliations.Affiliation) obj);
            }
        }, 30, (Object) null) : AnalyticsConstants.MEMBERSHIPS_AND_PASSES_NONE_DATA;
    }
}
