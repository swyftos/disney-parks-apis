package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.PropertyExpression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0016\u0010\u0015\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u0010\"\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dash/dao/x;", "Loo/n;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/couchbase/lite/Expression;", "condition", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "d", "(Lcom/couchbase/lite/Expression;)Lcom/disney/wdpro/dash/g;", "a", "()Lcom/disney/wdpro/dash/g;", "", "", "facilityIds", "b", "([Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "alternateIds", "c", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFacilityStatusDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFacilityStatusDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityStatusDAO\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,103:1\n11561#2:104\n11896#2,3:105\n11561#2:110\n11896#2,3:111\n37#3,2:108\n37#3,2:114\n*S KotlinDebug\n*F\n+ 1 CBFacilityStatusDAO.kt\ncom/disney/wdpro/dash/dao/CBFacilityStatusDAO\n*L\n59#1:104\n59#1:105,3\n72#1:110\n72#1:111,3\n60#1:108,2\n73#1:114,2\n*E\n"})
public final class x implements oo.n {

    @NotNull
    private static final SelectResult.As ALTERNATE_ID_PROPERTY;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_STATUS_ALTERNATE_ID;

    @NotNull
    private static final PropertyExpression DOC_FACILITY_STATUS_ID;

    @NotNull
    private static final SelectResult.As FASTPASS_AVAILABLE_PROPERTY;

    @NotNull
    private static final SelectResult.As FASTPASS_END_PROPERTY;

    @NotNull
    private static final SelectResult.As FASTPASS_START_PROPERTY;

    @NotNull
    private static final SelectResult.As LAST_OFFLINE_PROPERTY;

    @NotNull
    private static final SelectResult.As LAST_UPDATE_PROPERTY;

    @NotNull
    private static final SelectResult.As META_ID_PROPERTY;

    @NotNull
    private static final PropertyExpression META_ID_PROPERTY_EXP;

    @NotNull
    private static final SelectResult.As SELECT_ID_PROPERTY;

    @NotNull
    private static final SelectResult.As SINGLE_RIDER_PROPERTY;

    @NotNull
    private static final SelectResult.As STATUSES_PROPERTY;

    @NotNull
    private static final SelectResult.As STATUS_PROPERTY;

    @NotNull
    private static final String WAITTIMES_MINUTES_PROPERTY = "waitMinutes";

