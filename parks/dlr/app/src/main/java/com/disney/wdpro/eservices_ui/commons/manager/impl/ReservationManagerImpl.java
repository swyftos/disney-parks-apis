package com.disney.wdpro.eservices_ui.commons.manager.impl;

import com.disney.wdpro.eservices_ui.commons.dto.Item;
import com.disney.wdpro.eservices_ui.commons.dto.ItineraryModel;
import com.disney.wdpro.eservices_ui.commons.dto.ItineraryModelKt;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationManager;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.httpclient.h;
import com.google.common.collect.e0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J&\u0010\u0007\u001a\u0002H\b\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0092\b¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationManager;", "<init>", "()V", "retrieveStaticReservation", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "readFromFile", "T", "", "file", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationManagerImpl.kt\ncom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n25#1,3:38\n1563#2:41\n1634#2,3:42\n*S KotlinDebug\n*F\n+ 1 ReservationManagerImpl.kt\ncom/disney/wdpro/eservices_ui/commons/manager/impl/ReservationManagerImpl\n*L\n18#1:38,3\n20#1:41\n20#1:42,3\n*E\n"})
public class ReservationManagerImpl implements ReservationManager {

    @NotNull
    public static final String JSON_ROUTE = "assets/static_itinerary_items.json";

    @Inject
    public ReservationManagerImpl() {
    }

    private /* synthetic */ <T> T readFromFile(Object obj, String str) {
        h.a aVar = new h.a();
        ClassLoader classLoader = obj.getClass().getClassLoader();
        InputStream resourceAsStream = classLoader != null ? classLoader.getResourceAsStream(str) : null;
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) aVar.decode(resourceAsStream, Object.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.manager.ReservationManager
    @NotNull
    public List<DisneyResortItem> retrieveStaticReservation() {
        h.a aVar = new h.a();
        ClassLoader classLoader = getClass().getClassLoader();
        Object objDecode = aVar.decode(classLoader != null ? classLoader.getResourceAsStream(JSON_ROUTE) : null, ItineraryModel.class);
        if (objDecode == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.eservices_ui.commons.dto.ItineraryModel");
        }
        ItineraryModel itineraryModel = (ItineraryModel) objDecode;
        Intrinsics.checkNotNull(itineraryModel, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.commons.dto.ItineraryModel");
        e0 e0VarP = e0.p(itineraryModel.getItems());
        Intrinsics.checkNotNull(e0VarP);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(e0VarP, 10));
        Iterator it = e0VarP.iterator();
        while (it.hasNext()) {
            DisneyResortItem disneyResortItem = ItineraryModelKt.toDisneyResortItem((Item) it.next());
            Intrinsics.checkNotNull(disneyResortItem);
            arrayList.add(disneyResortItem);
        }
        return arrayList;
    }
}
