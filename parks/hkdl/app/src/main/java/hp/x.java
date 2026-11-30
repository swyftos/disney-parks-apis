package hp;

import com.couchbase.lite.ArrayExpression;
import com.couchbase.lite.ArrayExpressionSatisfies;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.MetaExpression;
import com.couchbase.lite.PropertyExpression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.VariableExpression;
import com.couchbase.lite.Where;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0002:\u0001/B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u00132\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f2\b\b\u0002\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'J3\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f\"\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010)J3\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f\"\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\b\u00101\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u0004\u0018\u00010\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b4\u00105J+\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J#\u00109\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00172\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u00103J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010?J#\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b@\u0010AJ)\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f\"\u00020\u0018H\u0016¢\u0006\u0004\bB\u0010CJ)\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f\"\u00020\u0018H\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010F\u001a\u00020\u0018H\u0016¢\u0006\u0004\bH\u0010IJ1\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\u0006\u0010J\u001a\u00020\r2\u0012\u0010K\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\f\"\u00020\u0018H\u0016¢\u0006\u0004\bL\u0010MJ#\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\bO\u0010:J)\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00170P2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\bQ\u0010RR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010SR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010TR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010T¨\u0006V"}, d2 = {"Lhp/x;", "Ljs/m;", "", "Lep/w;", "database", "Lep/i;", "facilitiesChannel", "categoryFiltersChannel", "<init>", "(Lep/w;Lep/i;Lep/i;)V", "", "includePois", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "types", "", "Lcom/disney/wdpro/facility/model/Facility;", "y", "(Z[Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/lang/Iterable;", "Lcom/couchbase/lite/Expression;", "additionalConditions", "p", "(Lcom/couchbase/lite/Expression;)Ljava/lang/Iterable;", "", "", "ids", "includePOIs", "o", "(Ljava/util/List;Z)Lcom/couchbase/lite/Expression;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Ljava/util/List;Z)Ljava/lang/Iterable;", "Ldp/g;", "w", "(Ljava/util/List;Z)Ldp/g;", "q", "(Lcom/couchbase/lite/Expression;)Ldp/g;", "facetIds", "additionalFacetFilterExpression", "n", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Lcom/couchbase/lite/Expression;", "r", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Ljava/util/List;", "t", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Ldp/g;", NotificationCenterActivity.NOTIFICATION_ID, "z", "(Ljava/lang/String;)Ljava/lang/String;", "a", "([Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/util/List;", "ancestorId", "c", "(Ljava/lang/String;)Ljava/util/List;", "findWithId", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "includeAncestor", "b", "(Ljava/util/List;Z)Ljava/util/List;", "l", "(Ljava/util/List;)Ljava/util/List;", "facilityId", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "i", "g", "(Ljava/lang/String;)Ldp/g;", "d", "(Ljava/util/List;)Ldp/g;", "k", "([Ljava/lang/String;)Ljava/util/List;", "e", "([Ljava/lang/String;)Ldp/g;", "category", "Lcom/disney/wdpro/facility/model/CategoryFilters;", "m", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/CategoryFilters;", UXProxyConstants.FlowControl.TYPE_KEY, "subtypes", "f", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;[Ljava/lang/String;)Ljava/util/List;", "resortIds", "h", "", "j", "(Ljava/lang/String;)Ljava/util/Map;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFacilityDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFacilityDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,531:1\n23#2:532\n23#2:566\n23#2:579\n774#3:533\n865#3,2:534\n295#3,2:536\n774#3:538\n865#3:539\n1761#3,3:540\n866#3:543\n1193#3,2:544\n1267#3,4:546\n774#3:551\n865#3,2:552\n774#3:554\n865#3,2:555\n1803#3,3:563\n1563#3:567\n1634#3,3:568\n1563#3:571\n1634#3,3:572\n1#4:550\n11561#5:557\n11896#5,3:558\n11561#5:580\n11896#5,3:581\n37#6,2:561\n37#6,2:575\n37#6,2:577\n37#6,2:584\n*S KotlinDebug\n*F\n+ 1 CBFacilityDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityDAO\n*L\n185#1:532\n418#1:566\n460#1:579\n234#1:533\n234#1:534,2\n243#1:536,2\n264#1:538\n264#1:539\n265#1:540,3\n264#1:543\n285#1:544,2\n285#1:546,4\n307#1:551\n307#1:552,2\n341#1:554\n341#1:555,2\n398#1:563,3\n428#1:567\n428#1:568,3\n429#1:571\n429#1:572,3\n394#1:557\n394#1:558,3\n490#1:580\n490#1:581,3\n395#1:561,2\n430#1:575,2\n433#1:577,2\n494#1:584,2\n*E\n"})
public final class x implements js.m {
    private static final PropertyExpression DOC_ANCESTOR_FACILITY;
    private static final PropertyExpression DOC_ANCESTOR_FACILITY_TYPE;
    private static final VariableExpression DOC_ARRAY_FACET_CATEGORY;
    private static final VariableExpression DOC_ARRAY_FACET_ID_PROPERTY;
    private static final PropertyExpression DOC_DESCRIPTION_FACILITY;
    private static final PropertyExpression DOC_FACILITY_ID;
    private static final PropertyExpression DOC_FACILITY_NAME;
    private static final PropertyExpression DOC_FACILITY_SUBTYPE;
    private static final PropertyExpression DOC_FACILITY_TYPE;
    private final ln0.i categoryFiltersChannel;
    private final ln0.w database;
    private final ln0.i facilitiesChannel;
    private static final Facility.FacilityDataType[] FP_FACILITY_TYPES = {Facility.FacilityDataType.ENTERTAINMENT};

