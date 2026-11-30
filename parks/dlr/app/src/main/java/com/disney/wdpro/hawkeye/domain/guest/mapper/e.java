package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeSimpleGuest;
import com.disney.wdpro.hawkeye.domain.avatar.HawkeyeGuestAvatarConfig;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.Guest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u00182\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/e;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/avatar/d;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/c;", "simpleGuestMapper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/c;)V", "Lfu/l;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "avatars", StringUtils.EMPTY, "isPrimary", "Lmt/b;", "bondedDevices", "c", "(Lfu/l;Ljava/util/Map;ZLjava/util/List;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lfu/l$a;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "b", "(Lfu/l$a;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$c;", "Lfu/l$b;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "d", "(Lfu/l$b;Ljava/util/List;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$e;", "input", "a", "(Lcom/disney/wdpro/hawkeye/domain/avatar/d;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestAvatarToHubGuestMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestAvatarToHubGuestMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeGuestAvatarToHubGuestMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,77:1\n1617#2,9:78\n1869#2:87\n1870#2:89\n1626#2:90\n1617#2,9:92\n1869#2:101\n1870#2:103\n1626#2:104\n1#3:88\n1#3:91\n1#3:102\n1#3:117\n136#4,9:105\n216#4:114\n217#4:118\n145#4:119\n1400#5,2:115\n1400#5,2:120\n1400#5,2:122\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestAvatarToHubGuestMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeGuestAvatarToHubGuestMapper\n*L\n34#1:78,9\n34#1:87\n34#1:89\n34#1:90\n52#1:92,9\n52#1:101\n52#1:103\n52#1:104\n34#1:88\n52#1:102\n55#1:117\n55#1:105,9\n55#1:114\n55#1:118\n55#1:119\n56#1:115,2\n63#1:120,2\n73#1:122,2\n*E\n"})
public final class e implements ModelMapper<HawkeyeGuestAvatarConfig, List<? extends HawkeyeHubGuest>> {

    @NotNull
    private final c simpleGuestMapper;

    @Inject
    public e(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "simpleGuestMapper");
        this.simpleGuestMapper = cVar;
    }

    private final HawkeyeHubGuest.c b(Guest.a aVar) {
        for (HawkeyeHubGuest.c cVar : HawkeyeHubGuest.c.values()) {
            if (Intrinsics.areEqual(cVar.getValue(), aVar.name())) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    private final HawkeyeHubGuest c(Guest guest, Map<String, MAAvatarDTO> map, boolean z, List<HawkeyeDevice> list) {
        Guest.b status;
        HawkeyeHubGuest.e eVarD;
        List listEmptyList;
        Map mapEmptyMap;
        HawkeyeHubGuest.d dVar;
        HawkeyeSimpleGuest hawkeyeSimpleGuestA = this.simpleGuestMapper.a(guest, z, map.get(guest.getFavoriteCharacterId()));
        if (hawkeyeSimpleGuestA == null || (status = guest.getStatus()) == null || (eVarD = d(status, list)) == null) {
            return null;
        }
        List<Guest.a> listA = guest.a();
        if (listA != null) {
            listEmptyList = new ArrayList();
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                HawkeyeHubGuest.c cVarB = b((Guest.a) it.next());
                if (cVarB != null) {
                    listEmptyList.add(cVarB);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Map<String, Integer> mapE = guest.e();
        if (mapE != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Integer> entry : mapE.entrySet()) {
                HawkeyeHubGuest.d[] dVarArrValues = HawkeyeHubGuest.d.values();
                int length = dVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        dVar = null;
                        break;
                    }
                    dVar = dVarArrValues[i];
                    if (Intrinsics.areEqual(dVar.getValue(), entry.getKey())) {
                        break;
                    }
                    i++;
                }
                Pair pair = dVar == null ? null : TuplesKt.to(dVar, entry.getValue());
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new HawkeyeHubGuest(hawkeyeSimpleGuestA, eVarD, listEmptyList, mapEmptyMap);
    }

    private final HawkeyeHubGuest.e d(Guest.b bVar, List<HawkeyeDevice> list) {
        if (bVar == Guest.b.VIEW_MAGICBAND_PLUS) {
            List<HawkeyeDevice> list2 = list;
            return (list2 == null || list2.isEmpty()) ? HawkeyeHubGuest.e.MB_PLUS_LINKED_NOT_PAIRED : HawkeyeHubGuest.e.MB_PLUS_LINKED_PAIRED;
        }
        for (HawkeyeHubGuest.e eVar : HawkeyeHubGuest.e.values()) {
            if (Intrinsics.areEqual(eVar.getValue(), bVar.name())) {
                return eVar;
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<HawkeyeHubGuest> map(@NotNull HawkeyeGuestAvatarConfig input) {
        Unit unit;
        HawkeyeHubGuest hawkeyeHubGuestC;
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList = new ArrayList();
        Guest activeGuest = input.getGuestResponse().getActiveGuest();
        if (activeGuest != null && (hawkeyeHubGuestC = c(activeGuest, input.b(), true, input.c())) != null) {
            arrayList.add(hawkeyeHubGuestC);
        }
        List<Guest> listC = input.getGuestResponse().c();
        if (listC != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                HawkeyeHubGuest hawkeyeHubGuestC2 = c((Guest) it.next(), input.b(), false, input.c());
                if (hawkeyeHubGuestC2 == null) {
                    unit = null;
                } else {
                    arrayList.add(hawkeyeHubGuestC2);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    arrayList2.add(unit);
                }
            }
        }
        return CollectionsKt.toList(arrayList);
    }
}
