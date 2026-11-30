package vs;

import android.content.Context;
import android.text.TextUtils;
import au.q;
import au.x;
import au.z;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.Character;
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
import qs.u;
import ts.FinderMapListItem;
import ts.MapPinCTA;
import v80.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJU\u0010\u0018\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160\u00170\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lvs/c;", "Lvs/k;", "Lqs/u;", "facilityLocationRule", "", "Lau/z;", "themeParks", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Ljt/d;", "facilityDetailNavigationProvider", "<init>", "(Lqs/u;Ljava/util/List;Landroid/content/Context;Ljt/d;)V", "Lws/e;", "charactersEvent", "Lau/q;", "facilityFilter", "", "", "globalAnalytics", "Lkotlin/Pair;", "", "Lts/k;", "Lcom/google/common/collect/k;", "j", "(Lws/e;Lau/q;Ljava/util/Map;)Lkotlin/Pair;", "Lqs/u;", "Ljava/util/List;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCharacterMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharacterMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/CharacterMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1586#2:85\n1661#2,3:86\n1586#2:89\n1661#2,3:90\n*S KotlinDebug\n*F\n+ 1 CharacterMapper.kt\ncom/disney/wdpro/facilityui/datasources/mappers/CharacterMapper\n*L\n38#1:85\n38#1:86,3\n61#1:89\n61#1:90,3\n*E\n"})
public final class c extends k {
    private final Context context;
    private final u facilityLocationRule;
    private final List<z> themeParks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public c(u uVar, List<z> list, Context context, jt.d dVar) {
        super(dVar, null, null, null, null, 30, null);
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(list, "themeParks");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        this.facilityLocationRule = uVar;
        this.themeParks = list;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA k(c cVar, au.d dVar, q qVar, Map map) {
        return k.d(cVar, cVar.context, dVar, qVar, map, 0, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA l(c cVar, x xVar, q qVar, Map map) {
        return k.d(cVar, cVar.context, xVar, qVar, map, 0, 16, null);
    }

    public final Pair<List<ts.k>, com.google.common.collect.k<String, ts.k>> j(ws.e charactersEvent, final q facilityFilter, final Map<String, String> globalAnalytics) {
        String str;
        Lazy lazy;
        Intrinsics.checkNotNullParameter(charactersEvent, "charactersEvent");
        com.google.common.collect.k kVarL = com.google.common.collect.k.L();
        Intrinsics.checkNotNullExpressionValue(kVarL, "create(...)");
        for (Object obj : charactersEvent.f().keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str2 = (String) obj;
            List listJ = charactersEvent.f().J(str2);
            Intrinsics.checkNotNullExpressionValue(listJ, "get(...)");
            List<x> list = listJ;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (x xVar : list) {
                Intrinsics.checkNotNull(xVar, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CharacterFinderItem");
                final au.d dVar = (au.d) xVar;
                String strM1 = dVar.M1(this.context);
                for (z zVar : this.themeParks) {
                    if (TextUtils.equals(zVar.getFacilityId(), dVar.getAncestorThemeParkId())) {
                        strM1 = this.context.getText(zVar.getIconResourceId()).toString();
                        break;
                    }
                }
                arrayList.add(new FinderMapListItem(null, null, strM1, null, this.facilityLocationRule.a(dVar), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(new Function0() { // from class: vs.a
                    public final Object invoke() {
                        return c.k(this.a, dVar, facilityFilter, globalAnalytics);
                    }
                }), dVar.b(), false, null, null, null, 1998827, null));
            }
            kVarL.c(str2, arrayList);
        }
        List<Character> listE = charactersEvent.e();
        Intrinsics.checkNotNullExpressionValue(listE, "getCharacterList(...)");
        List<Character> list2 = listE;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Character character : list2) {
            List listJ2 = charactersEvent.f().J(character.getCharacterId());
            List list3 = listJ2;
            if (list3 == null || list3.isEmpty()) {
                str = null;
                lazy = null;
            } else {
                final x xVar2 = (x) listJ2.get(0);
                u uVar = this.facilityLocationRule;
                Intrinsics.checkNotNull(xVar2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.CharacterFinderItem");
                String strA = uVar.a((au.d) xVar2);
                lazy = LazyKt.lazy(new Function0() { // from class: vs.b
                    public final Object invoke() {
                        return c.l(this.a, xVar2, facilityFilter, globalAnalytics);
                    }
                });
                str = strA;
            }
            arrayList2.add(new FinderMapListItem(character.getCharacterId(), character.getName(), m.b(character.getIcon(), "e142"), character.getThumbnailUrl(), str, null, null, null, null, null, null, null, null, null, null, lazy, null, kVarL.J(character.getCharacterId()).size() > 1, null, null, null, 1933280, null));
        }
        return new Pair<>(arrayList2, kVarL);
    }
}
