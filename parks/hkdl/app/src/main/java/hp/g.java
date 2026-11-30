package hp;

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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lhp/g;", "Ljs/d;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/couchbase/lite/Expression;", "endPredicate", "Ldp/g;", "Lcom/disney/wdpro/facility/model/Character;", "c", "(Lcom/couchbase/lite/Expression;)Ldp/g;", "a", "()Ldp/g;", "", "characterId", "b", "(Ljava/lang/String;)Ldp/g;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBCharacterDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBCharacterDAO.kt\ncom/disney/wdpro/dash/dao/CBCharacterDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,89:1\n23#2:90\n*S KotlinDebug\n*F\n+ 1 CBCharacterDAO.kt\ncom/disney/wdpro/dash/dao/CBCharacterDAO\n*L\n73#1:90\n*E\n"})
public final class g implements js.d {
    private static final PropertyExpression APPEARANCES_PROPERTY;
    private static final VariableExpression APPEARANCE_VAR;
    private static final PropertyExpression CHARACTER_ID_PROPERTY;
    private static final VariableExpression FACILITY_ID_VAR;
    private final ln0.i channel;
    private final ln0.w database;

    static {
        PropertyExpression propertyExpressionProperty = Expression.property("appearances");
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

    public g(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final dp.g<Character> c(Expression endPredicate) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new dp.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.channel).and(APPEARANCES_PROPERTY.isValued()).and(endPredicate));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ln0.g(where, null, new kp.j(Character.class), null, 10, null);
    }

    @Override // js.d
    public dp.g<Character> a() {
        Expression expressionNotNullOrMissing = CHARACTER_ID_PROPERTY.notNullOrMissing();
        Intrinsics.checkNotNullExpressionValue(expressionNotNullOrMissing, "notNullOrMissing(...)");
        return c(expressionNotNullOrMissing);
    }

    @Override // js.d
    public dp.g<Character> b(String characterId) {
        Intrinsics.checkNotNullParameter(characterId, "characterId");
        Expression expressionEqualTo = CHARACTER_ID_PROPERTY.equalTo(Expression.string(characterId));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return c(expressionEqualTo);
    }
}
