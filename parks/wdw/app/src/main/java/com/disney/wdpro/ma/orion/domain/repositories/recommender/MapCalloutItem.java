package com.disney.wdpro.ma.orion.domain.repositories.recommender;

import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0002MNB³\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\rHÆ\u0003Jµ\u0001\u0010F\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0006HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001dR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;", "", "descriptionItems", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description;", "headerIcon", "", "headerText", ItineraryHybridActivity.TITlE_PARAM, "titleDescription", "subtitle", "mainAccessibilityLabel", "moduleCta", "Lcom/disney/wdpro/facility/model/CTA;", "primaryCta", "primaryImageAccessibility", "primaryImageUrl", "primaryPlaceholderBackgroundColor", "primaryPlaceholderIcon", "secondaryCta", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CTA;Lcom/disney/wdpro/facility/model/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CTA;)V", "getDescriptionItems", "()Ljava/util/List;", "setDescriptionItems", "(Ljava/util/List;)V", "getHeaderIcon", "()Ljava/lang/String;", "setHeaderIcon", "(Ljava/lang/String;)V", "getHeaderText", "setHeaderText", "getTitle", "setTitle", "getTitleDescription", "setTitleDescription", "getSubtitle", "setSubtitle", "getMainAccessibilityLabel", "setMainAccessibilityLabel", "getModuleCta", "()Lcom/disney/wdpro/facility/model/CTA;", "setModuleCta", "(Lcom/disney/wdpro/facility/model/CTA;)V", "getPrimaryCta", "setPrimaryCta", "getPrimaryImageAccessibility", "setPrimaryImageAccessibility", "getPrimaryImageUrl", "setPrimaryImageUrl", "getPrimaryPlaceholderBackgroundColor", "setPrimaryPlaceholderBackgroundColor", "getPrimaryPlaceholderIcon", "setPrimaryPlaceholderIcon", "getSecondaryCta", "setSecondaryCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Description", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapCalloutItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<Description> descriptionItems;

    @Nullable
    private String headerIcon;

    @Nullable
    private String headerText;

    @Nullable
    private String mainAccessibilityLabel;

    @Nullable
    private CTA moduleCta;

    @Nullable
    private CTA primaryCta;

    @Nullable
    private String primaryImageAccessibility;

    @Nullable
    private String primaryImageUrl;

    @Nullable
    private String primaryPlaceholderBackgroundColor;

    @Nullable
    private String primaryPlaceholderIcon;

    @Nullable
    private CTA secondaryCta;

    @Nullable
    private String subtitle;

    @NotNull
    private String title;

    @Nullable
    private String titleDescription;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;", "map", "", "", "mapToCTA", "Lcom/disney/wdpro/facility/model/CTA;", "ctaMap", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionMapData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMapData.kt\ncom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1563#2:141\n1634#2,3:142\n*S KotlinDebug\n*F\n+ 1 OrionMapData.kt\ncom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Companion\n*L\n92#1:141\n92#1:142,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final CTA mapToCTA(Map<String, ? extends Object> ctaMap) {
            if (ctaMap == null) {
                return null;
            }
            Object obj = ctaMap.get("accessibility");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = ctaMap.get("analyticsAction");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = ctaMap.get(ItineraryHybridActivity.TITlE_PARAM);
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = ctaMap.get("deeplink");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = ctaMap.get("icon");
            String str5 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = ctaMap.get("analyticsData");
            return new CTA(str, str2, str3, str4, str5, obj6 instanceof Map ? (Map) obj6 : null);
        }

        @NotNull
        public final MapCalloutItem fromMap(@NotNull Map<String, ? extends Object> map) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(map, "map");
            Object obj = map.get("descriptionItems");
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Description.INSTANCE.fromMap((Map) it.next()));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            Object obj2 = map.get("headerIcon");
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get("headerText");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = map.get(ItineraryHybridActivity.TITlE_PARAM);
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            Object obj5 = map.get("titleDescription");
            String str5 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = map.get("subtitle");
            String str6 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = map.get("mainAccessibilityLabel");
            String str7 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = map.get("moduleCta");
            CTA ctaMapToCTA = mapToCTA(obj8 instanceof Map ? (Map) obj8 : null);
            Object obj9 = map.get("primaryCta");
            CTA ctaMapToCTA2 = mapToCTA(obj9 instanceof Map ? (Map) obj9 : null);
            Object obj10 = map.get("primaryImageAccessibility");
            String str8 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = map.get("primaryImageUrl");
            String str9 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = map.get("primaryPlaceholderBackgroundColor");
            String str10 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = map.get("primaryPlaceholderIcon");
            String str11 = obj13 instanceof String ? (String) obj13 : null;
            Object obj14 = map.get("secondaryCta");
            return new MapCalloutItem(arrayList, str, str2, str4, str5, str6, str7, ctaMapToCTA, ctaMapToCTA2, str8, str9, str10, str11, mapToCTA(obj14 instanceof Map ? (Map) obj14 : null));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description;", "", ItineraryHybridActivity.TITlE_PARAM, "", "subtitle", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getAccessibility", "setAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Description {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private String accessibility;

        @Nullable
        private String subtitle;

        @Nullable
        private String title;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem$Description;", "map", "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Description fromMap(@NotNull Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                Object obj = map.get(ItineraryHybridActivity.TITlE_PARAM);
                String str = obj instanceof String ? (String) obj : null;
                Object obj2 = map.get("subtitle");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = map.get("accessibility");
                return new Description(str, str2, obj3 instanceof String ? (String) obj3 : null);
            }

            private Companion() {
            }
        }

        public Description() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Description copy$default(Description description, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = description.title;
            }
            if ((i & 2) != 0) {
                str2 = description.subtitle;
            }
            if ((i & 4) != 0) {
                str3 = description.accessibility;
            }
            return description.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final Description copy(@Nullable String title, @Nullable String subtitle, @Nullable String accessibility) {
            return new Description(title, subtitle, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Description)) {
                return false;
            }
            Description description = (Description) other;
            return Intrinsics.areEqual(this.title, description.title) && Intrinsics.areEqual(this.subtitle, description.subtitle) && Intrinsics.areEqual(this.accessibility, description.accessibility);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final void setAccessibility(@Nullable String str) {
            this.accessibility = str;
        }

        public final void setSubtitle(@Nullable String str) {
            this.subtitle = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public String toString() {
            return "Description(title=" + this.title + ", subtitle=" + this.subtitle + ", accessibility=" + this.accessibility + ")";
        }

        public Description(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.title = str;
            this.subtitle = str2;
            this.accessibility = str3;
        }

        public /* synthetic */ Description(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    public MapCalloutItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @Nullable
    public final List<Description> component1() {
        return this.descriptionItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryImageAccessibility() {
        return this.primaryImageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPrimaryImageUrl() {
        return this.primaryImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPrimaryPlaceholderBackgroundColor() {
        return this.primaryPlaceholderBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPrimaryPlaceholderIcon() {
        return this.primaryPlaceholderIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitleDescription() {
        return this.titleDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMainAccessibilityLabel() {
        return this.mainAccessibilityLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @NotNull
    public final MapCalloutItem copy(@Nullable List<Description> descriptionItems, @Nullable String headerIcon, @Nullable String headerText, @NotNull String title, @Nullable String titleDescription, @Nullable String subtitle, @Nullable String mainAccessibilityLabel, @Nullable CTA moduleCta, @Nullable CTA primaryCta, @Nullable String primaryImageAccessibility, @Nullable String primaryImageUrl, @Nullable String primaryPlaceholderBackgroundColor, @Nullable String primaryPlaceholderIcon, @Nullable CTA secondaryCta) {
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
        return new MapCalloutItem(descriptionItems, headerIcon, headerText, title, titleDescription, subtitle, mainAccessibilityLabel, moduleCta, primaryCta, primaryImageAccessibility, primaryImageUrl, primaryPlaceholderBackgroundColor, primaryPlaceholderIcon, secondaryCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapCalloutItem)) {
            return false;
        }
        MapCalloutItem mapCalloutItem = (MapCalloutItem) other;
        return Intrinsics.areEqual(this.descriptionItems, mapCalloutItem.descriptionItems) && Intrinsics.areEqual(this.headerIcon, mapCalloutItem.headerIcon) && Intrinsics.areEqual(this.headerText, mapCalloutItem.headerText) && Intrinsics.areEqual(this.title, mapCalloutItem.title) && Intrinsics.areEqual(this.titleDescription, mapCalloutItem.titleDescription) && Intrinsics.areEqual(this.subtitle, mapCalloutItem.subtitle) && Intrinsics.areEqual(this.mainAccessibilityLabel, mapCalloutItem.mainAccessibilityLabel) && Intrinsics.areEqual(this.moduleCta, mapCalloutItem.moduleCta) && Intrinsics.areEqual(this.primaryCta, mapCalloutItem.primaryCta) && Intrinsics.areEqual(this.primaryImageAccessibility, mapCalloutItem.primaryImageAccessibility) && Intrinsics.areEqual(this.primaryImageUrl, mapCalloutItem.primaryImageUrl) && Intrinsics.areEqual(this.primaryPlaceholderBackgroundColor, mapCalloutItem.primaryPlaceholderBackgroundColor) && Intrinsics.areEqual(this.primaryPlaceholderIcon, mapCalloutItem.primaryPlaceholderIcon) && Intrinsics.areEqual(this.secondaryCta, mapCalloutItem.secondaryCta);
    }

    @Nullable
    public final List<Description> getDescriptionItems() {
        return this.descriptionItems;
    }

    @Nullable
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    public final String getMainAccessibilityLabel() {
        return this.mainAccessibilityLabel;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final String getPrimaryImageAccessibility() {
        return this.primaryImageAccessibility;
    }

    @Nullable
    public final String getPrimaryImageUrl() {
        return this.primaryImageUrl;
    }

    @Nullable
    public final String getPrimaryPlaceholderBackgroundColor() {
        return this.primaryPlaceholderBackgroundColor;
    }

    @Nullable
    public final String getPrimaryPlaceholderIcon() {
        return this.primaryPlaceholderIcon;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleDescription() {
        return this.titleDescription;
    }

    public int hashCode() {
        List<Description> list = this.descriptionItems;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.headerIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.headerText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str3 = this.titleDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mainAccessibilityLabel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CTA cta = this.moduleCta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.primaryCta;
        int iHashCode8 = (iHashCode7 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str6 = this.primaryImageAccessibility;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.primaryImageUrl;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.primaryPlaceholderBackgroundColor;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.primaryPlaceholderIcon;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        CTA cta3 = this.secondaryCta;
        return iHashCode12 + (cta3 != null ? cta3.hashCode() : 0);
    }

    public final void setDescriptionItems(@Nullable List<Description> list) {
        this.descriptionItems = list;
    }

    public final void setHeaderIcon(@Nullable String str) {
        this.headerIcon = str;
    }

    public final void setHeaderText(@Nullable String str) {
        this.headerText = str;
    }

    public final void setMainAccessibilityLabel(@Nullable String str) {
        this.mainAccessibilityLabel = str;
    }

    public final void setModuleCta(@Nullable CTA cta) {
        this.moduleCta = cta;
    }

    public final void setPrimaryCta(@Nullable CTA cta) {
        this.primaryCta = cta;
    }

    public final void setPrimaryImageAccessibility(@Nullable String str) {
        this.primaryImageAccessibility = str;
    }

    public final void setPrimaryImageUrl(@Nullable String str) {
        this.primaryImageUrl = str;
    }

    public final void setPrimaryPlaceholderBackgroundColor(@Nullable String str) {
        this.primaryPlaceholderBackgroundColor = str;
    }

    public final void setPrimaryPlaceholderIcon(@Nullable String str) {
        this.primaryPlaceholderIcon = str;
    }

    public final void setSecondaryCta(@Nullable CTA cta) {
        this.secondaryCta = cta;
    }

    public final void setSubtitle(@Nullable String str) {
        this.subtitle = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTitleDescription(@Nullable String str) {
        this.titleDescription = str;
    }

    @NotNull
    public String toString() {
        return "MapCalloutItem(descriptionItems=" + this.descriptionItems + ", headerIcon=" + this.headerIcon + ", headerText=" + this.headerText + ", title=" + this.title + ", titleDescription=" + this.titleDescription + ", subtitle=" + this.subtitle + ", mainAccessibilityLabel=" + this.mainAccessibilityLabel + ", moduleCta=" + this.moduleCta + ", primaryCta=" + this.primaryCta + ", primaryImageAccessibility=" + this.primaryImageAccessibility + ", primaryImageUrl=" + this.primaryImageUrl + ", primaryPlaceholderBackgroundColor=" + this.primaryPlaceholderBackgroundColor + ", primaryPlaceholderIcon=" + this.primaryPlaceholderIcon + ", secondaryCta=" + this.secondaryCta + ")";
    }

    public MapCalloutItem(@Nullable List<Description> list, @Nullable String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable CTA cta, @Nullable CTA cta2, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable CTA cta3) {
        Intrinsics.checkNotNullParameter(str3, ItineraryHybridActivity.TITlE_PARAM);
        this.descriptionItems = list;
        this.headerIcon = str;
        this.headerText = str2;
        this.title = str3;
        this.titleDescription = str4;
        this.subtitle = str5;
        this.mainAccessibilityLabel = str6;
        this.moduleCta = cta;
        this.primaryCta = cta2;
        this.primaryImageAccessibility = str7;
        this.primaryImageUrl = str8;
        this.primaryPlaceholderBackgroundColor = str9;
        this.primaryPlaceholderIcon = str10;
        this.secondaryCta = cta3;
    }

    public /* synthetic */ MapCalloutItem(List list, String str, String str2, String str3, String str4, String str5, String str6, CTA cta, CTA cta2, String str7, String str8, String str9, String str10, CTA cta3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) == 0 ? str6 : "", (i & 128) != 0 ? null : cta, (i & 256) != 0 ? null : cta2, (i & 512) != 0 ? null : str7, (i & NewHope.POLY_SIZE) != 0 ? null : str8, (i & NewHope.SENDB_BYTES) != 0 ? null : str9, (i & 4096) != 0 ? null : str10, (i & 8192) != 0 ? null : cta3);
    }
}
