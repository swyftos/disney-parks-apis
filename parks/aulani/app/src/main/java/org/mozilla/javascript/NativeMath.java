package org.mozilla.javascript;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
final class NativeMath extends IdScriptableObject {
    private static final int Id_E = 20;
    private static final int Id_LN10 = 22;
    private static final int Id_LN2 = 23;
    private static final int Id_LOG10E = 25;
    private static final int Id_LOG2E = 24;
    private static final int Id_PI = 21;
    private static final int Id_SQRT1_2 = 26;
    private static final int Id_SQRT2 = 27;
    private static final int Id_abs = 2;
    private static final int Id_acos = 3;
    private static final int Id_asin = 4;
    private static final int Id_atan = 5;
    private static final int Id_atan2 = 6;
    private static final int Id_ceil = 7;
    private static final int Id_cos = 8;
    private static final int Id_exp = 9;
    private static final int Id_floor = 10;
    private static final int Id_log = 11;
    private static final int Id_max = 12;
    private static final int Id_min = 13;
    private static final int Id_pow = 14;
    private static final int Id_random = 15;
    private static final int Id_round = 16;
    private static final int Id_sin = 17;
    private static final int Id_sqrt = 18;
    private static final int Id_tan = 19;
    private static final int Id_toSource = 1;
    private static final int LAST_METHOD_ID = 19;
    private static final Object MATH_TAG = "Math";
    private static final int MAX_ID = 27;
    static final long serialVersionUID = -8838847185801131569L;

    static void init(Scriptable scriptable, boolean z) {
        NativeMath nativeMath = new NativeMath();
        nativeMath.activatePrototypeMap(27);
        nativeMath.setPrototype(getObjectPrototype(scriptable));
        nativeMath.setParentScope(scriptable);
        if (z) {
            nativeMath.sealObject();
        }
        ScriptableObject.defineProperty(scriptable, "Math", nativeMath, 2);
    }

