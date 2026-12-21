package com.adobe.marketing.mobile.rulesengine;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class ConditionEvaluator implements Evaluating {
    private static final String OPERATOR_CONTAINS = "contains";
    private static final String OPERATOR_ENDS_WITH = "endsWith";
    private static final String OPERATOR_EQUALS = "equals";
    private static final String OPERATOR_EXISTS = "exists";
    private static final String OPERATOR_GREATER_THAN = "greaterThan";
    private static final String OPERATOR_GREATER_THAN_OR_EQUALS = "greaterEqual";
    private static final String OPERATOR_LESS_THAN = "lessThan";
    private static final String OPERATOR_LESS_THAN_OR_EQUALS = "lessEqual";
    private static final String OPERATOR_NOT_CONTAINS = "notContains";
    private static final String OPERATOR_NOT_EQUALS = "notEquals";
    private static final String OPERATOR_NOT_EXISTS = "notExist";
    private static final String OPERATOR_STARTS_WITH = "startsWith";
    private final Option option;

    public enum Option {
        DEFAULT,
        CASE_INSENSITIVE
    }

    private boolean exists(Object obj) {
        return obj != null;
    }

    private boolean notExists(Object obj) {
        return obj == null;
    }

    public ConditionEvaluator(Option option) {
        this.option = option;
    }

    public ConditionEvaluator() {
        this.option = Option.DEFAULT;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluating
    public <A, B> RulesResult evaluate(A a, String str, B b) {
        boolean zStartsWith;
        str.getClass();
        switch (str) {
            case "startsWith":
                zStartsWith = startsWith(a, b);
                break;
            case "greaterEqual":
                zStartsWith = greaterThanEquals(a, b);
                break;
            case "equals":
                zStartsWith = checkEqual(a, b);
                break;
            case "contains":
                zStartsWith = contains(a, b);
                break;
            case "notContains":
                zStartsWith = notContains(a, b);
                break;
            case "lessEqual":
                zStartsWith = lesserThanOrEqual(a, b);
                break;
            case "notEquals":
                zStartsWith = notEqual(a, b);
                break;
            case "greaterThan":
                zStartsWith = greaterThan(a, b);
                break;
            case "endsWith":
                zStartsWith = endsWith(a, b);
                break;
            case "lessThan":
                zStartsWith = lesserThan(a, b);
                break;
            default:
                return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, String.format("Operator is invalid \"%s\"", str));
        }
        if (zStartsWith) {
            return RulesResult.SUCCESS;
        }
        return new RulesResult(RulesResult.FailureType.CONDITION_FAILED, String.format("Condition not matched for operation \"%s\"", str));
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluating
    public <A> RulesResult evaluate(String str, A a) {
        boolean zExists;
        str.getClass();
        if (str.equals(OPERATOR_EXISTS)) {
            zExists = exists(a);
        } else if (str.equals(OPERATOR_NOT_EXISTS)) {
            zExists = notExists(a);
        } else {
            return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, String.format("Operator is invalid \"%s\"", str));
        }
        if (zExists) {
            return RulesResult.SUCCESS;
        }
        return new RulesResult(RulesResult.FailureType.CONDITION_FAILED, String.format("Condition not matched for operation \"%s\"", str));
    }

    private boolean checkEqual(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String) && this.option == Option.CASE_INSENSITIVE) {
            return obj.toString().equalsIgnoreCase(obj2.toString());
        }
        return obj.equals(obj2);
    }

    private boolean notEqual(Object obj, Object obj2) {
        return !checkEqual(obj, obj2);
    }

    private boolean startsWith(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        return string.matches((this.option == Option.CASE_INSENSITIVE ? "(?i)" : "") + Pattern.quote(string2) + ".*");
    }

    private boolean endsWith(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        return string.matches((this.option == Option.CASE_INSENSITIVE ? "(?i)" : "") + ".*" + Pattern.quote(string2));
    }

    private boolean greaterThan(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() <= dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean greaterThanEquals(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() < dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean lesserThan(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() >= dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean lesserThanOrEqual(Object obj, Object obj2) {
        Double dTryParseDouble = tryParseDouble(obj);
        Double dTryParseDouble2 = tryParseDouble(obj2);
        return (dTryParseDouble == null || dTryParseDouble2 == null || dTryParseDouble.doubleValue() > dTryParseDouble2.doubleValue()) ? false : true;
    }

    private boolean contains(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        if (this.option == Option.CASE_INSENSITIVE) {
            string = string.toLowerCase();
            string2 = string2.toLowerCase();
        }
        return string.contains(string2);
    }

    private boolean notContains(Object obj, Object obj2) {
        return !contains(obj, obj2);
    }

    private Double tryParseDouble(Object obj) {
        try {
            return Double.valueOf(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
