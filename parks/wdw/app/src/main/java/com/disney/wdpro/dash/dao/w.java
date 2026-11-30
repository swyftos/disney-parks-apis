package com.disney.wdpro.dash.dao;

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
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.BuildingLocation;
import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 `2\u00020\u00012\u00020\u00022\u00020\u0003:\u00010B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110 2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J)\u0010'\u001a\u00020\u00142\u000e\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r2\b\b\u0002\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J3\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r\"\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J3\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r\"\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J)\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u0004\u0018\u00010\u00112\b\u0010-\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b5\u00106J+\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u00109J#\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00182\u0006\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b>\u00104J\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0006\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b?\u0010@J#\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00110 2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\bA\u0010BJ)\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r\"\u00020\u0019H\u0016¢\u0006\u0004\bC\u0010DJ)\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r\"\u00020\u0019H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u0019H\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\bL\u0010MJ1\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\u0006\u0010N\u001a\u00020\u000e2\u0012\u0010O\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\r\"\u00020\u0019H\u0016¢\u0006\u0004\bP\u0010QJ#\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00110\u00182\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\bS\u0010;J)\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110T2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\bU\u0010VJ+\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u00182\u0006\u0010<\u001a\u00020\u00192\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00190WH\u0016¢\u0006\u0004\bZ\u0010[J)\u0010\\\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u00180T2\u0006\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010_¨\u0006a"}, d2 = {"Lcom/disney/wdpro/dash/dao/w;", "Loo/m;", "Loo/c;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "facilitiesChannel", "categoryFiltersChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/dash/couchbase/i;)V", "", "includePois", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "types", "", "Lcom/disney/wdpro/facility/model/Facility;", "C", "(Z[Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/lang/Iterable;", "Lcom/couchbase/lite/Expression;", "additionalConditions", "s", "(Lcom/couchbase/lite/Expression;)Ljava/lang/Iterable;", "", "", "ids", "includePOIs", "r", "(Ljava/util/List;Z)Lcom/couchbase/lite/Expression;", "y", "(Ljava/util/List;Z)Ljava/lang/Iterable;", "Lcom/disney/wdpro/dash/g;", "A", "(Ljava/util/List;Z)Lcom/disney/wdpro/dash/g;", "t", "(Lcom/couchbase/lite/Expression;)Lcom/disney/wdpro/dash/g;", "facetIds", "additionalFacetFilterExpression", "q", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Lcom/couchbase/lite/Expression;", "u", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Ljava/util/List;", "w", "([Ljava/lang/String;Lcom/couchbase/lite/Expression;)Lcom/disney/wdpro/dash/g;", "id", "D", "(Ljava/lang/String;)Ljava/lang/String;", "a", "([Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/util/List;", "ancestorId", "d", "(Ljava/lang/String;)Ljava/util/List;", "findWithId", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "includeAncestor", "c", "(Ljava/util/List;Z)Ljava/util/List;", "n", "(Ljava/util/List;)Ljava/util/List;", "facilityId", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "k", "i", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "e", "(Ljava/util/List;)Lcom/disney/wdpro/dash/g;", "m", "([Ljava/lang/String;)Ljava/util/List;", "f", "([Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "category", "Lcom/disney/wdpro/facility/model/CategoryFilters;", "p", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/CategoryFilters;", "Lcom/disney/wdpro/facility/model/Address;", "o", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Address;", "type", "subtypes", "g", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;[Ljava/lang/String;)Ljava/util/List;", "resortIds", "j", "", "h", "(Ljava/util/List;)Ljava/util/Map;", "", "buildingNamesList", "Lcom/disney/wdpro/facility/model/BuildingLocation;", "b", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/List;", "l", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFacilityDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFacilityDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,531:1\n23#2:532\n23#2:566\n23#2:579\n774#3:533\n865#3,2:534\n295#3,2:536\n774#3:538\n865#3:539\n1761#3,3:540\n866#3:543\n1193#3,2:544\n1267#3,4:546\n774#3:551\n865#3,2:552\n774#3:554\n865#3,2:555\n1803#3,3:563\n1563#3:567\n1634#3,3:568\n1563#3:571\n1634#3,3:572\n1#4:550\n11561#5:557\n11896#5,3:558\n11561#5:580\n11896#5,3:581\n37#6,2:561\n37#6,2:575\n37#6,2:577\n37#6,2:584\n*S KotlinDebug\n*F\n+ 1 CBFacilityDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityDAO\n*L\n185#1:532\n418#1:566\n460#1:579\n234#1:533\n234#1:534,2\n243#1:536,2\n264#1:538\n264#1:539\n265#1:540,3\n264#1:543\n285#1:544,2\n285#1:546,4\n307#1:551\n307#1:552,2\n341#1:554\n341#1:555,2\n398#1:563,3\n428#1:567\n428#1:568,3\n429#1:571\n429#1:572,3\n394#1:557\n394#1:558,3\n490#1:580\n490#1:581,3\n395#1:561,2\n430#1:575,2\n433#1:577,2\n494#1:584,2\n*E\n"})
public final class w implements oo.m, oo.c {

    @NotNull
    private static final PropertyExpression DOC_ANCESTOR_FACILITY;

    @NotNull
    private static final PropertyExpression DOC_ANCESTOR_FACILITY_TYPE;

    @NotNull
    private static final VariableExpression DOC_ARRAY_FACET_CATEGORY;

    @NotNull
    private static final VariableExpression DOC_ARRAY_FACET_ID_PROPERTY;

    @NotNull
    private static final PropertyExpression DOC_DESCRIPTION_FACILITY;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_ID;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_NAME;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_SUBTYPE;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_TYPE;

    @NotNull
    private static final String FACILITIES = "facilities";

    @NotNull
    private static final String POINT_OF_INTEREST = "point-of-interest";

    @NotNull
    private static final String RESORT_ACTIVITY_GROUPING = "resortActivityGrouping";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i categoryFiltersChannel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i facilitiesChannel;

    @NotNull
    private static final Facility.FacilityDataType[] FP_FACILITY_TYPES = {Facility.FacilityDataType.ENTERTAINMENT};

    static {
        PropertyExpression propertyExpressionProperty = Expression.property("ancestorFacilityType");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty, "property(...)");
        DOC_ANCESTOR_FACILITY_TYPE = propertyExpressionProperty;
        PropertyExpression propertyExpressionProperty2 = Expression.property("id");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty2, "property(...)");
        DOC_FACILITY_ID = propertyExpressionProperty2;
        PropertyExpression propertyExpressionProperty3 = Expression.property("type");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty3, "property(...)");
        DOC_FACILITY_TYPE = propertyExpressionProperty3;
        PropertyExpression propertyExpressionProperty4 = Expression.property(f0.NAME_PROPERTY);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty4, "property(...)");
        DOC_FACILITY_NAME = propertyExpressionProperty4;
        PropertyExpression propertyExpressionProperty5 = Expression.property("subType");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty5, "property(...)");
        DOC_FACILITY_SUBTYPE = propertyExpressionProperty5;
        PropertyExpression propertyExpressionProperty6 = Expression.property("ancestorFacility");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty6, "property(...)");
        DOC_ANCESTOR_FACILITY = propertyExpressionProperty6;
        PropertyExpression propertyExpressionProperty7 = Expression.property(CheckoutCouchbaseConstants.DESCRIPTION);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty7, "property(...)");
        DOC_DESCRIPTION_FACILITY = propertyExpressionProperty7;
        VariableExpression variableExpressionVariable = ArrayExpression.variable("facet.facetId");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable, "variable(...)");
        DOC_ARRAY_FACET_ID_PROPERTY = variableExpressionVariable;
        VariableExpression variableExpressionVariable2 = ArrayExpression.variable("facet.group");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable2, "variable(...)");
        DOC_ARRAY_FACET_CATEGORY = variableExpressionVariable2;
    }

    public w(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "facilitiesChannel");
        Intrinsics.checkNotNullParameter(iVar2, "categoryFiltersChannel");
        this.database = wVar;
        this.facilitiesChannel = iVar;
        this.categoryFiltersChannel = iVar2;
    }

    private final com.disney.wdpro.dash.g<Facility> A(List<String> ids, boolean includePOIs) {
        return t(r(ids, includePOIs));
    }

    static /* synthetic */ com.disney.wdpro.dash.g B(w wVar, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return wVar.A(list, z);
    }

    private final Iterable<Facility> C(boolean includePois, Facility.FacilityDataType... types) {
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
            Expression expressionAnd = expressionBooleanValue2.and(DOC_FACILITY_TYPE.equalTo(Expression.string(POINT_OF_INTEREST)));
            PropertyExpression propertyExpression2 = DOC_FACILITY_SUBTYPE;
            expressionBooleanValue = expressionAnd.and(Expression.not(propertyExpression2.isValued().and(propertyExpression2.in(new Expression[]{Expression.string(AnalyticsContextData.PHOTO_PASS_LINK_CATEGORY), Expression.string("Restroom")}))));
            Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "and(...)");
        }
        Expression expressionAnd2 = DOC_FACILITY_ID.isValued().and(expressionIn.or(expressionBooleanValue));
        Intrinsics.checkNotNullExpressionValue(expressionAnd2, "and(...)");
        return s(expressionAnd2);
    }

    private final String D(String id) {
        return this.database.N(this.facilitiesChannel) + PriceUtils.RADIX_POINT + po.a.a(id) + PriceUtils.RADIX_POINT + id;
    }

    private final Expression q(String[] facetIds, Expression additionalFacetFilterExpression) {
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

    private final Expression r(List<String> ids, boolean includePOIs) {
        List<String> list = ids;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Expression.string(D((String) it.next())));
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
            expressionBooleanValue = propertyExpression.in((Expression[]) Arrays.copyOf(expressionArr2, expressionArr2.length)).and(DOC_FACILITY_TYPE.equalTo(Expression.string(POINT_OF_INTEREST)));
            Intrinsics.checkNotNullExpressionValue(expressionBooleanValue, "and(...)");
        }
        Expression expressionAnd = DOC_FACILITY_ID.isValued().and(expressionIn.or(expressionBooleanValue));
        Intrinsics.checkNotNullExpressionValue(expressionAnd, "and(...)");
        return expressionAnd;
    }

    private final Iterable<Facility> s(Expression additionalConditions) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(com.disney.wdpro.dash.util.f.a(this.database, this.facilitiesChannel).and(additionalConditions));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl(CollectionsKt.toList(new com.disney.wdpro.dash.couchbase.c(where, null, new com.disney.wdpro.dash.util.j(Facility.class), null, 10, null)));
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

    private final com.disney.wdpro.dash.g<Facility> t(Expression additionalConditions) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(com.disney.wdpro.dash.util.f.a(this.database, this.facilitiesChannel).and(additionalConditions));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl(new com.disney.wdpro.dash.couchbase.g(where, Facility.class, new com.disney.wdpro.dash.util.j(Facility.class), Long.valueOf(this.database.P())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        com.disney.wdpro.dash.h hVar = new com.disney.wdpro.dash.h();
        if (Result.isFailure-impl(obj)) {
            obj = hVar;
        }
        return (com.disney.wdpro.dash.g) obj;
    }

    private final List<Facility> u(String[] facetIds, Expression additionalFacetFilterExpression) {
        return CollectionsKt.toList(s(q(facetIds, additionalFacetFilterExpression)));
    }

    static /* synthetic */ List v(w wVar, String[] strArr, Expression expression, int i, Object obj) {
        if ((i & 2) != 0) {
            expression = Expression.booleanValue(true);
            Intrinsics.checkNotNullExpressionValue(expression, "booleanValue(...)");
        }
        return wVar.u(strArr, expression);
    }

    private final com.disney.wdpro.dash.g<Facility> w(String[] facetIds, Expression additionalFacetFilterExpression) {
        return t(q(facetIds, additionalFacetFilterExpression));
    }

    static /* synthetic */ com.disney.wdpro.dash.g x(w wVar, String[] strArr, Expression expression, int i, Object obj) {
        if ((i & 2) != 0) {
            expression = Expression.booleanValue(true);
            Intrinsics.checkNotNullExpressionValue(expression, "booleanValue(...)");
        }
        return wVar.w(strArr, expression);
    }

    private final Iterable<Facility> y(List<String> ids, boolean includePOIs) {
        return ids.isEmpty() ? CollectionsKt.emptyList() : s(r(ids, includePOIs));
    }

    static /* synthetic */ Iterable z(w wVar, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return wVar.y(list, z);
    }

    @NotNull
    public List<Facility> a(@NotNull Facility.FacilityDataType... types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return CollectionsKt.toList(C(false, (Facility.FacilityDataType[]) Arrays.copyOf(types, types.length)));
    }

    @NotNull
    public List<BuildingLocation> b(@NotNull String facilityId, @NotNull Set<String> buildingNamesList) {
        List buildings;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(buildingNamesList, "buildingNamesList");
        Facility facilityFindWithId = findWithId(facilityId);
        if (facilityFindWithId == null || (buildings = facilityFindWithId.getBuildings()) == null) {
            return CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(buildings);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (buildingNamesList.contains(((BuildingLocation) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public List<Facility> c(@NotNull List<String> ids, boolean includeAncestor) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return CollectionsKt.toList(y(ids, includeAncestor));
    }

    @NotNull
    public List<Facility> d(@Nullable String ancestorId) {
        if (ancestorId == null || ancestorId.length() == 0) {
            return CollectionsKt.emptyList();
        }
        Expression expressionEqualTo = DOC_ANCESTOR_FACILITY.equalTo(Expression.string(ancestorId));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return CollectionsKt.toList(s(expressionEqualTo));
    }

    @NotNull
    public com.disney.wdpro.dash.g<Facility> e(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return B(this, ids, false, 2, null);
    }

    @NotNull
    public com.disney.wdpro.dash.g<Facility> f(@NotNull String... facetIds) {
        Intrinsics.checkNotNullParameter(facetIds, "facetIds");
        return x(this, (String[]) Arrays.copyOf(facetIds, facetIds.length), null, 2, null);
    }

    @Nullable
    public Facility findWithId(@Nullable String id) {
        if (id == null) {
            return null;
        }
        Expression expressionEqualTo = Meta.id.equalTo(Expression.string(D(id)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return (Facility) CollectionsKt.firstOrNull(s(expressionEqualTo));
    }

    @NotNull
    public List<Facility> g(@NotNull Facility.FacilityDataType type, @NotNull String... subtypes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subtypes, "subtypes");
        ArrayList arrayListL = q1.l(Arrays.copyOf(subtypes, subtypes.length));
        Iterable<Facility> iterableC = C(false, type);
        ArrayList arrayList = new ArrayList();
        for (Facility facility : iterableC) {
            Facility facility2 = facility;
            if (facility2.getSubType() != null && arrayListL.contains(facility2.getSubType())) {
                arrayList.add(facility);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    @NotNull
    public Map<String, Facility> h(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Iterable<Facility> iterableZ = z(this, ids, false, 2, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableZ, 10)), 16));
        for (Facility facility : iterableZ) {
            Pair pair = TuplesKt.to(facility.getId(), facility);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @NotNull
    public com.disney.wdpro.dash.g<Facility> i(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Expression expressionEqualTo = Meta.id.equalTo(Expression.string(D(facilityId)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return t(expressionEqualTo);
    }

    @NotNull
    public List<Facility> j(@NotNull List<String> resortIds) {
        Intrinsics.checkNotNullParameter(resortIds, "resortIds");
        Iterable<Facility> iterableC = C(false, Facility.FacilityDataType.HOTELS);
        HashSet hashSet = new HashSet();
        for (Facility facility : iterableC) {
            List<FacilityFacet> facets = facility.getFacets();
            if (resortIds.contains(facility.getId()) && facets != null) {
                for (FacilityFacet facilityFacet : facets) {
                    if (Intrinsics.areEqual(RESORT_ACTIVITY_GROUPING, facilityFacet.getCategory())) {
                        hashSet.add(facilityFacet.getFacetId());
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Facility facility2 : iterableC) {
            List facets2 = facility2.getFacets();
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

    @NotNull
    public List<FacilityFacet> k(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Facility facilityFindWithId = findWithId(facilityId);
        if (facilityFindWithId == null || facilityFindWithId.getFacets() == null) {
            return CollectionsKt.emptyList();
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        return facets;
    }

    @NotNull
    public Map<String, List<FacilityFacet>> l(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        HashMap mapT = t1.t();
        for (FacilityFacet facilityFacet : k(facilityId)) {
            String category = facilityFacet.getCategory();
            if (!mapT.containsKey(category)) {
                Intrinsics.checkNotNull(mapT);
                mapT.put(category, q1.i());
            }
            List list = (List) mapT.get(category);
            if (list != null) {
                list.add(facilityFacet);
            }
        }
        Intrinsics.checkNotNull(mapT);
        return mapT;
    }

    @NotNull
    public List<Facility> m(@NotNull String... facetIds) {
        Intrinsics.checkNotNullParameter(facetIds, "facetIds");
        return v(this, (String[]) Arrays.copyOf(facetIds, facetIds.length), null, 2, null);
    }

    @NotNull
    public List<Facility> n(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return c(ids, true);
    }

    @Nullable
    public Address o(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Facility facilityFindWithId = findWithId(facilityId);
        if (facilityFindWithId != null) {
            return facilityFindWithId.getAddress();
        }
        return null;
    }

    @Nullable
    public CategoryFilters p(@NotNull String category) {
        Object obj;
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            Result.Companion companion = Result.Companion;
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(category, this.categoryFiltersChannel))));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            obj = Result.constructor-impl((CategoryFilters) CollectionsKt.firstOrNull(new com.disney.wdpro.dash.couchbase.c(where, null, new com.disney.wdpro.dash.util.j(CategoryFilters.class), null, 10, null)));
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