    @NotNull
    private static final SelectResult.As WAIT_MINUTES_PROPERTY;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    static {
        SelectResult.As asProperty = SelectResult.property("id");
        Intrinsics.checkNotNullExpressionValue(asProperty, "property(...)");
        SELECT_ID_PROPERTY = asProperty;
        SelectResult.As as = SelectResult.expression(Meta.id).as("_id");
        Intrinsics.checkNotNullExpressionValue(as, "as(...)");
        META_ID_PROPERTY = as;
        SelectResult.As asProperty2 = SelectResult.property(com.disney.wdpro.dash.g.LAST_OFFLINE_TRANSITION);
        Intrinsics.checkNotNullExpressionValue(asProperty2, "property(...)");
        LAST_OFFLINE_PROPERTY = asProperty2;
        SelectResult.As asProperty3 = SelectResult.property(com.disney.wdpro.dash.g.LAST_UPDATE);
        Intrinsics.checkNotNullExpressionValue(asProperty3, "property(...)");
        LAST_UPDATE_PROPERTY = asProperty3;
        SelectResult.As asProperty4 = SelectResult.property("status");
        Intrinsics.checkNotNullExpressionValue(asProperty4, "property(...)");
        STATUS_PROPERTY = asProperty4;
        SelectResult.As asProperty5 = SelectResult.property("statuses");
        Intrinsics.checkNotNullExpressionValue(asProperty5, "property(...)");
        STATUSES_PROPERTY = asProperty5;
        SelectResult.As asProperty6 = SelectResult.property("singleRider");
        Intrinsics.checkNotNullExpressionValue(asProperty6, "property(...)");
        SINGLE_RIDER_PROPERTY = asProperty6;
        SelectResult.As asProperty7 = SelectResult.property(WAITTIMES_MINUTES_PROPERTY);
        Intrinsics.checkNotNullExpressionValue(asProperty7, "property(...)");
        WAIT_MINUTES_PROPERTY = asProperty7;
        SelectResult.As asProperty8 = SelectResult.property("fastPassStartTime");
        Intrinsics.checkNotNullExpressionValue(asProperty8, "property(...)");
        FASTPASS_START_PROPERTY = asProperty8;
        SelectResult.As asProperty9 = SelectResult.property("fastPassEndTime");
        Intrinsics.checkNotNullExpressionValue(asProperty9, "property(...)");
        FASTPASS_END_PROPERTY = asProperty9;
        SelectResult.As asProperty10 = SelectResult.property("fastPassAvailable");
        Intrinsics.checkNotNullExpressionValue(asProperty10, "property(...)");
        FASTPASS_AVAILABLE_PROPERTY = asProperty10;
        SelectResult.As asProperty11 = SelectResult.property("alternateId");
        Intrinsics.checkNotNullExpressionValue(asProperty11, "property(...)");
        ALTERNATE_ID_PROPERTY = asProperty11;
        PropertyExpression propertyExpressionProperty = Expression.property("_id");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty, "property(...)");
        META_ID_PROPERTY_EXP = propertyExpressionProperty;
        PropertyExpression propertyExpressionProperty2 = Expression.property("id");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty2, "property(...)");
        DOC_FACILITY_STATUS_ID = propertyExpressionProperty2;
        PropertyExpression propertyExpressionProperty3 = Expression.property("alternateId");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty3, "property(...)");
        DOC_FACILITY_STATUS_ALTERNATE_ID = propertyExpressionProperty3;
    }

    public x(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final com.disney.wdpro.dash.g<WaitTimeInfo> d(Expression condition) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{META_ID_PROPERTY, LAST_OFFLINE_PROPERTY, LAST_UPDATE_PROPERTY, SELECT_ID_PROPERTY, STATUS_PROPERTY, SINGLE_RIDER_PROPERTY, WAIT_MINUTES_PROPERTY, FASTPASS_START_PROPERTY, FASTPASS_END_PROPERTY, FASTPASS_AVAILABLE_PROPERTY, STATUSES_PROPERTY, ALTERNATE_ID_PROPERTY}).from(DataSource.collection(collectionA)).where(META_ID_PROPERTY_EXP.equalTo(Expression.string(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT)).or(com.disney.wdpro.dash.util.f.a(this.database, this.channel).and(Expression.property("id").isValued()).and(condition)));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, WaitTimeInfo.class, null, Long.valueOf(this.database.P()), 4, null);
    }

    static /* synthetic */ com.disney.wdpro.dash.g e(x xVar, Expression expression, int i, Object obj) {
        if ((i & 1) != 0) {
            expression = Expression.booleanValue(true);
            Intrinsics.checkNotNullExpressionValue(expression, "booleanValue(...)");
        }
        return xVar.d(expression);
    }

    @NotNull
    public com.disney.wdpro.dash.g<WaitTimeInfo> a() {
        return e(this, null, 1, null);
    }

    @NotNull
    public com.disney.wdpro.dash.g<WaitTimeInfo> b(@NotNull String... facilityIds) {
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        if (facilityIds.length == 0) {
            Database databaseH = this.database.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
            if (collectionA == null) {
                return new com.disney.wdpro.dash.h();
            }
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Expression.booleanValue(false));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            return new com.disney.wdpro.dash.couchbase.g(where, null, null, null, 14, null);
        }
        ArrayList arrayList = new ArrayList(facilityIds.length);
        for (String str : facilityIds) {
            arrayList.add(Expression.string(str));
        }
        PropertyExpression propertyExpression = DOC_FACILITY_STATUS_ID;
        Expression[] expressionArr = (Expression[]) arrayList.toArray(new Expression[0]);
        Expression expressionIn = propertyExpression.in((Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
        Intrinsics.checkNotNullExpressionValue(expressionIn, "in(...)");
        return d(expressionIn);
    }

    @NotNull
    public com.disney.wdpro.dash.g<WaitTimeInfo> c(@NotNull String... alternateIds) {
        Intrinsics.checkNotNullParameter(alternateIds, "alternateIds");
        if (alternateIds.length == 0) {
            Database databaseH = this.database.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
            if (collectionA == null) {
                return new com.disney.wdpro.dash.h();
            }
            Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Expression.booleanValue(false));
            Intrinsics.checkNotNullExpressionValue(where, "where(...)");
            return new com.disney.wdpro.dash.couchbase.g(where, null, null, null, 14, null);
        }
        ArrayList arrayList = new ArrayList(alternateIds.length);
        for (String str : alternateIds) {
            arrayList.add(Expression.string(str));
        }
        PropertyExpression propertyExpression = DOC_FACILITY_STATUS_ALTERNATE_ID;
        Expression[] expressionArr = (Expression[]) arrayList.toArray(new Expression[0]);
        Expression expressionIn = propertyExpression.in((Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
        Intrinsics.checkNotNullExpressionValue(expressionIn, "in(...)");
        return d(expressionIn);
    }
}
