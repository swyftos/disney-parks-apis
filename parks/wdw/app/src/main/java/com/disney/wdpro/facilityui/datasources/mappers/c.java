package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.support.util.p;
import com.google.common.collect.o;
import gp.a0;
import gp.q;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.FinderMapListItem;
import so.MapPinCTA;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJU\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160\u00170\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/mappers/c;", "Lcom/disney/wdpro/facilityui/datasources/mappers/k;", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "", "Lgp/a0;", "themeParks", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "<init>", "(Lcom/disney/wdpro/facilityui/business/u;Ljava/util/List;Landroid/content/Context;Lcom/disney/wdpro/facilityui/fragments/finder/d;)V", "Lcom/disney/wdpro/facilityui/event/e;", "charactersEvent", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "", "globalAnalytics", "Lkotlin/Pair;", "", "Lso/k;", "Lcom/google/common/collect/o;", "c", "(Lcom/disney/wdpro/facilityui/event/e;Lgp/q;Ljava/util/Map;)Lkotlin/Pair;", "Lcom/disney/wdpro/facilityui/business/u;", "Ljava/util/List;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCharacterMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharacterMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/CharacterMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1586#2:85\n1661#2,3:86\n1586#2:89\n1661#2,3:90\n*S KotlinDebug\n*F\n+ 1 CharacterMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/CharacterMapper\n*L\n38#1:85\n38#1:86,3\n61#1:89\n61#1:90,3\n*E\n"})
public final class c extends k {

    @NotNull
    private final Context context;

    @NotNull
    private final u facilityLocationRule;

    @NotNull
    private final List<a0> themeParks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public c(@NotNull u uVar, @NotNull List<a0> list, @NotNull Context context, @NotNull com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        super(dVar, null, null, null, null, 30, null);
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(list, "themeParks");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        this.facilityLocationRule = uVar;
        this.themeParks = list;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA d(c cVar, gp.d dVar, q qVar, Map map) {
        return k.generateDetailScreenNavigationEntry$default(cVar, cVar.context, dVar, qVar, map, 0, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA e(c cVar, x xVar, q qVar, Map map) {
        return k.generateDetailScreenNavigationEntry$default(cVar, cVar.context, xVar, qVar, map, 0, 16, null);
    }

    @NotNull
    public final Pair<List<so.k>, o<String, so.k>> c(@NotNull com.disney.wdpro.facilityui.event.e charactersEvent, @Nullable final q facilityFilter, @Nullable final Map<String, String> globalAnalytics) {
        String str;
        Lazy lazy;
        Intrinsics.checkNotNullParameter(charactersEvent, "charactersEvent");
        o oVarK = o.K();
        Intrinsics.checkNotNullExpressionValue(oVarK, "create(...)");
        for (Object obj : charactersEvent.f().keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str2 = (String) obj;
            List list = charactersEvent.f().get(str2);
            Intrinsics.checkNotNullExpressionValue(list, "get(...)");
            List<x> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (x xVar : list2) {
                Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CharacterFinderItem");
                final gp.d dVar = (gp.d) xVar;
                String finderIcon = dVar.getFinderIcon(this.context);
                for (a0 a0Var : this.themeParks) {
                    if (TextUtils.equals(a0Var.getFacilityId(), dVar.getAncestorThemeParkId())) {
                        finderIcon = this.context.getText(a0Var.getIconResourceId()).toString();
                        break;
                    }
                }
                arrayList.add(new FinderMapListItem(null, null, finderIcon, null, this.facilityLocationRule.a(dVar), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.datasources.mappers.a
                    public final Object invoke() {
                        return c.d(this.a, dVar, facilityFilter, globalAnalytics);
                    }
                }), dVar.b(), false, null, null, null, 1998827, null));
            }
            oVarK.c(str2, arrayList);
        }
        List<Character> listE = charactersEvent.e();
        Intrinsics.checkNotNullExpressionValue(listE, "getCharacterList(...)");
        List<Character> list3 = listE;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (Character character : list3) {
            List list4 = charactersEvent.f().get(character.getCharacterId());
            List list5 = list4;
            if (list5 == null || list5.isEmpty()) {
                str = null;
                lazy = null;
            } else {
                final x xVar2 = (x) list4.get(0);
                u uVar = this.facilityLocationRule;
                Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CharacterFinderItem");
                String strA = uVar.a((gp.d) xVar2);
                lazy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.datasources.mappers.b
                    public final Object invoke() {
                        return c.e(this.a, xVar2, facilityFilter, globalAnalytics);
                    }
                });
                str = strA;
            }
            arrayList2.add(new FinderMapListItem(character.getCharacterId(), character.getName(), p.b(character.getIcon(), gp.d.DEFAULT_HEX_ICON), character.getThumbnailUrl(), str, null, null, null, null, null, null, null, null, null, null, lazy, null, oVarK.get(character.getCharacterId()).size() > 1, null, null, null, 1933280, null));
        }
        return new Pair<>(arrayList2, oVarK);
    }
}