    private NativeMath() {
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Math";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void initPrototypeId(int i) {
        double d;
        String str;
        String str2;
        String str3;
        if (i <= 19) {
            int i2 = 1;
            switch (i) {
                case 1:
                    str2 = "toSource";
                    i2 = 0;
                    str3 = str2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 2:
                    str3 = "abs";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 3:
                    str3 = "acos";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 4:
                    str3 = "asin";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 5:
                    str3 = "atan";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 6:
                    str3 = "atan2";
                    i2 = 2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 7:
                    str3 = "ceil";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 8:
                    str3 = "cos";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 9:
                    str3 = "exp";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 10:
                    str3 = "floor";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 11:
                    str3 = "log";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 12:
                    str3 = "max";
                    i2 = 2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 13:
                    str3 = "min";
                    i2 = 2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 14:
                    str3 = "pow";
                    i2 = 2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 15:
                    str2 = "random";
                    i2 = 0;
                    str3 = str2;
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 16:
                    str3 = "round";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 17:
                    str3 = "sin";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 18:
                    str3 = "sqrt";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                case 19:
                    str3 = "tan";
                    initPrototypeMethod(MATH_TAG, i, str3, i2);
                    return;
                default:
                    throw new IllegalStateException(String.valueOf(i));
            }
        }
        switch (i) {
            case 20:
                d = 2.718281828459045d;
                str = "E";
                break;
            case 21:
                d = 3.141592653589793d;
                str = "PI";
                break;
            case 22:
                d = 2.302585092994046d;
                str = "LN10";
                break;
            case 23:
                d = 0.6931471805599453d;
                str = "LN2";
                break;
            case 24:
                d = 1.4426950408889634d;
                str = "LOG2E";
                break;
            case 25:
                d = 0.4342944819032518d;
                str = "LOG10E";
                break;
            case 26:
                d = 0.7071067811865476d;
                str = "SQRT1_2";
                break;
            case 27:
                d = 1.4142135623730951d;
                str = "SQRT2";
                break;
            default:
                throw new IllegalStateException(String.valueOf(i));
        }
        initPrototypeValue(i, str, ScriptRuntime.wrapNumber(d), 7);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number;
        double dMin;
        if (!idFunctionObject.hasTag(MATH_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        double dAtan = Double.NaN;
        switch (iMethodId) {
            case 1:
                return "Math";
            case 2:
                number = ScriptRuntime.toNumber(objArr, 0);
                if (number == 0.0d) {
                    dAtan = 0.0d;
                } else {
                    if (number < 0.0d) {
                        number = -number;
                    }
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 3:
            case 4:
                double number2 = ScriptRuntime.toNumber(objArr, 0);
                if (number2 == number2 && -1.0d <= number2 && number2 <= 1.0d) {
                    number = iMethodId == 3 ? Math.acos(number2) : Math.asin(number2);
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 5:
                dAtan = Math.atan(ScriptRuntime.toNumber(objArr, 0));
                return ScriptRuntime.wrapNumber(dAtan);
            case 6:
                dAtan = Math.atan2(ScriptRuntime.toNumber(objArr, 0), ScriptRuntime.toNumber(objArr, 1));
                return ScriptRuntime.wrapNumber(dAtan);
            case 7:
                dAtan = Math.ceil(ScriptRuntime.toNumber(objArr, 0));
                return ScriptRuntime.wrapNumber(dAtan);
            case 8:
                double number3 = ScriptRuntime.toNumber(objArr, 0);
                if (number3 != Double.POSITIVE_INFINITY && number3 != Double.NEGATIVE_INFINITY) {
                    number = Math.cos(number3);
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 9:
                number = ScriptRuntime.toNumber(objArr, 0);
                if (number != Double.POSITIVE_INFINITY) {
                    if (number == Double.NEGATIVE_INFINITY) {
                        dAtan = 0.0d;
                    } else {
                        number = Math.exp(number);
                    }
                    return ScriptRuntime.wrapNumber(dAtan);
                }
                dAtan = number;
                return ScriptRuntime.wrapNumber(dAtan);
            case 10:
                dAtan = Math.floor(ScriptRuntime.toNumber(objArr, 0));
                return ScriptRuntime.wrapNumber(dAtan);
            case 11:
                double number4 = ScriptRuntime.toNumber(objArr, 0);
                if (number4 >= 0.0d) {
                    number = Math.log(number4);
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 12:
            case 13:
                double d = iMethodId != 12 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
                for (int i = 0; i != objArr.length; i++) {
                    double number5 = ScriptRuntime.toNumber(objArr[i]);
                    if (number5 != number5) {
                        dAtan = number5;
                        return ScriptRuntime.wrapNumber(dAtan);
                    }
                    if (iMethodId == 12) {
                        dMin = Math.max(d, number5);
                    } else {
                        dMin = Math.min(d, number5);
                    }
                    d = dMin;
                }
                dAtan = d;
                return ScriptRuntime.wrapNumber(dAtan);
            case 14:
                dAtan = js_pow(ScriptRuntime.toNumber(objArr, 0), ScriptRuntime.toNumber(objArr, 1));
                return ScriptRuntime.wrapNumber(dAtan);
            case 15:
                dAtan = Math.random();
                return ScriptRuntime.wrapNumber(dAtan);
            case 16:
                dAtan = ScriptRuntime.toNumber(objArr, 0);
                if (dAtan == dAtan && dAtan != Double.POSITIVE_INFINITY && dAtan != Double.NEGATIVE_INFINITY) {
                    long jRound = Math.round(dAtan);
                    if (jRound != 0) {
                        number = jRound;
                    } else if (dAtan < 0.0d) {
                        number = ScriptRuntime.negativeZero;
                    } else if (dAtan != 0.0d) {
                        dAtan = 0.0d;
                    }
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 17:
                double number6 = ScriptRuntime.toNumber(objArr, 0);
                if (number6 != Double.POSITIVE_INFINITY && number6 != Double.NEGATIVE_INFINITY) {
                    number = Math.sin(number6);
                    dAtan = number;
                }
                return ScriptRuntime.wrapNumber(dAtan);
            case 18:
                dAtan = Math.sqrt(ScriptRuntime.toNumber(objArr, 0));
                return ScriptRuntime.wrapNumber(dAtan);
            case 19:
                dAtan = Math.tan(ScriptRuntime.toNumber(objArr, 0));
                return ScriptRuntime.wrapNumber(dAtan);
            default:
                throw new IllegalStateException(String.valueOf(iMethodId));
        }
    }

    private double js_pow(double d, double d2) {
        if (d2 != d2) {
            return d2;
        }
        if (d2 == 0.0d) {
            return 1.0d;
        }
        if (d == 0.0d) {
            if (1.0d / d > 0.0d) {
                return d2 > 0.0d ? 0.0d : Double.POSITIVE_INFINITY;
            }
            long j = (long) d2;
            if (j != d2 || (j & 1) == 0) {
                return d2 > 0.0d ? 0.0d : Double.POSITIVE_INFINITY;
            }
            return d2 > 0.0d ? -0.0d : Double.NEGATIVE_INFINITY;
        }
        double dPow = Math.pow(d, d2);
        if (dPow != dPow) {
            if (d2 == Double.POSITIVE_INFINITY) {
                if (d < -1.0d || 1.0d < d) {
                    return Double.POSITIVE_INFINITY;
                }
                if (-1.0d < d && d < 1.0d) {
                    return 0.0d;
                }
            } else if (d2 == Double.NEGATIVE_INFINITY) {
                if (d < -1.0d || 1.0d < d) {
                    return 0.0d;
                }
                if (-1.0d < d && d < 1.0d) {
                    return Double.POSITIVE_INFINITY;
                }
            } else {
                if (d == Double.POSITIVE_INFINITY) {
                    return d2 > 0.0d ? Double.POSITIVE_INFINITY : 0.0d;
                }
                if (d == Double.NEGATIVE_INFINITY) {
                    long j2 = (long) d2;
                    if (j2 != d2 || (j2 & 1) == 0) {
                        return d2 > 0.0d ? Double.POSITIVE_INFINITY : 0.0d;
                    }
                    return d2 > 0.0d ? Double.NEGATIVE_INFINITY : -0.0d;
                }
            }
        }
        return dPow;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x017b  */
    /* JADX WARN: Code duplicated, block: B:126:0x017f A[ADDED_TO_REGION] */
    @Override // org.mozilla.javascript.IdScriptableObject
    protected int findPrototypeId(String str) {
        String str2;
        int i = 1;
        switch (str.length()) {
            case 1:
                if (str.charAt(0) == 'E') {
                    return 20;
                }
                str2 = null;
                i = 0;
                if (str2 != null || str2 == str || str2.equals(str)) {
                    return i;
                }
                return 0;
            case 2:
                if (str.charAt(0) == 'P' && str.charAt(1) == 'I') {
                    return 21;
                }
                str2 = null;
                i = 0;
                if (str2 != null) {
                }
                return i;
            case 3:
                char cCharAt = str.charAt(0);
                if (cCharAt != 'L') {
                    if (cCharAt != 'a') {
                        if (cCharAt != 'c') {
                            if (cCharAt != 'e') {
                                if (cCharAt != 'p') {
                                    if (cCharAt != 'l') {
                                        if (cCharAt == 'm') {
                                            char cCharAt2 = str.charAt(2);
                                            if (cCharAt2 == 'n') {
                                                if (str.charAt(1) == 'i') {
                                                    return 13;
                                                }
                                            } else if (cCharAt2 == 'x' && str.charAt(1) == 'a') {
                                                return 12;
                                            }
                                        } else if (cCharAt == 's') {
                                            if (str.charAt(2) == 'n' && str.charAt(1) == 'i') {
                                                return 17;
                                            }
                                        } else if (cCharAt == 't' && str.charAt(2) == 'n' && str.charAt(1) == 'a') {
                                            return 19;
                                        }
                                    } else if (str.charAt(2) == 'g' && str.charAt(1) == 'o') {
                                        return 11;
                                    }
                                } else if (str.charAt(2) == 'w' && str.charAt(1) == 'o') {
                                    return 14;
                                }
                            } else if (str.charAt(2) == 'p' && str.charAt(1) == 'x') {
                                return 9;
                            }
                        } else if (str.charAt(2) == 's' && str.charAt(1) == 'o') {
                            return 8;
                        }
                    } else if (str.charAt(2) == 's' && str.charAt(1) == 'b') {
                        return 2;
                    }
                } else if (str.charAt(2) == '2' && str.charAt(1) == 'N') {
                    return 23;
                }
                str2 = null;
                i = 0;
                if (str2 != null) {
                }
                return i;
            case 4:
                char cCharAt3 = str.charAt(1);
                if (cCharAt3 == 'N') {
                    str2 = "LN10";
                    i = 22;
                } else if (cCharAt3 == 'c') {
                    str2 = "acos";
                    i = 3;
                } else if (cCharAt3 == 'e') {
                    str2 = "ceil";
                    i = 7;
                } else if (cCharAt3 == 'q') {
                    str2 = "sqrt";
                    i = 18;
                } else if (cCharAt3 == 's') {
                    str2 = "asin";
                    i = 4;
                } else if (cCharAt3 != 't') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "atan";
                    i = 5;
                }
                if (str2 != null) {
                }
                return i;
            case 5:
                char cCharAt4 = str.charAt(0);
                if (cCharAt4 == 'L') {
                    str2 = "LOG2E";
                    i = 24;
                } else if (cCharAt4 == 'S') {
                    str2 = "SQRT2";
                    i = 27;
                } else if (cCharAt4 == 'a') {
                    str2 = "atan2";
                    i = 6;
                } else if (cCharAt4 == 'f') {
                    str2 = "floor";
                    i = 10;
                } else if (cCharAt4 != 'r') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "round";
                    i = 16;
                }
                if (str2 != null) {
                }
                return i;
            case 6:
                char cCharAt5 = str.charAt(0);
                if (cCharAt5 == 'L') {
                    str2 = "LOG10E";
                    i = 25;
                } else if (cCharAt5 == 'r') {
                    str2 = "random";
                    i = 15;
                } else {
                    str2 = null;
                    i = 0;
                }
                if (str2 != null) {
                }
                return i;
            case 7:
                str2 = "SQRT1_2";
                i = 26;
                if (str2 != null) {
                }
                return i;
            case 8:
                str2 = "toSource";
                if (str2 != null) {
                }
                return i;
            default:
                str2 = null;
                i = 0;
                if (str2 != null) {
                }
                return i;
        }
    }
}
