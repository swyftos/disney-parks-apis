package com.disney.wdpro.dinecheckin.walkup.list.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import com.disney.wdpro.support.section.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002`\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\nj\b\u0012\u0004\u0012\u00020\u000e`\u000b¢\u0006\u0004\b\u000f\u0010\rR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "", "Lcom/disney/wdpro/support/section/e;", "Lcom/disney/wdpro/commons/adapter/g;", "nearMeLocations", "farAwayLocations", "otherLocations", "locationServicesDisabledSection", "<init>", "(Lcom/disney/wdpro/support/section/e;Lcom/disney/wdpro/support/section/e;Lcom/disney/wdpro/support/section/e;Lcom/disney/wdpro/commons/adapter/g;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "toRecyclerViewTypeList", "()Ljava/util/ArrayList;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "getWalkUpListItemDAModelItems", "Lcom/disney/wdpro/support/section/e;", "getNearMeLocations", "()Lcom/disney/wdpro/support/section/e;", "getFarAwayLocations", "getOtherLocations", "Lcom/disney/wdpro/commons/adapter/g;", "getLocationServicesDisabledSection", "()Lcom/disney/wdpro/commons/adapter/g;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRestaurantListModelWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestaurantListModelWrapper.kt\ncom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n808#2,11:44\n808#2,11:55\n808#2,11:66\n*S KotlinDebug\n*F\n+ 1 RestaurantListModelWrapper.kt\ncom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper\n*L\n34#1:44,11\n37#1:55,11\n40#1:66,11\n*E\n"})
public final class WalkUpListModelWrapper {
    public static final int $stable = 8;

    @Nullable
    private final e<g> farAwayLocations;

    @Nullable
    private final g locationServicesDisabledSection;

    @Nullable
    private final e<g> nearMeLocations;

    @Nullable
    private final e<g> otherLocations;

    public WalkUpListModelWrapper() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final e<g> getFarAwayLocations() {
        return this.farAwayLocations;
    }

    @Nullable
    public final g getLocationServicesDisabledSection() {
        return this.locationServicesDisabledSection;
    }

    @Nullable
    public final e<g> getNearMeLocations() {
        return this.nearMeLocations;
    }

    @Nullable
    public final e<g> getOtherLocations() {
        return this.otherLocations;
    }

    @NotNull
    public final ArrayList<WalkUpListItemDA.Model> getWalkUpListItemDAModelItems() {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        List items;
        List items2;
        List items3;
        ArrayList<WalkUpListItemDA.Model> arrayList = new ArrayList<>();
        e<g> eVar = this.nearMeLocations;
        if (eVar == null || (items3 = eVar.getItems()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList<>();
            for (Object obj : items3) {
                if (obj instanceof WalkUpListItemDA.Model) {
                    listEmptyList.add(obj);
                }
            }
        }
        arrayList.addAll(listEmptyList);
        e<g> eVar2 = this.farAwayLocations;
        if (eVar2 == null || (items2 = eVar2.getItems()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            listEmptyList2 = new ArrayList<>();
            for (Object obj2 : items2) {
                if (obj2 instanceof WalkUpListItemDA.Model) {
                    listEmptyList2.add(obj2);
                }
            }
        }
        arrayList.addAll(listEmptyList2);
        e<g> eVar3 = this.otherLocations;
        if (eVar3 == null || (items = eVar3.getItems()) == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        } else {
            listEmptyList3 = new ArrayList<>();
            for (Object obj3 : items) {
                if (obj3 instanceof WalkUpListItemDA.Model) {
                    listEmptyList3.add(obj3);
                }
            }
        }
        arrayList.addAll(listEmptyList3);
        return arrayList;
    }

    @NotNull
    public final ArrayList<e<g>> toRecyclerViewTypeList() {
        ArrayList<e<g>> arrayList = new ArrayList<>();
        e<g> eVar = this.nearMeLocations;
        if (eVar != null) {
            arrayList.add(eVar);
        }
        e<g> eVar2 = this.farAwayLocations;
        if (eVar2 != null) {
            arrayList.add(eVar2);
        }
        e<g> eVar3 = this.otherLocations;
        if (eVar3 != null) {
            arrayList.add(eVar3);
        }
        return arrayList;
    }

    public WalkUpListModelWrapper(@Nullable e<g> eVar, @Nullable e<g> eVar2, @Nullable e<g> eVar3, @Nullable g gVar) {
        this.nearMeLocations = eVar;
        this.farAwayLocations = eVar2;
        this.otherLocations = eVar3;
        this.locationServicesDisabledSection = gVar;
    }

    public /* synthetic */ WalkUpListModelWrapper(e eVar, e eVar2, e eVar3, g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : eVar, (i & 2) != 0 ? null : eVar2, (i & 4) != 0 ? null : eVar3, (i & 8) != 0 ? null : gVar);
    }
}