    static {
        PropertyExpression propertyExpressionProperty = Expression.property("ancestorFacilityType");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty, "property(...)");
        DOC_ANCESTOR_FACILITY_TYPE = propertyExpressionProperty;
        PropertyExpression propertyExpressionProperty2 = Expression.property(NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty2, "property(...)");
        DOC_FACILITY_ID = propertyExpressionProperty2;
        PropertyExpression propertyExpressionProperty3 = Expression.property(UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty3, "property(...)");
        DOC_FACILITY_TYPE = propertyExpressionProperty3;
        PropertyExpression propertyExpressionProperty4 = Expression.property("name");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty4, "property(...)");
        DOC_FACILITY_NAME = propertyExpressionProperty4;
        PropertyExpression propertyExpressionProperty5 = Expression.property("subType");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty5, "property(...)");
        DOC_FACILITY_SUBTYPE = propertyExpressionProperty5;
        PropertyExpression propertyExpressionProperty6 = Expression.property("ancestorFacility");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty6, "property(...)");
        DOC_ANCESTOR_FACILITY = propertyExpressionProperty6;
        PropertyExpression propertyExpressionProperty7 = Expression.property(ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty7, "property(...)");
        DOC_DESCRIPTION_FACILITY = propertyExpressionProperty7;
        VariableExpression variableExpressionVariable = ArrayExpression.variable("facet.facetId");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable, "variable(...)");
        DOC_ARRAY_FACET_ID_PROPERTY = variableExpressionVariable;
        VariableExpression variableExpressionVariable2 = ArrayExpression.variable("facet.group");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable2, "variable(...)");
        DOC_ARRAY_FACET_CATEGORY = variableExpressionVariable2;
    }

    public x(ln0.w wVar, ln0.i iVar, ln0.i iVar2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "facilitiesChannel");
        Intrinsics.checkNotNullParameter(iVar2, "categoryFiltersChannel");
        this.database = wVar;
        this.facilitiesChannel = iVar;
        this.categoryFiltersChannel = iVar2;
    }

    private final Expression n(String[] facetIds, Expression additionalFacetFilterExpression) {
        ArrayList arrayList = new ArrayList(facetIds.length);
        for (String str : facetIds) {
            arrayList.add(Expression.string(str));
        }
        ArrayExpressionSatisfies arrayExpressionSatisfiesIn = ArrayExpression.any(ArrayExpression.variable("facet")).in(Expression.property("facets"));
        VariableExpression variableExpression = DOC_ARRAY_FACET_ID_PROPERTY;
        Expression[] expressionArr = (Expression[]) arrayList.toArray(new Expression[0]);
        Expression expressionSatisfies = arrayExpressionSatisfiesIn.satisfies(variableExpression.in((Expression[]) Arrays.copyOf(expressionArr, expressionArr.length)).and(additionalFacetFilterExpression));
        Intrinsics.checkNotNullExpressionValue(expressionSatisfies, "satisfies(...)");
        return expressionSatisfies;
    }

    private final Expression o(List<String> ids, boolean includePOIs) {
        List<String> list = ids;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Expression.string(z((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Expression.string((String) it2.next()));
        }
        MetaExpression metaExpression = Meta.id;
        Expression[] expressionArr = (Expression[]) arrayList.toArray(new Expression[0]);
        Expression expressionIn = metaExpression.in((Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
        Intrinsics.checkNotNullExpressionValue(expressionIn, "in(...)");
        Expression expressionBooleanValue = Expression.booleanValue(false);
        Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "booleanValue(...)");
        if (includePOIs) {
            PropertyExpression propertyExpression = DOC_ANCESTOR_FACILITY;
            Expression[] expressionArr2 = (Expression[]) arrayList2.toArray(new Expression[0]);
            expressionBooleanValue = propertyExpression.in((Expression[]) Arrays.copyOf(expressionArr2, expressionArr2.length)).and(DOC_FACILITY_TYPE.equalTo(Expression.string("point-of-interest")));
            Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "and(...)");
        }
        Expression expressionAnd = DOC_FACILITY_ID.isValued().and(expressionIn.or(expressionBooleanValue));
        Intrinsics.checkNotNullExpressionValue(expressionAnd, "and(...)");
        return expressionAnd;
    }

    private final Iterable<Facility> p(Expression additionalConditions) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(kp.f.a(this.database, this.facilitiesChannel).and(additionalConditions));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl(CollectionsKt.toList(new ln0.c(where, null, new kp.j(Facility.class), null, 10, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (Iterable) obj;
    }

    private final dp.g<Facility> q(Expression additionalConditions) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(kp.f.a(this.database, this.facilitiesChannel).and(additionalConditions));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl(new ln0.g(where, Facility.class, new kp.j(Facility.class), Long.valueOf(this.database.P())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        dp.h hVar = new dp.h();
        if (Result.isFailure-impl(obj)) {
            obj = hVar;
        }
        return (dp.g) obj;
    }

    private final List<Facility> r(String[] facetIds, Expression additionalFacetFilterExpression) {
        return CollectionsKt.toList(p(n(facetIds, additionalFacetFilterExpression)));
    }

    static /* synthetic */ List s(x xVar, String[] strArr, Expression expression, int i, Object obj) {
        if ((i & 2) != 0) {
            expression = Expression.booleanValue(true);
            Intrinsics.checkNotNullExpressionValue(expression, "booleanValue(...)");
        }
        return xVar.r(strArr, expression);
    }

    private final dp.g<Facility> t(String[] facetIds, Expression additionalFacetFilterExpression) {
        return q(n(facetIds, additionalFacetFilterExpression));
    }

    static /* synthetic */ dp.g u(x xVar, String[] strArr, Expression expression, int i, Object obj) {
        if ((i & 2) != 0) {
            expression = Expression.booleanValue(true);
            Intrinsics.checkNotNullExpressionValue(expression, "booleanValue(...)");
        }
        return xVar.t(strArr, expression);
    }

    private final Iterable<Facility> v(List<String> ids, boolean includePOIs) {
        return ids.isEmpty() ? CollectionsKt.emptyList() : p(o(ids, includePOIs));
    }

    private final dp.g<Facility> w(List<String> ids, boolean includePOIs) {
        return q(o(ids, includePOIs));
    }

    static /* synthetic */ dp.g x(x xVar, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return xVar.w(list, z);
    }

    private final Iterable<Facility> y(boolean includePois, Facility.FacilityDataType... types) {
        ArrayList arrayList = new ArrayList(types.length);
        for (Facility.FacilityDataType facilityDataType : types) {
            arrayList.add(Expression.string(facilityDataType.getType()));
        }
        PropertyExpression propertyExpression = DOC_FACILITY_TYPE;
        Expression[] expressionArr = (Expression[]) arrayList.toArray(new Expression[0]);
        Expression expressionIn = propertyExpression.in((Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
        Intrinsics.checkNotNullExpressionValue(expressionIn, "in(...)");
        Expression expressionBooleanValue = Expression.booleanValue(false);
        Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "booleanValue(...)");
        if (includePois) {
            Expression expressionBooleanValue2 = Expression.booleanValue(false);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Expression expressionEqualTo = DOC_ANCESTOR_FACILITY_TYPE.equalTo((Expression) it.next());
                Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
                expressionBooleanValue2 = expressionBooleanValue2.or(expressionEqualTo);
            }
            Expression expressionAnd = expressionBooleanValue2.and(DOC_FACILITY_TYPE.equalTo(Expression.string("point-of-interest")));
            PropertyExpression propertyExpression2 = DOC_FACILITY_SUBTYPE;
            expressionBooleanValue = expressionAnd.and(Expression.not(propertyExpression2.isValued().and(propertyExpression2.in(new Expression[]{Expression.string("PhotoPass"), Expression.string("Restroom")}))));
            Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "and(...)");
        }
        Expression expressionAnd2 = DOC_FACILITY_ID.isValued().and(expressionIn.or(expressionBooleanValue));
        Intrinsics.checkNotNullExpressionValue(expressionAnd2, "and(...)");
        return p(expressionAnd2);
    }

    private final String z(String id) {
        return this.database.N(this.facilitiesChannel) + "." + ks.b.a(id) + "." + id;
    }

    @Override // js.m
    public List<Facility> a(Facility.FacilityDataType... types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return CollectionsKt.toList(y(false, (Facility.FacilityDataType[]) Arrays.copyOf(types, types.length)));
    }

    @Override // js.m
    public List<Facility> b(List<String> ids, boolean includeAncestor) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return CollectionsKt.toList(v(ids, includeAncestor));
    }

    @Override // js.m
    public List<Facility> c(String ancestorId) {
        if (ancestorId == null || ancestorId.length() == 0) {
            return CollectionsKt.emptyList();
        }
        Expression expressionEqualTo = DOC_ANCESTOR_FACILITY.equalTo(Expression.string(ancestorId));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return CollectionsKt.toList(p(expressionEqualTo));
    }

    @Override // js.m
    public dp.g<Facility> d(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return x(this, ids, false, 2, null);
    }

    @Override // js.m
    public dp.g<Facility> e(String... facetIds) {
        Intrinsics.checkNotNullParameter(facetIds, "facetIds");
        return u(this, (String[]) Arrays.copyOf(facetIds, facetIds.length), null, 2, null);
    }

    @Override // js.m
    public List<Facility> f(Facility.FacilityDataType type, String... subtypes) {
        Intrinsics.checkNotNullParameter(type, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(subtypes, "subtypes");
        ArrayList arrayListK = com.google.common.collect.u0.k(Arrays.copyOf(subtypes, subtypes.length));
        Iterable<Facility> iterableY = y(false, type);
        ArrayList arrayList = new ArrayList();
        for (Facility facility : iterableY) {
            Facility facility2 = facility;
            if (facility2.getSubType() != null && arrayListK.contains(facility2.getSubType())) {
                arrayList.add(facility);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    @Override // js.m
    public Facility findWithId(String id) {
        if (id == null) {
            return null;
        }
        Expression expressionEqualTo = Meta.id.equalTo(Expression.string(z(id)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return (Facility) CollectionsKt.firstOrNull(p(expressionEqualTo));
    }

    @Override // js.m
    public dp.g<Facility> g(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Expression expressionEqualTo = Meta.id.equalTo(Expression.string(z(facilityId)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return q(expressionEqualTo);
    }

    @Override // js.m
    public List<Facility> h(List<String> resortIds) {
        Intrinsics.checkNotNullParameter(resortIds, "resortIds");
        Iterable<Facility> iterableY = y(false, Facility.FacilityDataType.HOTELS);
        HashSet hashSet = new HashSet();
        for (Facility facility : iterableY) {
            List<FacilityFacet> facets = facility.getFacets();
            if (resortIds.contains(facility.getId()) && facets != null) {
                for (FacilityFacet facilityFacet : facets) {
                    if (Intrinsics.areEqual("resortActivityGrouping", facilityFacet.getCategory())) {
                        hashSet.add(facilityFacet.getFacetId());
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Facility facility2 : iterableY) {
            List<FacilityFacet> facets2 = facility2.getFacets();
            if (facets2 != null) {
                List<FacilityFacet> list = facets2;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (FacilityFacet facilityFacet2 : list) {
                        if (!hashSet.isEmpty()) {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual((String) it.next(), facilityFacet2.getFacetId())) {
                                    arrayList.add(facility2);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    @Override // js.m
    public List<FacilityFacet> i(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Facility facilityFindWithId = findWithId(facilityId);
        if (facilityFindWithId == null || facilityFindWithId.getFacets() == null) {
            return CollectionsKt.emptyList();
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        return facets;
    }

    @Override // js.m
    public Map<String, List<FacilityFacet>> j(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        HashMap mapN = com.google.common.collect.v0.n();
        for (FacilityFacet facilityFacet : i(facilityId)) {
            String category = facilityFacet.getCategory();
            if (!mapN.containsKey(category)) {
                Intrinsics.checkNotNull(mapN);
                mapN.put(category, com.google.common.collect.u0.h());
            }
            List list = (List) mapN.get(category);
            if (list != null) {
                list.add(facilityFacet);
            }
        }
        Intrinsics.checkNotNull(mapN);
        return mapN;
    }

    @Override // js.m
    public List<Facility> k(String... facetIds) {
        Intrinsics.checkNotNullParameter(facetIds, "facetIds");
        return s(this, (String[]) Arrays.copyOf(facetIds, facetIds.length), null, 2, null);
    }

    @Override // js.m
    public List<Facility> l(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return b(ids, true);
    }

    @Override // js.m
    public CategoryFilters m(String category) {
        Object obj;
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(category, this.categoryFiltersChannel))));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl((CategoryFilters) CollectionsKt.firstOrNull(new ln0.c(where, null, new kp.j(CategoryFilters.class), null, 10, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (CategoryFilters) obj;
    }
}
