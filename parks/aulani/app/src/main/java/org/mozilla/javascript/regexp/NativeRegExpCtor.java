package org.mozilla.javascript.regexp;

import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.Undefined;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class NativeRegExpCtor extends BaseFunction {
    private static final int DOLLAR_ID_BASE = 12;
    private static final int Id_AMPERSAND = 6;
    private static final int Id_BACK_QUOTE = 10;
    private static final int Id_DOLLAR_1 = 13;
    private static final int Id_DOLLAR_2 = 14;
    private static final int Id_DOLLAR_3 = 15;
    private static final int Id_DOLLAR_4 = 16;
    private static final int Id_DOLLAR_5 = 17;
    private static final int Id_DOLLAR_6 = 18;
    private static final int Id_DOLLAR_7 = 19;
    private static final int Id_DOLLAR_8 = 20;
    private static final int Id_DOLLAR_9 = 21;
    private static final int Id_PLUS = 8;
    private static final int Id_QUOTE = 12;
    private static final int Id_STAR = 2;
    private static final int Id_UNDERSCORE = 4;
    private static final int Id_input = 3;
    private static final int Id_lastMatch = 5;
    private static final int Id_lastParen = 7;
    private static final int Id_leftContext = 9;
    private static final int Id_multiline = 1;
    private static final int Id_rightContext = 11;
    private static final int MAX_INSTANCE_ID = 21;
    static final long serialVersionUID = -5733330028285400526L;

    NativeRegExpCtor() {
    }

    @Override // org.mozilla.javascript.BaseFunction
    public String getFunctionName() {
        return "RegExp";
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.Function, org.mozilla.javascript.Callable
    public Object call(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (objArr.length > 0 && (objArr[0] instanceof NativeRegExp) && (objArr.length == 1 || objArr[1] == Undefined.instance)) {
            return objArr[0];
        }
        return construct(context, scriptable, objArr);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.Function
    public Scriptable construct(Context context, Scriptable scriptable, Object[] objArr) {
        NativeRegExp nativeRegExp = new NativeRegExp();
        nativeRegExp.compile(context, scriptable, objArr);
        ScriptRuntime.setBuiltinProtoAndParent(nativeRegExp, scriptable, TopLevel.Builtins.RegExp);
        return nativeRegExp;
    }

    private static RegExpImpl getImpl() {
        return (RegExpImpl) ScriptRuntime.getRegExpProxy(Context.getCurrentContext());
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    protected int getMaxInstanceId() {
        return super.getMaxInstanceId() + 21;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ea, code lost:
    
        if (r11.charAt(0) == '$') goto L88;
     */
    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int findInstanceIdInfo(String str) {
        String str2;
        int length = str.length();
        int i = 12;
        if (length == 2) {
            char cCharAt = str.charAt(1);
            if (cCharAt != '&') {
                if (cCharAt != '\'') {
                    if (cCharAt != '*') {
                        if (cCharAt != '+') {
                            if (cCharAt != '_') {
                                if (cCharAt != '`') {
                                    switch (cCharAt) {
                                        case '1':
                                            if (str.charAt(0) == '$') {
                                                i = 13;
                                            }
                                            break;
                                        case '2':
                                            if (str.charAt(0) == '$') {
                                                i = 14;
                                            }
                                            break;
                                        case '3':
                                            if (str.charAt(0) == '$') {
                                                i = 15;
                                            }
                                            break;
                                        case '4':
                                            if (str.charAt(0) == '$') {
                                                i = 16;
                                            }
                                            break;
                                        case '5':
                                            if (str.charAt(0) == '$') {
                                                i = 17;
                                            }
                                            break;
                                        case '6':
                                            if (str.charAt(0) == '$') {
                                                i = 18;
                                            }
                                            break;
                                        case '7':
                                            if (str.charAt(0) == '$') {
                                                i = 19;
                                            }
                                            break;
                                        case '8':
                                            if (str.charAt(0) == '$') {
                                                i = 20;
                                            }
                                            break;
                                        case '9':
                                            if (str.charAt(0) == '$') {
                                                i = 21;
                                            }
                                            break;
                                    }
                                } else if (str.charAt(0) == '$') {
                                    i = 10;
                                }
                            } else if (str.charAt(0) == '$') {
                                i = 4;
                            }
                        } else if (str.charAt(0) == '$') {
                            i = 8;
                        }
                    } else if (str.charAt(0) == '$') {
                        i = 2;
                    }
                }
            } else if (str.charAt(0) == '$') {
                i = 6;
            }
            if (i == 0) {
                return super.findInstanceIdInfo(str);
            }
            return instanceIdInfo((i != 1 || i == 2 || i == 3 || i == 4) ? 4 : 5, super.getMaxInstanceId() + i);
        }
        if (length == 5) {
            str2 = "input";
            i = 3;
        } else if (length == 9) {
            char cCharAt2 = str.charAt(4);
            if (cCharAt2 == 'M') {
                str2 = "lastMatch";
                i = 5;
            } else if (cCharAt2 == 'P') {
                str2 = "lastParen";
                i = 7;
            } else if (cCharAt2 == 'i') {
                str2 = "multiline";
                i = 1;
            }
        } else if (length == 11) {
            str2 = "leftContext";
            i = 9;
        } else if (length == 12) {
            str2 = "rightContext";
            i = 11;
        }
        if (str2 != null && str2 != str && !str2.equals(str)) {
            i = 0;
        }
        if (i == 0) {
            return super.findInstanceIdInfo(str);
        }
        return instanceIdInfo((i != 1 || i == 2 || i == 3 || i == 4) ? 4 : 5, super.getMaxInstanceId() + i);
        str2 = null;
        i = 0;
        if (str2 != null) {
            i = 0;
        }
        if (i == 0) {
            return super.findInstanceIdInfo(str);
        }
        return instanceIdInfo((i != 1 || i == 2 || i == 3 || i == 4) ? 4 : 5, super.getMaxInstanceId() + i);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    protected String getInstanceIdName(int i) {
        int maxInstanceId = i - super.getMaxInstanceId();
        if (1 <= maxInstanceId && maxInstanceId <= 21) {
            switch (maxInstanceId) {
                case 1:
                    return "multiline";
                case 2:
                    return "$*";
                case 3:
                    return "input";
                case 4:
                    return "$_";
                case 5:
                    return "lastMatch";
                case 6:
                    return "$&";
                case 7:
                    return "lastParen";
                case 8:
                    return "$+";
                case 9:
                    return "leftContext";
                case 10:
                    return "$`";
                case 11:
                    return "rightContext";
                case 12:
                    return "$'";
                default:
                    return new String(new char[]{'$', (char) (maxInstanceId + 36)});
            }
        }
        return super.getInstanceIdName(i);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    protected Object getInstanceIdValue(int i) {
        Object parenSubString;
        int maxInstanceId = i - super.getMaxInstanceId();
        if (1 <= maxInstanceId && maxInstanceId <= 21) {
            RegExpImpl impl = getImpl();
            switch (maxInstanceId) {
                case 1:
                case 2:
                    return ScriptRuntime.wrapBoolean(impl.multiline);
                case 3:
                case 4:
                    parenSubString = impl.input;
                    break;
                case 5:
                case 6:
                    parenSubString = impl.lastMatch;
                    break;
                case 7:
                case 8:
                    parenSubString = impl.lastParen;
                    break;
                case 9:
                case 10:
                    parenSubString = impl.leftContext;
                    break;
                case 11:
                case 12:
                    parenSubString = impl.rightContext;
                    break;
                default:
                    parenSubString = impl.getParenSubString(maxInstanceId - 13);
                    break;
            }
            return parenSubString == null ? "" : parenSubString.toString();
        }
        return super.getInstanceIdValue(i);
    }

    @Override // org.mozilla.javascript.BaseFunction, org.mozilla.javascript.IdScriptableObject
    protected void setInstanceIdValue(int i, Object obj) {
        int maxInstanceId = i - super.getMaxInstanceId();
        switch (maxInstanceId) {
            case 1:
            case 2:
                getImpl().multiline = ScriptRuntime.toBoolean(obj);
                break;
            case 3:
            case 4:
                getImpl().input = ScriptRuntime.toString(obj);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                break;
            default:
                int i2 = maxInstanceId - 13;
                if (i2 < 0 || i2 > 8) {
                    super.setInstanceIdValue(i, obj);
                }
                break;
        }
    }
}
