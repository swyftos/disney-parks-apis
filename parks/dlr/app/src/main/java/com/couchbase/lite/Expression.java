package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.JSONUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class Expression {
    private static final String PARAM_EXPRESSION = "expression";

    static final class AggregateExpression extends Expression {
        private final List<Expression> expressions;

        AggregateExpression(List<Expression> list) {
            this.expressions = list;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("[]");
            Iterator<Expression> it = this.expressions.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().asJSON());
            }
            return arrayList;
        }

        public List<Expression> getExpressions() {
            return this.expressions;
        }
    }

    static final class BinaryExpression extends Expression {
        private static final String OP_ADD = "+";
        private static final String OP_BETWEEN = "BETWEEN";
        private static final String OP_DIVIDE = "/";
        private static final String OP_EQUALS = "=";
        private static final String OP_GREATER = ">";
        private static final String OP_GREATER_OR_EQUAL = ">=";
        private static final String OP_IN = "IN";
        private static final String OP_IS = "IS";
        private static final String OP_IS_NOT = "IS NOT";
        private static final String OP_LESS = "<";
        private static final String OP_LESS_OR_EQUAL = "<=";
        private static final String OP_LIKE = "LIKE";
        private static final String OP_MODULO = "%";
        private static final String OP_MULTIPLY = "*";
        private static final String OP_NOT_EQUAL = "!=";
        private static final String OP_REGEX_LIKE = "regexp_like()";
        private static final String OP_SUBTRACT = "-";
        private final Expression lhs;
        private final String op;
        private final Expression rhs;

        BinaryExpression(Expression expression, Expression expression2, String str) {
            this.lhs = expression;
            this.rhs = expression2;
            this.op = str;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.op);
            arrayList.add(this.lhs.asJSON());
            if (!OP_BETWEEN.equals(this.op)) {
                arrayList.add(this.rhs.asJSON());
                return arrayList;
            }
            List<Expression> expressions = ((AggregateExpression) this.rhs).getExpressions();
            arrayList.add(expressions.get(0).asJSON());
            arrayList.add(expressions.get(1).asJSON());
            return arrayList;
        }
    }

    static final class CollationExpression extends Expression {
        private final Collation collation;
        private final Expression operand;

        CollationExpression(Expression expression, Collation collation) {
            this.operand = expression;
            this.collation = collation;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("COLLATE");
            arrayList.add(this.collation.asJSON());
            arrayList.add(this.operand.asJSON());
            return arrayList;
        }
    }

    static final class CompoundExpression extends Expression {
        private static final String OP_AND = "AND";
        private static final String OP_NOT = "NOT";
        private static final String OP_OR = "OR";
        private final String op;
        private final List<Expression> subexpressions;

        CompoundExpression(List<Expression> list, String str) {
            Preconditions.assertNotNull(list, "subexpressions");
            this.op = str;
            this.subexpressions = list;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.op);
            Iterator<Expression> it = this.subexpressions.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().asJSON());
            }
            return arrayList;
        }
    }

    static final class FTIExpression implements FullTextIndexExpression {
        private final String alias;
        private final String name;

        FTIExpression(String str, String str2) {
            this.name = str;
            this.alias = str2;
        }

        @Override // com.couchbase.lite.FullTextIndexExpression
        public IndexExpression from(String str) {
            return new FTIExpression(this.name, (String) Preconditions.assertNotNull(str, "alias"));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.alias;
            if (str != null) {
                sb.append(str);
                sb.append('.');
            }
            sb.append(this.name);
            return sb.toString();
        }
    }

    static final class FunctionExpression extends Expression {
        private final String func;
        private final List<Expression> params;

        FunctionExpression(String str, Expression... expressionArr) {
            this.func = str;
            this.params = Arrays.asList(expressionArr);
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.func);
            Iterator<Expression> it = this.params.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().asJSON());
            }
            return arrayList;
        }
    }

    static final class IdxExpression extends Expression {
        private final String func;
        private final IndexExpression idx;
        private final List<Expression> params;

        IdxExpression(String str, IndexExpression indexExpression, Expression... expressionArr) {
            this.func = str;
            this.idx = indexExpression;
            this.params = expressionArr == null ? null : Arrays.asList(expressionArr);
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.func);
            arrayList.add(this.idx.toString());
            List<Expression> list = this.params;
            if (list != null) {
                Iterator<Expression> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().asJSON());
                }
            }
            return arrayList;
        }
    }

    static final class ParameterExpression extends Expression {
        private final String name;

        ParameterExpression(String str) {
            this.name = str;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(APCommerceConstants.DOLLAR_SIGN + this.name);
            return arrayList;
        }
    }

    static final class UnaryExpression extends Expression {

        @Deprecated
        private static final int OP_MISSING = 1003;

        @Deprecated
        private static final int OP_NULL = 1002;
        private static final int OP_VALUED = 1001;
        private final int op;
        private final Expression operand;

        UnaryExpression(Expression expression, int i) {
            Preconditions.assertNotNull(expression, "operand");
            this.operand = expression;
            this.op = i;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList();
            String str = "IS";
            if (this.op == 1001) {
                str = "IS VALUED";
            }
            arrayList.add(str);
            arrayList.add(this.operand.asJSON());
            switch (this.op) {
                case 1002:
                    arrayList.add(null);
                case 1001:
                    return arrayList;
                case 1003:
                    arrayList.add(Collections.singletonList("MISSING"));
                    return arrayList;
                default:
                    throw new CouchbaseLiteError("Unexpected unary type: " + this.op);
            }
        }
    }

    static final class ValueExpression extends Expression {
        private final Object value;

        ValueExpression(Object obj) {
            verifySupportedType(obj);
            this.value = obj;
        }

        private Object listAsJSON(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("[]");
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(asJSON(it.next()));
            }
            return arrayList;
        }

        private Object mapAsJSON(Map<String, Object> map) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                map2.put(entry.getKey(), asJSON(entry.getValue()));
            }
            return map2;
        }

        private void verifySupportedType(Object obj) {
            if (obj == null || (obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Date) || (obj instanceof Map) || (obj instanceof List) || (obj instanceof Expression)) {
                return;
            }
            throw new IllegalArgumentException("Unsupported expression value type: " + obj.getClass());
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            return asJSON(this.value);
        }

        private Object asJSON(Object obj) {
            if (obj instanceof Date) {
                return JSONUtils.toJSONString((Date) obj);
            }
            if (obj instanceof Map) {
                return mapAsJSON((Map) obj);
            }
            if (obj instanceof List) {
                return listAsJSON((List) obj);
            }
            if (obj instanceof Expression) {
                return ((Expression) obj).asJSON();
            }
            verifySupportedType(obj);
            return obj;
        }
    }

    public static PropertyExpression all() {
        return new PropertyExpression("");
    }

    public static Expression booleanValue(boolean z) {
        return new ValueExpression(Boolean.valueOf(z));
    }

    public static Expression date(Date date) {
        return new ValueExpression(date);
    }

    public static Expression doubleValue(double d) {
        return new ValueExpression(Double.valueOf(d));
    }

    public static Expression floatValue(float f) {
        return new ValueExpression(Float.valueOf(f));
    }

    public static FullTextIndexExpression fullTextIndex(String str) {
        return new FTIExpression((String) Preconditions.assertNotNull(str, "indexName"), null);
    }

    public static Expression intValue(int i) {
        return new ValueExpression(Integer.valueOf(i));
    }

    public static Expression list(List<Object> list) {
        return new ValueExpression(list);
    }

    public static Expression longValue(long j) {
        return new ValueExpression(Long.valueOf(j));
    }

    public static Expression map(Map<String, Object> map) {
        return new ValueExpression(map);
    }

    public static Expression negated(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new CompoundExpression(Collections.singletonList(expression), "NOT");
    }

    public static Expression not(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return negated(expression);
    }

    public static Expression number(Number number) {
        return new ValueExpression(number);
    }

    public static Expression parameter(String str) {
        Preconditions.assertNotNull(str, PassesResourceConstants.AffiliationConstants.NAME);
        return new ParameterExpression(str);
    }

    public static PropertyExpression property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new PropertyExpression(str);
    }

    public static Expression string(String str) {
        return new ValueExpression(str);
    }

    public static Expression value(Object obj) {
        return new ValueExpression(obj);
    }

    public Expression add(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, TicketSalesConstants.PLUS_STRING);
    }

    public Expression and(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new CompoundExpression(Arrays.asList(this, expression), "AND");
    }

    abstract Object asJSON();

    public Expression between(Expression expression, Expression expression2) {
        Preconditions.assertNotNull(expression, "lower bound");
        Preconditions.assertNotNull(expression2, "upper bound");
        return new BinaryExpression(this, new AggregateExpression(Arrays.asList(expression, expression2)), "BETWEEN");
    }

    public Expression collate(Collation collation) {
        Preconditions.assertNotNull(collation, "collation");
        return new CollationExpression(this, collation);
    }

    public Expression divide(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "/");
    }

    public Expression equalTo(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "=");
    }

    public Expression greaterThan(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, ">");
    }

    public Expression greaterThanOrEqualTo(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, ">=");
    }

    public Expression in(Expression... expressionArr) {
        if (expressionArr.length > 0) {
            return new BinaryExpression(this, new AggregateExpression(Arrays.asList(expressionArr)), "IN");
        }
        throw new IllegalArgumentException("empty 'IN'.");
    }

    public Expression is(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "IS");
    }

    public Expression isNot(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "IS NOT");
    }

    public Expression isNotValued() {
        return negated(new UnaryExpression(this, C4Constants.WebSocketError.GOING_AWAY));
    }

    @Deprecated
    public Expression isNullOrMissing() {
        return new UnaryExpression(this, C4Constants.WebSocketError.PROTOCOL_ERROR).or(new UnaryExpression(this, C4Constants.WebSocketError.DATA_ERROR));
    }

    public Expression isValued() {
        return new UnaryExpression(this, C4Constants.WebSocketError.GOING_AWAY);
    }

    public Expression lessThan(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "<");
    }

    public Expression lessThanOrEqualTo(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "<=");
    }

    public Expression like(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "LIKE");
    }

    public Expression modulo(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "%");
    }

    public Expression multiply(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "*");
    }

    public Expression notEqualTo(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "!=");
    }

    @Deprecated
    public Expression notNullOrMissing() {
        return negated(isNullOrMissing());
    }

    public Expression or(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new CompoundExpression(Arrays.asList(this, expression), "OR");
    }

    public Expression regex(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, "regexp_like()");
    }

    public Expression subtract(Expression expression) {
        Preconditions.assertNotNull(expression, PARAM_EXPRESSION);
        return new BinaryExpression(this, expression, APCommerceConstants.DATE_SEPARATOR);
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + ClassUtils.objId(this) + ",json=" + asJSON() + "}";
    }
}
