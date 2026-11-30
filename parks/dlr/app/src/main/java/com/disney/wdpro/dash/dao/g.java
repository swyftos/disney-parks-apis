package com.disney.wdpro.dash.dao;

import com.couchbase.lite.ArrayExpression;
import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.PropertyExpression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.VariableExpression;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.Character;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dash/dao/g;", "Lyn/c;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/couchbase/lite/Expression;", "endPredicate", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/Character;", "c", "(Lcom/couchbase/lite/Expression;)Lcom/disney/wdpro/dash/g;", "a", "()Lcom/disney/wdpro/dash/g;", "", "characterId", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBCharacterDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBCharacterDAO.kt\ncom/disney/wdpro/dash/dao/CBCharacterDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,89:1\n23#2:90\n*S KotlinDebug\n*F\n+ 1 CBCharacterDAO.kt\ncom/disney/wdpro/dash/dao/CBCharacterDAO\n*L\n73#1:90\n*E\n"})
public final class g implements yn.c {

    @NotNull
    private static final PropertyExpression APPEARANCES_PROPERTY;

    @NotNull
    private static final String APPEARANCES_PROPERTY_STRING = "appearances";

    @NotNull
    private static final VariableExpression APPEARANCE_VAR;

    @NotNull
    private static final PropertyExpression CHARACTER_ID_PROPERTY;

    @NotNull
    private static final VariableExpression FACILITY_ID_VAR;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    static {
        PropertyExpression propertyExpressionProperty = Expression.property(APPEARANCES_PROPERTY_STRING);
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty, "property(...)");
        APPEARANCES_PROPERTY = propertyExpressionProperty;
        PropertyExpression propertyExpressionProperty2 = Expression.property("characterId");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty2, "property(...)");
        CHARACTER_ID_PROPERTY = propertyExpressionProperty2;
        VariableExpression variableExpressionVariable = ArrayExpression.variable("appearance");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable, "variable(...)");
        APPEARANCE_VAR = variableExpressionVariable;
        VariableExpression variableExpressionVariable2 = ArrayExpression.variable("appearance.facilityId");
        Intrinsics.checkNotNullExpressionValue(variableExpressionVariable2, "variable(...)");
        FACILITY_ID_VAR = variableExpressionVariable2;
    }

    public g(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final com.disney.wdpro.dash.g<Character> c(Expression endPredicate) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.channel).and(APPEARANCES_PROPERTY.isValued()).and(endPredicate));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g(where, null, new com.disney.wdpro.dash.util.j(Character.class), null, 10, null);
    }

    @NotNull
    public com.disney.wdpro.dash.g<Character> a() {
        Expression expressionNotNullOrMissing = CHARACTER_ID_PROPERTY.notNullOrMissing();
        Intrinsics.checkNotNullExpressionValue(expressionNotNullOrMissing, "notNullOrMissing(...)");
        return c(expressionNotNullOrMissing);
    }

    @NotNull
    public com.disney.wdpro.dash.g<Character> b(@NotNull String characterId) {
        Intrinsics.checkNotNullParameter(characterId, "characterId");
        Expression expressionEqualTo = CHARACTER_ID_PROPERTY.equalTo(Expression.string(characterId));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return c(expressionEqualTo);
    }
}
