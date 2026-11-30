package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.dto.DashboardModuleDTO;
import com.disney.wdpro.facility.dto.DashboardModuleId;
import com.disney.wdpro.facility.dto.DscribeDeeplinkDTO;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.CountdownCardModule;
import com.disney.wdpro.facility.model.DashboardCardModule;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.facility.model.SignInModule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u0001:\u0001-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"H\u0016¢\u0006\u0004\b#\u0010$J+\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001fH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u001fH\u0016¢\u0006\u0004\b0\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/dash/dao/p;", "Lyn/f;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/commons/utils/a;)V", "", "", "", "map", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "isAuthenticated", "isOnProperty", "", "Lcom/disney/wdpro/facility/dto/DashboardModuleId;", "m", "(Ljava/util/Map;Lcom/fasterxml/jackson/databind/ObjectMapper;ZZ)Ljava/util/List;", "Lcom/disney/wdpro/facility/dto/DashboardModuleId$DashboardConfigurations;", "q", "(Ljava/util/Map;Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/disney/wdpro/facility/dto/DashboardModuleId$DashboardConfigurations;", "Lcom/couchbase/lite/Query;", "p", "()Lcom/couchbase/lite/Query;", "l", "(ZZ)Ljava/lang/String;", "Lcom/disney/wdpro/dash/g;", "b", "(ZZ)Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/couchbase/g;", "n", "()Lcom/disney/wdpro/dash/couchbase/g;", "id", "Lcom/disney/wdpro/facility/model/DashboardCardModule;", "d", "(Ljava/lang/String;ZZ)Lcom/disney/wdpro/facility/model/DashboardCardModule;", "Lcom/disney/wdpro/facility/model/CountdownCardModule;", "f", "()Lcom/disney/wdpro/facility/model/CountdownCardModule;", "Lcom/disney/wdpro/facility/model/SignInModule;", "a", "()Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "c", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/commons/utils/a;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDashboardDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDashboardDao.kt\ncom/disney/wdpro/dash/dao/CBDashboardDao\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n23#2:222\n1#3:223\n1#3:234\n1617#4,9:224\n1869#4:233\n1870#4:235\n1626#4:236\n1869#4,2:237\n1252#4,4:239\n*S KotlinDebug\n*F\n+ 1 CBDashboardDao.kt\ncom/disney/wdpro/dash/dao/CBDashboardDao\n*L\n165#1:222\n73#1:234\n73#1:224,9\n73#1:233\n73#1:235\n73#1:236\n95#1:237,2\n107#1:239,4\n*E\n"})
public final class p implements yn.f {

    @NotNull
    private static final String AUTHENTICATED_OFF_PROPERTY_ID = "authenticatedAndOffPropertyOrder";

    @NotNull
    private static final String AUTHENTICATED_ON_PROPERTY_ID = "authenticatedAndOnPropertyOrder";

    @NotNull
    private static final String CONFIGURATIONS_PROPERTY = "configurations";

    @NotNull
    private static final String CONFIG_PROPERTY = "config";

    @NotNull
    public static final String DASHBOARD_LIST_CONFIG_ID = "dashboard-config";

    @NotNull
    public static final String DLR_PARK_RESERVATION_DOC_ID = "park-reservation";

    @NotNull
    public static final String DOC_COUNTDOWN_MODULE_ID = "enhanced-countdown";

    @NotNull
    public static final String EXPERIENCE_INFO_ID = "experiences-info";

    @NotNull
    private static final String MODULES_PROPERTY = "modules";

    @NotNull
    public static final String MODULE_CTA = "moduleCta";

    @NotNull
    public static final String ORDERING_DOC_ID = "dashboard-order";

    @NotNull
    public static final String PRIMARY_CTA = "primaryCta";

    @NotNull
    public static final String RESORTS_SPLIT_CHARACTER = ",";

    @NotNull
    public static final String SECONDARY_CTA = "secondaryCta";

    @NotNull
    public static final String SIGN_IN_DOC_ID = "dashboard-signin-module";

    @NotNull
    private static final String STRINGS = "strings";

    @NotNull
    private static final String UNAUTHENTICATED_OFF_PROPERTY_ID = "unauthenticatedAndOffPropertyOrder";

    @NotNull
    private static final String UNAUTHENTICATED_ON_PROPERTY_ID = "unauthenticatedAndOnPropertyOrder";

    @NotNull
    public static final String USER_CONFIRMED = "confirmedImage";

    @NotNull
    public static final String USER_DENIED = "deniedImage";

    @NotNull
    public static final String USER_OFFPROPERTY = "offPropertyImage";

