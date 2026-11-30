package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningNextAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ClosedDining;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineMobileOrder;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineNextAvailableReservation;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineWalkupWaitlist;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.Dining;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.NextAvailableTime;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JO\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2&\u0010\r\u001a\u0014\u0012\u0010\b\u0001\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b0\u000b\"\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0086\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper;", "", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "orionWaitTimeProvider", "<init>", "(Lyn/l;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;)V", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ClosedDining;", "closedExperiences", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Dining;", "experiences", "Lcom/disney/wdpro/facility/model/Facility;", "getFacilities", "(Ljava/util/List;[Ljava/util/List;)Ljava/util/List;", "", "facilityType", "getDatabaseId", "(Ljava/lang/String;)Ljava/lang/String;", "diningExperiences", "facilities", EADetailsManagerImpl.GUEST_IDS, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "mapDiningExperienceToOrionDiningExperience", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "facilityList", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "mapClosedExperience", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineResponse;", "response", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "invoke", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineResponse;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "Lyn/l;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiningExperienceAvailabilityResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiningExperienceAvailabilityResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1617#2,9:159\n1869#2:168\n1870#2:170\n1626#2:171\n1617#2,9:172\n1869#2:181\n1870#2:183\n1626#2:184\n1563#2:185\n1634#2,3:186\n1617#2,9:190\n1869#2:199\n295#2,2:200\n774#2:202\n865#2,2:203\n774#2:205\n865#2,2:206\n1870#2:209\n1626#2:210\n1617#2,9:211\n1869#2:220\n295#2,2:221\n1870#2:224\n1626#2:225\n1#3:169\n1#3:182\n1#3:189\n1#3:208\n1#3:223\n*S KotlinDebug\n*F\n+ 1 OrionDiningExperienceAvailabilityResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper\n*L\n41#1:159,9\n41#1:168\n41#1:170\n41#1:171\n48#1:172,9\n48#1:181\n48#1:183\n48#1:184\n70#1:185\n70#1:186,3\n71#1:190,9\n71#1:199\n74#1:200,2\n80#1:202\n80#1:203,2\n81#1:205\n81#1:206,2\n71#1:209\n71#1:210\n141#1:211,9\n141#1:220\n144#1:221,2\n141#1:224\n141#1:225\n41#1:169\n48#1:182\n71#1:208\n141#1:223\n*E\n"})
public final class OrionDiningExperienceAvailabilityResponseMapper {

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final OrionWaitTimeProvider orionWaitTimeProvider;