    @NotNull
    public static final String USER_UNDECIDED = "haventDecidedImage";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/disney/wdpro/dash/dao/p$b", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "Lcom/disney/wdpro/facility/dto/DashboardModuleDTO;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends TypeReference<List<? extends DashboardModuleDTO>> {
        b() {
        }
    }

    public p(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.database = wVar;
        this.channel = iVar;
        this.appVersionUtils = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(p pVar, boolean z, boolean z2, String str, ObjectMapper objectMapper, Map map) {
        DashboardModuleId dashboardModuleId;
        CTA cta;
        CTA cta2;
        String hideActionsIfReviewed;
        String resortsEnabled;
        Object next;
        Intrinsics.checkNotNull(map);
        Intrinsics.checkNotNull(objectMapper);
        List<DashboardModuleId> listM = pVar.m(map, objectMapper, z, z2);
        Boolean boolValueOf = null;
        if (listM != null) {
            Iterator<T> it = listM.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DashboardModuleId) next).getId(), str));
            dashboardModuleId = (DashboardModuleId) next;
        } else {
            dashboardModuleId = null;
        }
        if (dashboardModuleId == null) {
            return CollectionsKt.emptyList();
        }
        List<DscribeDeeplinkDTO> deepLinks = dashboardModuleId.getDeepLinks();
        if (deepLinks != null) {
            CTA cta3 = null;
            CTA cta4 = null;
            for (DscribeDeeplinkDTO dscribeDeeplinkDTO : deepLinks) {
                String str2 = dscribeDeeplinkDTO.id;
                if (Intrinsics.areEqual(str2, PRIMARY_CTA)) {
                    String str3 = dscribeDeeplinkDTO.title;
                    cta3 = new CTA(str3, dscribeDeeplinkDTO.analyticsLinkId, str3, dscribeDeeplinkDTO.href);
                } else if (Intrinsics.areEqual(str2, SECONDARY_CTA)) {
                    String str4 = dscribeDeeplinkDTO.title;
                    cta4 = new CTA(str4, dscribeDeeplinkDTO.analyticsLinkId, str4, dscribeDeeplinkDTO.href);
                }
            }
            cta = cta3;
            cta2 = cta4;
        } else {
            cta = null;
            cta2 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<DscribeMediaDTO> media = dashboardModuleId.getMedia();
        if (media != null) {
            for (DscribeMediaDTO dscribeMediaDTO : media) {
                linkedHashMap.put(dscribeMediaDTO.id, new MobileThumbnailUrl(dscribeMediaDTO.getUrl(), dscribeMediaDTO.type, dscribeMediaDTO.transcodeTemplate));
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        DashboardModuleId.DashboardSections sections = dashboardModuleId.getSections();
        if (sections != null) {
            linkedHashMap2.put(USER_CONFIRMED, CollectionsKt.listOf(new String[]{sections.getConfirmedStateCardTitle(), sections.getConfirmedStateCardSubtitle()}));
            linkedHashMap2.put(USER_DENIED, CollectionsKt.listOf(new String[]{sections.getDeniedStateCardTitle(), sections.getDeniedStateCardSubtitle()}));
            linkedHashMap2.put(USER_UNDECIDED, CollectionsKt.listOf(new String[]{sections.getUnknownStateCardTitle(), sections.getUnknownStateCardSubtitle()}));
            linkedHashMap2.put(USER_OFFPROPERTY, CollectionsKt.listOf(new String[]{sections.getUnknownStateCardTitle(), sections.getUnknownStateCardSubtitle()}));
        }
        DashboardModuleId.DashboardConfigurations configurations = dashboardModuleId.getConfigurations();
        List listSplit$default = (configurations == null || (resortsEnabled = configurations.getResortsEnabled()) == null) ? null : resortsEnabled.length() > 0 ? StringsKt.split$default((CharSequence) resortsEnabled, new String[]{","}, false, 0, 6, (Object) null) : CollectionsKt.emptyList();
        String id = dashboardModuleId.getId();
        DashboardModuleId.DashboardConfigurations configurations2 = dashboardModuleId.getConfigurations();
        String minappversion = configurations2 != null ? configurations2.getMinappversion() : null;
        DashboardModuleId.DashboardConfigurations configurations3 = dashboardModuleId.getConfigurations();
        String analyticsListValue = configurations3 != null ? configurations3.getAnalyticsListValue() : null;
        DashboardModuleId.DashboardSections sections2 = dashboardModuleId.getSections();
        String expirationTime = sections2 != null ? sections2.getExpirationTime() : null;
        DashboardModuleId.DashboardConfigurations configurations4 = dashboardModuleId.getConfigurations();
        if (configurations4 != null && (hideActionsIfReviewed = configurations4.getHideActionsIfReviewed()) != null) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(hideActionsIfReviewed));
        }
        return CollectionsKt.listOf(new DashboardCardModule(id, minappversion, analyticsListValue, expirationTime, (String) null, cta, cta2, linkedHashMap, linkedHashMap2, listSplit$default, boolValueOf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(p pVar, boolean z, boolean z2, ObjectMapper objectMapper, Map map) {
        Intrinsics.checkNotNull(map);
        Intrinsics.checkNotNull(objectMapper);
        List<DashboardModuleId> listM = pVar.m(map, objectMapper, z, z2);
        if (listM == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            String id = ((DashboardModuleId) it.next()).getId();
            if (id != null) {
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    private final String l(boolean isAuthenticated, boolean isOnProperty) {
        if (isAuthenticated && isOnProperty) {
            return AUTHENTICATED_ON_PROPERTY_ID;
        }
        if (!isAuthenticated || isOnProperty) {
            return (isAuthenticated || !isOnProperty) ? UNAUTHENTICATED_OFF_PROPERTY_ID : UNAUTHENTICATED_ON_PROPERTY_ID;
        }
        return AUTHENTICATED_OFF_PROPERTY_ID;
    }

    private final List<DashboardModuleId> m(Map<String, ? extends Object> map, ObjectMapper objectMapper, boolean isAuthenticated, boolean isOnProperty) {
        Object next;
        if (map.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Object objConvertValue = objectMapper.convertValue(map.get(MODULES_PROPERTY), new b());
        Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
        String strL = l(isAuthenticated, isOnProperty);
        Iterator it = ((List) objConvertValue).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DashboardModuleDTO) next).getId(), strL));
        DashboardModuleDTO dashboardModuleDTO = (DashboardModuleDTO) next;
        if (dashboardModuleDTO != null) {
            return dashboardModuleDTO.getModules();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(p pVar, ObjectMapper objectMapper, Map map) {
        Intrinsics.checkNotNull(map);
        Intrinsics.checkNotNull(objectMapper);
        DashboardModuleId.DashboardConfigurations dashboardConfigurationsQ = pVar.q(map, objectMapper);
        return CollectionsKt.listOf(Boolean.valueOf(pVar.appVersionUtils.b(dashboardConfigurationsQ != null ? dashboardConfigurationsQ.getMinAppVersionForNoLocationIsOnProperty() : null, true)));
    }

    private final Query p() {
        String documentMetaId = this.database.getDocumentMetaId(ORDERING_DOC_ID, this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(CONFIGURATIONS_PROPERTY), SelectResult.property(MODULES_PROPERTY)}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(documentMetaId)));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return where;
    }

    private final DashboardModuleId.DashboardConfigurations q(Map<String, ? extends Object> map, ObjectMapper objectMapper) {
        if (map.isEmpty()) {
            return null;
        }
        return (DashboardModuleId.DashboardConfigurations) objectMapper.convertValue(map.get(CONFIGURATIONS_PROPERTY), DashboardModuleId.DashboardConfigurations.class);
    }

    @NotNull
    public com.disney.wdpro.dash.g<SignInModule> a() {
        String documentMetaId = this.database.getDocumentMetaId(SIGN_IN_DOC_ID, this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(documentMetaId)));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, new om.a(), null, 10, null);
    }

    @NotNull
    public com.disney.wdpro.dash.g<String> b(boolean isAuthenticated, boolean isOnProperty) {
        return new com.disney.wdpro.dash.couchbase.g(p(), null, new o(this, isAuthenticated, isOnProperty), null, 10, null);
    }

    @Nullable
    public com.disney.wdpro.dash.g<DashboardConfiguration> c() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(DASHBOARD_LIST_CONFIG_ID), SelectResult.property("config"), SelectResult.property("strings")}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DASHBOARD_LIST_CONFIG_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, DashboardConfiguration.class, null, null, 12, null);
    }

    @Nullable
    public DashboardCardModule d(@Nullable String id, boolean isAuthenticated, boolean isOnProperty) {
        return (DashboardCardModule) CollectionsKt.firstOrNull(new com.disney.wdpro.dash.couchbase.g(p(), null, new m(this, isAuthenticated, isOnProperty, id), null, 10, null));
    }

    @Nullable
    public CountdownCardModule f() {
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        com.disney.wdpro.dash.g document = wVar.getDocument(wVar.getDocumentMetaId(DOC_COUNTDOWN_MODULE_ID, this.channel), CountdownCardModule.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (CountdownCardModule) CollectionsKt.firstOrNull(document);
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.g<Boolean> e() {
        return new com.disney.wdpro.dash.couchbase.g<>(p(), null, new n(this), null, 10, null);
    }
}