    @Inject
    public OrionDiningExperienceAvailabilityResponseMapper(@NotNull l lVar, @NotNull OrionWaitTimeProvider orionWaitTimeProvider) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(orionWaitTimeProvider, "orionWaitTimeProvider");
        this.facilityRepository = lVar;
        this.orionWaitTimeProvider = orionWaitTimeProvider;
    }

    private final String getDatabaseId(String facilityType) {
        if (Intrinsics.areEqual(facilityType, "RESTAURANT") || Intrinsics.areEqual(facilityType, "Restaurant")) {
            facilityType = Facility.FacilityDataType.DINING.getType();
        }
        return ";entityType=" + facilityType;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    private final List<Facility> getFacilities(List<ClosedDining> closedExperiences, List<Dining>... experiences) {
        Collection collectionEmptyList;
        String str;
        String id;
        String str2;
        String id2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (List<Dining> list : experiences) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Dining dining : list) {
                    if (dining == null || (id2 = dining.getId()) == null) {
                        str2 = null;
                    } else {
                        Dining.Type type = dining.getType();
                        str2 = id2 + getDatabaseId(type != null ? type.name() : null);
                        if (str2 == null) {
                            str2 = null;
                        }
                    }
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                linkedHashSet.addAll(arrayList);
            }
        }
        if (closedExperiences != null) {
            collectionEmptyList = new ArrayList();
            for (ClosedDining closedDining : closedExperiences) {
                if (closedDining == null || (id = closedDining.getId()) == null) {
                    str = null;
                } else {
                    ClosedDining.Type type2 = closedDining.getType();
                    str = id + getDatabaseId(type2 != null ? type2.name() : null);
                }
                if (str != null) {
                    collectionEmptyList.add(str);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        linkedHashSet.addAll(collectionEmptyList);
        List<Facility> listM = this.facilityRepository.m(CollectionsKt.toList(linkedHashSet));
        Intrinsics.checkNotNullExpressionValue(listM, "findWithIdList(...)");
        return listM;
    }

    private final List<OrionClosedFacility> mapClosedExperience(List<ClosedDining> experiences, List<? extends Facility> facilityList) {
        String id;
        Object next;
        String name;
        String id2;
        ClosedDining.Type type;
        if (experiences == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (ClosedDining closedDining : experiences) {
            OrionClosedFacility orionClosedFacility = null;
            if (closedDining != null && (id = closedDining.getId()) != null) {
                String strValueOf = String.valueOf(closedDining.getReason());
                Iterator<T> it = facilityList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    id2 = ((Facility) next).getId();
                    type = closedDining.getType();
                } while (!Intrinsics.areEqual(id2, id + getDatabaseId(type != null ? type.name() : null)));
                Facility facility = (Facility) next;
                if (facility != null && (name = facility.getName()) != null) {
                    String listImageUrl = facility.getListImageUrl();
                    if (listImageUrl == null) {
                        listImageUrl = "";
                    }
                    String type2 = facility.getType().getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    orionClosedFacility = new OrionClosedFacility(id, type2, strValueOf, name, listImageUrl);
                }
            }
            if (orionClosedFacility != null) {
                arrayList.add(orionClosedFacility);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<OrionDiningExperience> mapDiningExperienceToOrionDiningExperience(List<Dining> diningExperiences, List<? extends Facility> facilities, List<String> guestIds) {
        OrionDiningExperience orionDiningExperience;
        OrionDiningExperience orionDiningExperience2;
        String id;
        Object next;
        String name;
        OrionDiningWalkUp orionDiningWalkUp;
        OrionDiningMobileOrder orionDiningMobileOrder;
        OrionDiningReservation orionDiningReservation;
        String str;
        String displayNextAvailableTime;
        OrionDiningMobileOrder orionDiningMobileOrder2;
        DateTimeFormatter dateTimeFormatter;
        String str2;
        String str3;
        int iIntValue;
        Integer waitTime;
        boolean z;
        Integer waitTime2;
        WaitTimeInfo status;
        String id2;
        Dining.Type type;
        OrionDiningExperienceAvailabilityResponseMapper orionDiningExperienceAvailabilityResponseMapper = this;
        OrionWaitTimeProvider orionWaitTimeProvider = orionDiningExperienceAvailabilityResponseMapper.orionWaitTimeProvider;
        List<? extends Facility> list = facilities;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Facility) it.next()).getId());
        }
        List<String> list2 = !guestIds.isEmpty() ? guestIds : null;
        Map<String, OrionWaitTimeProvider.OrionWaitTimeInfo> waitTimes = orionWaitTimeProvider.getWaitTimes(arrayList, list2 != null ? Integer.valueOf(list2.size()) : null);
        if (diningExperiences == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Dining dining : diningExperiences) {
            if (dining == null || (id = dining.getId()) == null) {
                orionDiningExperience = null;
            } else {
                if (dining.getType() == null) {
                    orionDiningExperience2 = null;
                } else {
                    Iterator<T> it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        id2 = ((Facility) next).getId();
                        type = dining.getType();
                    } while (!Intrinsics.areEqual(id2, id + orionDiningExperienceAvailabilityResponseMapper.getDatabaseId(type != null ? type.name() : null)));
                    Facility facility = (Facility) next;
                    if (facility == null || (name = facility.getName()) == null) {
                        orionDiningExperience2 = null;
                    } else {
                        String listImageUrl = facility.getListImageUrl();
                        List facets = facility.getFacets();
                        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : facets) {
                            if (Intrinsics.areEqual(((FacilityFacet) obj).getCategory(), "cuisine")) {
                                arrayList3.add(obj);
                            }
                        }
                        List facets2 = facility.getFacets();
                        Intrinsics.checkNotNullExpressionValue(facets2, "getFacets(...)");
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : facets2) {
                            FacilityFacet facilityFacet = (FacilityFacet) obj2;
                            if ((Intrinsics.areEqual(facilityFacet.getCategory(), "tableService") && !Intrinsics.areEqual(facilityFacet.getUrlFriendlyId(), "reservations-accepted")) || Intrinsics.areEqual(facilityFacet.getCategory(), "quickService")) {
                                arrayList4.add(obj2);
                            }
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus(arrayList3, arrayList4), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.a
                            public final Object invoke(Object obj3) {
                                return OrionDiningExperienceAvailabilityResponseMapper.mapDiningExperienceToOrionDiningExperience$lambda$2$3((FacilityFacet) obj3);
                            }
                        }, 31, (Object) null);
                        DineWalkupWaitlist walkup = dining.getWalkup();
                        if (walkup != null) {
                            OrionWaitTimeProvider.OrionWaitTimeInfo orionWaitTimeInfo = waitTimes.get(facility.getId());
                            Boolean available = walkup.getAvailable();
                            if (available != null ? available.booleanValue() : false) {
                                if (orionWaitTimeInfo != null || (waitTime = orionWaitTimeInfo.getWaitTime()) == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = waitTime.intValue();
                                }
                                z = iIntValue > 0;
                            } else if ((orionWaitTimeInfo == null || (status = orionWaitTimeInfo.getStatus()) == null || !status.isOperating()) ? false : true) {
                                if (orionWaitTimeInfo != null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = 0;
                                }
                                if (iIntValue > 0) {
                                }
                            }
                            Boolean preexistingPlan = walkup.getPreexistingPlan();
                            orionDiningWalkUp = new OrionDiningWalkUp(z, preexistingPlan != null ? preexistingPlan.booleanValue() : false, (orionWaitTimeInfo == null || (waitTime2 = orionWaitTimeInfo.getWaitTime()) == null) ? null : String.valueOf(waitTime2.intValue()));
                        } else {
                            orionDiningWalkUp = null;
                        }
                        DineMobileOrder mobileOrder = dining.getMobileOrder();
                        if (mobileOrder != null) {
                            if (Intrinsics.areEqual(mobileOrder.getAvailable(), Boolean.TRUE)) {
                                NextAvailableTime nextAvailableTime = mobileOrder.getNextAvailableTime();
                                if (nextAvailableTime != null) {
                                    LocalTime localTimeComponent1 = nextAvailableTime.component1();
                                    String strComponent2 = nextAvailableTime.component2();
                                    LocalTime localTimeComponent3 = nextAvailableTime.component3();
                                    String strComponent4 = nextAvailableTime.component4();
                                    if (localTimeComponent1 != null && (str2 = localTimeComponent1.format((dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_TIME))) != null && strComponent2 != null && localTimeComponent3 != null && (str3 = localTimeComponent3.format(dateTimeFormatter)) != null && strComponent4 != null) {
                                        OrionDiningNextAvailableTime orionDiningNextAvailableTime = new OrionDiningNextAvailableTime(str2, strComponent2, str3, strComponent4, localTimeComponent1, localTimeComponent3);
                                        Boolean available2 = mobileOrder.getAvailable();
                                        boolean zBooleanValue = available2 != null ? available2.booleanValue() : false;
                                        Boolean preexistingPlan2 = mobileOrder.getPreexistingPlan();
                                        orionDiningMobileOrder2 = new OrionDiningMobileOrder(zBooleanValue, preexistingPlan2 != null ? preexistingPlan2.booleanValue() : false, mobileOrder.getWindowId(), orionDiningNextAvailableTime);
                                        orionDiningExperience = null;
                                    }
                                }
                                orionDiningExperience2 = null;
                            } else {
                                Boolean available3 = mobileOrder.getAvailable();
                                boolean zBooleanValue2 = available3 != null ? available3.booleanValue() : false;
                                Boolean preexistingPlan3 = mobileOrder.getPreexistingPlan();
                                boolean zBooleanValue3 = preexistingPlan3 != null ? preexistingPlan3.booleanValue() : false;
                                orionDiningExperience = null;
                                orionDiningMobileOrder2 = new OrionDiningMobileOrder(zBooleanValue2, zBooleanValue3, null, null);
                            }
                            orionDiningMobileOrder = orionDiningMobileOrder2;
                        } else {
                            orionDiningExperience = null;
                            orionDiningMobileOrder = null;
                        }
                        DineNextAvailableReservation dine = dining.getDine();
                        if (dine == null) {
                            orionDiningReservation = orionDiningExperience;
                        } else if (Intrinsics.areEqual(dine.getAvailable(), Boolean.TRUE)) {
                            Boolean available4 = dine.getAvailable();
                            if (available4 != null) {
                                boolean zBooleanValue4 = available4.booleanValue();
                                Boolean preexistingPlan4 = dine.getPreexistingPlan();
                                if (preexistingPlan4 != null) {
                                    boolean zBooleanValue5 = preexistingPlan4.booleanValue();
                                    LocalTime nextAvailableTime2 = dine.getNextAvailableTime();
                                    if (nextAvailableTime2 != null && (str = nextAvailableTime2.format(DateTimeFormatter.ISO_LOCAL_TIME)) != null && (displayNextAvailableTime = dine.getDisplayNextAvailableTime()) != null) {
                                        orionDiningReservation = new OrionDiningReservation(zBooleanValue4, zBooleanValue5, str, displayNextAvailableTime, dine.getNextAvailableTime());
                                    }
                                }
                            }
                        } else {
                            Boolean preexistingPlan5 = dine.getPreexistingPlan();
                            if (preexistingPlan5 != null) {
                                orionDiningReservation = new OrionDiningReservation(false, preexistingPlan5.booleanValue(), null, null, null);
                            }
                        }
                        String type2 = facility.getType().getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        orionDiningExperience2 = new OrionDiningExperience(id, type2, name, strJoinToString$default, listImageUrl, orionDiningWalkUp, orionDiningMobileOrder, orionDiningReservation);
                    }
                }
                if (orionDiningExperience2 != null) {
                    arrayList2.add(orionDiningExperience2);
                }
                orionDiningExperienceAvailabilityResponseMapper = this;
            }
            orionDiningExperience2 = orionDiningExperience;
            if (orionDiningExperience2 != null) {
                arrayList2.add(orionDiningExperience2);
            }
            orionDiningExperienceAvailabilityResponseMapper = this;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mapDiningExperienceToOrionDiningExperience$lambda$2$3(FacilityFacet facilityFacet) {
        String value = facilityFacet.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @NotNull
    public final OrionDiningExperiences invoke(@NotNull DineResponse response, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(guestIds, EADetailsManagerImpl.GUEST_IDS);
        List<Facility> facilities = getFacilities(response.getClosedDining(), response.getPreferredDining(), response.getAvailableDining());
        return new OrionDiningExperiences(mapDiningExperienceToOrionDiningExperience(response.getPreferredDining(), facilities, guestIds), mapDiningExperienceToOrionDiningExperience(response.getAvailableDining(), facilities, guestIds), mapClosedExperience(response.getClosedDining(), facilities));
    }
}
