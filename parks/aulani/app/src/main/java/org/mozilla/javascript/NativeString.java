package org.mozilla.javascript;

import java.text.Collator;
import kotlin.text.Typography;
import org.apache.tika.metadata.Font;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
final class NativeString extends IdScriptableObject {
    private static final int ConstructorId_charAt = -5;
    private static final int ConstructorId_charCodeAt = -6;
    private static final int ConstructorId_concat = -14;
    private static final int ConstructorId_equalsIgnoreCase = -30;
    private static final int ConstructorId_fromCharCode = -1;
    private static final int ConstructorId_indexOf = -7;
    private static final int ConstructorId_lastIndexOf = -8;
    private static final int ConstructorId_localeCompare = -34;
    private static final int ConstructorId_match = -31;
    private static final int ConstructorId_replace = -33;
    private static final int ConstructorId_search = -32;
    private static final int ConstructorId_slice = -15;
    private static final int ConstructorId_split = -9;
    private static final int ConstructorId_substr = -13;
    private static final int ConstructorId_substring = -10;
    private static final int ConstructorId_toLocaleLowerCase = -35;
    private static final int ConstructorId_toLowerCase = -11;
    private static final int ConstructorId_toUpperCase = -12;
    private static final int Id_anchor = 28;
    private static final int Id_big = 21;
    private static final int Id_blink = 22;
    private static final int Id_bold = 16;
    private static final int Id_charAt = 5;
    private static final int Id_charCodeAt = 6;
    private static final int Id_concat = 14;
    private static final int Id_constructor = 1;
    private static final int Id_equals = 29;
    private static final int Id_equalsIgnoreCase = 30;
    private static final int Id_fixed = 18;
    private static final int Id_fontcolor = 26;
    private static final int Id_fontsize = 25;
    private static final int Id_indexOf = 7;
    private static final int Id_italics = 17;
    private static final int Id_lastIndexOf = 8;
    private static final int Id_length = 1;
    private static final int Id_link = 27;
    private static final int Id_localeCompare = 34;
    private static final int Id_match = 31;
    private static final int Id_replace = 33;
    private static final int Id_search = 32;
    private static final int Id_slice = 15;
    private static final int Id_small = 20;
    private static final int Id_split = 9;
    private static final int Id_strike = 19;
    private static final int Id_sub = 24;
    private static final int Id_substr = 13;
    private static final int Id_substring = 10;
    private static final int Id_sup = 23;
    private static final int Id_toLocaleLowerCase = 35;
    private static final int Id_toLocaleUpperCase = 36;
    private static final int Id_toLowerCase = 11;
    private static final int Id_toSource = 3;
    private static final int Id_toString = 2;
    private static final int Id_toUpperCase = 12;
    private static final int Id_trim = 37;
    private static final int Id_valueOf = 4;
    private static final int MAX_INSTANCE_ID = 1;
    private static final int MAX_PROTOTYPE_ID = 37;
    private static final Object STRING_TAG = "String";
    static final long serialVersionUID = 920268368584188687L;
    private CharSequence string;

    @Override // org.mozilla.javascript.IdScriptableObject
    protected int getMaxInstanceId() {
        return 1;
    }

    static void init(Scriptable scriptable, boolean z) {
        new NativeString("").exportAsJSClass(37, scriptable, z);
    }

    NativeString(CharSequence charSequence) {
        this.string = charSequence;
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "String";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected int findInstanceIdInfo(String str) {
        if (str.equals("length")) {
            return instanceIdInfo(7, 1);
        }
        return super.findInstanceIdInfo(str);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected String getInstanceIdName(int i) {
        if (i == 1) {
            return "length";
        }
        return super.getInstanceIdName(i);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected Object getInstanceIdValue(int i) {
        if (i == 1) {
            return ScriptRuntime.wrapInt(this.string.length());
        }
        return super.getInstanceIdValue(i);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void fillConstructorProperties(IdFunctionObject idFunctionObject) {
        Object obj = STRING_TAG;
        addIdFunctionProperty(idFunctionObject, obj, -1, "fromCharCode", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_charAt, "charAt", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_charCodeAt, "charCodeAt", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_indexOf, "indexOf", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_lastIndexOf, "lastIndexOf", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_split, "split", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_substring, "substring", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_toLowerCase, "toLowerCase", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_toUpperCase, "toUpperCase", 1);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_substr, "substr", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_concat, "concat", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_slice, "slice", 3);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_equalsIgnoreCase, "equalsIgnoreCase", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_match, "match", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_search, "search", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_replace, "replace", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_localeCompare, "localeCompare", 2);
        addIdFunctionProperty(idFunctionObject, obj, ConstructorId_toLocaleLowerCase, "toLocaleLowerCase", 1);
        super.fillConstructorProperties(idFunctionObject);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void initPrototypeId(int i) {
        String str;
        String str2;
        int i2 = 0;
        switch (i) {
            case 1:
                str = "constructor";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 2:
                str = "toString";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 3:
                str = "toSource";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 4:
                str = "valueOf";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 5:
                str = "charAt";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 6:
                str = "charCodeAt";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 7:
                str = "indexOf";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 8:
                str = "lastIndexOf";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 9:
                str2 = "split";
                i2 = 2;
                str = str2;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 10:
                str2 = "substring";
                i2 = 2;
                str = str2;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 11:
                str = "toLowerCase";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 12:
                str = "toUpperCase";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 13:
                str2 = "substr";
                i2 = 2;
                str = str2;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 14:
                str = "concat";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 15:
                str2 = "slice";
                i2 = 2;
                str = str2;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 16:
                str = "bold";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 17:
                str = "italics";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 18:
                str = "fixed";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 19:
                str = "strike";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 20:
                str = "small";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 21:
                str = "big";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 22:
                str = "blink";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 23:
                str = "sup";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 24:
                str = "sub";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 25:
                str = "fontsize";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 26:
                str = "fontcolor";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 27:
                str = "link";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 28:
                str = "anchor";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 29:
                str = "equals";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 30:
                str = "equalsIgnoreCase";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 31:
                str = "match";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 32:
                str = "search";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 33:
                str = "replace";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 34:
                str = "localeCompare";
                i2 = 1;
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 35:
                str = "toLocaleLowerCase";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 36:
                str = "toLocaleUpperCase";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            case 37:
                str = "trim";
                initPrototypeMethod(STRING_TAG, i, str, i2);
                return;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x0011 for B:10:0x001b already processed. Defaulting to fallback option. */
    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        Scriptable object;
        Object[] objArr2;
        if (!idFunctionObject.hasTag(STRING_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        while (true) {
            int i = 0;
            int i2 = 1;
            if (iMethodId != -1) {
                switch (iMethodId) {
                    case ConstructorId_toLocaleLowerCase /* -35 */:
                    case ConstructorId_localeCompare /* -34 */:
                    case ConstructorId_replace /* -33 */:
                    case ConstructorId_search /* -32 */:
                    case ConstructorId_match /* -31 */:
                    case ConstructorId_equalsIgnoreCase /* -30 */:
                        break;
                    default:
                        switch (iMethodId) {
                            case ConstructorId_slice /* -15 */:
                            case ConstructorId_concat /* -14 */:
                            case ConstructorId_substr /* -13 */:
                            case ConstructorId_toUpperCase /* -12 */:
                            case ConstructorId_toLowerCase /* -11 */:
                            case ConstructorId_substring /* -10 */:
                            case ConstructorId_split /* -9 */:
                            case ConstructorId_lastIndexOf /* -8 */:
                            case ConstructorId_indexOf /* -7 */:
                            case ConstructorId_charCodeAt /* -6 */:
                            case ConstructorId_charAt /* -5 */:
                                break;
                            default:
                                switch (iMethodId) {
                                    case 1:
                                        Scriptable scriptable3 = scriptable2;
                                        Object[] objArr3 = objArr;
                                        CharSequence charSequence = objArr3.length >= 1 ? ScriptRuntime.toCharSequence(objArr3[0]) : "";
                                        if (scriptable3 == null) {
                                            return new NativeString(charSequence);
                                        }
                                        return charSequence instanceof String ? charSequence : charSequence.toString();
                                    case 2:
                                    case 4:
                                        CharSequence charSequence2 = realThis(scriptable2, idFunctionObject).string;
                                        return charSequence2 instanceof String ? charSequence2 : charSequence2.toString();
                                    case 3:
                                        return "(new String(\"" + ScriptRuntime.escapeString(realThis(scriptable2, idFunctionObject).string.toString()) + "\"))";
                                    case 5:
                                    case 6:
                                        CharSequence charSequence3 = ScriptRuntime.toCharSequence(scriptable2);
                                        double integer = ScriptRuntime.toInteger(objArr, 0);
                                        if (integer < 0.0d || integer >= charSequence3.length()) {
                                            if (iMethodId == 5) {
                                                return "";
                                            }
                                            return ScriptRuntime.NaNobj;
                                        }
                                        char cCharAt = charSequence3.charAt((int) integer);
                                        if (iMethodId == 5) {
                                            return String.valueOf(cCharAt);
                                        }
                                        return ScriptRuntime.wrapInt(cCharAt);
                                    case 7:
                                        return ScriptRuntime.wrapInt(js_indexOf(ScriptRuntime.toString(scriptable2), objArr));
                                    case 8:
                                        return ScriptRuntime.wrapInt(js_lastIndexOf(ScriptRuntime.toString(scriptable2), objArr));
                                    case 9:
                                        return ScriptRuntime.checkRegExpProxy(context).js_split(context, scriptable, ScriptRuntime.toString(scriptable2), objArr);
                                    case 10:
                                        return js_substring(context, ScriptRuntime.toCharSequence(scriptable2), objArr);
                                    case 11:
                                        return ScriptRuntime.toString(scriptable2).toLowerCase(ScriptRuntime.ROOT_LOCALE);
                                    case 12:
                                        return ScriptRuntime.toString(scriptable2).toUpperCase(ScriptRuntime.ROOT_LOCALE);
                                    case 13:
                                        return js_substr(ScriptRuntime.toCharSequence(scriptable2), objArr);
                                    case 14:
                                        return js_concat(ScriptRuntime.toString(scriptable2), objArr);
                                    case 15:
                                        return js_slice(ScriptRuntime.toCharSequence(scriptable2), objArr);
                                    case 16:
                                        return tagify(scriptable2, "b", null, null);
                                    case 17:
                                        return tagify(scriptable2, "i", null, null);
                                    case 18:
                                        return tagify(scriptable2, "tt", null, null);
                                    case 19:
                                        return tagify(scriptable2, "strike", null, null);
                                    case 20:
                                        return tagify(scriptable2, "small", null, null);
                                    case 21:
                                        return tagify(scriptable2, "big", null, null);
                                    case 22:
                                        return tagify(scriptable2, "blink", null, null);
                                    case 23:
                                        return tagify(scriptable2, "sup", null, null);
                                    case 24:
                                        return tagify(scriptable2, "sub", null, null);
                                    case 25:
                                        return tagify(scriptable2, Font.PREFIX_FONT_META, "size", objArr);
                                    case 26:
                                        return tagify(scriptable2, Font.PREFIX_FONT_META, "color", objArr);
                                    case 27:
                                        return tagify(scriptable2, "a", "href", objArr);
                                    case 28:
                                        return tagify(scriptable2, "a", "name", objArr);
                                    case 29:
                                    case 30:
                                        String string = ScriptRuntime.toString(scriptable2);
                                        String string2 = ScriptRuntime.toString(objArr, 0);
                                        return ScriptRuntime.wrapBoolean(iMethodId == 29 ? string.equals(string2) : string.equalsIgnoreCase(string2));
                                    case 31:
                                    case 32:
                                    case 33:
                                        if (iMethodId != 31) {
                                            i2 = iMethodId == 32 ? 3 : 2;
                                        }
                                        return ScriptRuntime.checkRegExpProxy(context).action(context, scriptable, scriptable2, objArr, i2);
                                    case 34:
                                        Collator collator = Collator.getInstance(context.getLocale());
                                        collator.setStrength(3);
                                        collator.setDecomposition(1);
                                        return ScriptRuntime.wrapNumber(collator.compare(ScriptRuntime.toString(scriptable2), ScriptRuntime.toString(objArr, 0)));
                                    case 35:
                                        return ScriptRuntime.toString(scriptable2).toLowerCase(context.getLocale());
                                    case 36:
                                        return ScriptRuntime.toString(scriptable2).toUpperCase(context.getLocale());
                                    case 37:
                                        String string3 = ScriptRuntime.toString(scriptable2);
                                        char[] charArray = string3.toCharArray();
                                        while (i < charArray.length && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray[i])) {
                                            i++;
                                        }
                                        int length = charArray.length;
                                        while (length > i && ScriptRuntime.isJSWhitespaceOrLineTerminator(charArray[length - 1])) {
                                            length--;
                                        }
                                        return string3.substring(i, length);
                                    default:
                                        throw new IllegalArgumentException(String.valueOf(iMethodId));
                                }
                        }
                        break;
                }
                Object[] objArr4 = objArr;
                Scriptable scriptable4 = scriptable;
                Scriptable scriptable5 = scriptable2;
                if (objArr4.length > 0) {
                    object = ScriptRuntime.toObject(scriptable4, ScriptRuntime.toCharSequence(objArr4[0]));
                    int length2 = objArr4.length - 1;
                    objArr2 = new Object[length2];
                    while (i < length2) {
                        int i3 = i + 1;
                        objArr2[i] = objArr4[i3];
                        i = i3;
                    }
                } else {
                    object = ScriptRuntime.toObject(scriptable4, ScriptRuntime.toCharSequence(scriptable5));
                    objArr2 = objArr4;
                }
                scriptable2 = object;
                iMethodId = -iMethodId;
                scriptable = scriptable4;
                objArr = objArr2;
            } else {
                Object[] objArr5 = objArr;
                int length3 = objArr5.length;
                if (length3 < 1) {
                    return "";
                }
                StringBuffer stringBuffer = new StringBuffer(length3);
                while (i != length3) {
                    stringBuffer.append(ScriptRuntime.toUint16(objArr5[i]));
                    i++;
                }
                return stringBuffer.toString();
            }
        }
    }

    private static NativeString realThis(Scriptable scriptable, IdFunctionObject idFunctionObject) {
        if (!(scriptable instanceof NativeString)) {
            throw incompatibleCallError(idFunctionObject);
        }
        return (NativeString) scriptable;
    }

    private static String tagify(Object obj, String str, String str2, Object[] objArr) {
        String string = ScriptRuntime.toString(obj);
        StringBuffer stringBuffer = new StringBuffer("<");
        stringBuffer.append(str);
        if (str2 != null) {
            stringBuffer.append(' ');
            stringBuffer.append(str2);
            stringBuffer.append("=\"");
            stringBuffer.append(ScriptRuntime.toString(objArr, 0));
            stringBuffer.append(Typography.quote);
        }
        stringBuffer.append(Typography.greater);
        stringBuffer.append(string);
        stringBuffer.append("</");
        stringBuffer.append(str);
        stringBuffer.append(Typography.greater);
        return stringBuffer.toString();
    }

    public CharSequence toCharSequence() {
        return this.string;
    }

    public String toString() {
        CharSequence charSequence = this.string;
        return charSequence instanceof String ? (String) charSequence : charSequence.toString();
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public Object get(int i, Scriptable scriptable) {
        if (i >= 0 && i < this.string.length()) {
            return String.valueOf(this.string.charAt(i));
        }
        return super.get(i, scriptable);
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public void put(int i, Scriptable scriptable, Object obj) {
        if (i < 0 || i >= this.string.length()) {
            super.put(i, scriptable, obj);
        }
    }

    private static int js_indexOf(String str, Object[] objArr) {
        String string = ScriptRuntime.toString(objArr, 0);
        double integer = ScriptRuntime.toInteger(objArr, 1);
        if (integer > str.length()) {
            return -1;
        }
        if (integer < 0.0d) {
            integer = 0.0d;
        }
        return str.indexOf(string, (int) integer);
    }

    private static int js_lastIndexOf(String str, Object[] objArr) {
        String string = ScriptRuntime.toString(objArr, 0);
        double number = ScriptRuntime.toNumber(objArr, 1);
        if (number != number || number > str.length()) {
            number = str.length();
        } else if (number < 0.0d) {
            number = 0.0d;
        }
        return str.lastIndexOf(string, (int) number);
    }

    private static CharSequence js_substring(Context context, CharSequence charSequence, Object[] objArr) {
        int length = charSequence.length();
        double integer = ScriptRuntime.toInteger(objArr, 0);
        double d = 0.0d;
        if (integer < 0.0d) {
            integer = 0.0d;
        } else {
            double d2 = length;
            if (integer > d2) {
                integer = d2;
            }
        }
        if (objArr.length <= 1 || objArr[1] == Undefined.instance) {
            d = length;
        } else {
            double integer2 = ScriptRuntime.toInteger(objArr[1]);
            if (integer2 >= 0.0d) {
                d = length;
                if (integer2 <= d) {
                    d = integer2;
                }
            }
            if (d < integer) {
                if (context.getLanguageVersion() != 120) {
                    double d3 = d;
                    d = integer;
                    integer = d3;
                } else {
                    d = integer;
                }
            }
        }
        return charSequence.subSequence((int) integer, (int) d);
    }

    int getLength() {
        return this.string.length();
    }

    private static CharSequence js_substr(CharSequence charSequence, Object[] objArr) {
        double d;
        if (objArr.length < 1) {
            return charSequence;
        }
        double integer = ScriptRuntime.toInteger(objArr[0]);
        int length = charSequence.length();
        if (integer < 0.0d) {
            integer += (double) length;
            if (integer < 0.0d) {
                integer = 0.0d;
            }
        } else {
            double d2 = length;
            if (integer > d2) {
                integer = d2;
            }
        }
        if (objArr.length == 1) {
            d = length;
        } else {
            double integer2 = ScriptRuntime.toInteger(objArr[1]);
            double d3 = (integer2 >= 0.0d ? integer2 : 0.0d) + integer;
            d = length;
            if (d3 <= d) {
                d = d3;
            }
        }
        return charSequence.subSequence((int) integer, (int) d);
    }

    private static String js_concat(String str, Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return str;
        }
        if (length == 1) {
            return str.concat(ScriptRuntime.toString(objArr[0]));
        }
        int length2 = str.length();
        String[] strArr = new String[length];
        for (int i = 0; i != length; i++) {
            String string = ScriptRuntime.toString(objArr[i]);
            strArr[i] = string;
            length2 += string.length();
        }
        StringBuffer stringBuffer = new StringBuffer(length2);
        stringBuffer.append(str);
        for (int i2 = 0; i2 != length; i2++) {
            stringBuffer.append(strArr[i2]);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f A[PHI: r5
  0x003f: PHI (r5v4 double) = (r5v3 double), (r5v5 double) binds: [B:21:0x003c, B:18:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    private static CharSequence js_slice(CharSequence charSequence, Object[] objArr) {
        double d;
        if (objArr.length == 0) {
            return charSequence;
        }
        double integer = ScriptRuntime.toInteger(objArr[0]);
        int length = charSequence.length();
        double d2 = 0.0d;
        if (integer < 0.0d) {
            integer += (double) length;
            if (integer < 0.0d) {
                integer = 0.0d;
            }
        } else {
            double d3 = length;
            if (integer > d3) {
                integer = d3;
            }
        }
        if (objArr.length == 1) {
            d = length;
        } else {
            double integer2 = ScriptRuntime.toInteger(objArr[1]);
            if (integer2 < 0.0d) {
                integer2 += (double) length;
                if (integer2 >= 0.0d) {
                    d2 = integer2;
                }
            } else {
                d2 = length;
                if (integer2 <= d2) {
                    d2 = integer2;
                }
            }
            d = d2 < integer ? integer : d2;
        }
        return charSequence.subSequence((int) integer, (int) d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x0198  */
    /* JADX WARN: Code duplicated, block: B:111:0x019c A[ADDED_TO_REGION] */
    @Override // org.mozilla.javascript.IdScriptableObject
    protected int findPrototypeId(String str) {
        String str2;
        int i = 8;
        switch (str.length()) {
            case 3:
                char cCharAt = str.charAt(2);
                if (cCharAt == 'b') {
                    if (str.charAt(0) == 's' && str.charAt(1) == 'u') {
                        return 24;
                    }
                } else if (cCharAt == 'g') {
                    if (str.charAt(0) == 'b' && str.charAt(1) == 'i') {
                        return 21;
                    }
                } else if (cCharAt == 'p' && str.charAt(0) == 's' && str.charAt(1) == 'u') {
                    return 23;
                }
                str2 = null;
                i = 0;
                if (str2 != null || str2 == str || str2.equals(str)) {
                    return i;
                }
                return 0;
            case 4:
                char cCharAt2 = str.charAt(0);
                if (cCharAt2 == 'b') {
                    str2 = "bold";
                    i = 16;
                } else if (cCharAt2 == 'l') {
                    str2 = "link";
                    i = 27;
                } else if (cCharAt2 == 't') {
                    str2 = "trim";
                    i = 37;
                } else {
                    str2 = null;
                    i = 0;
                }
                if (str2 != null) {
                }
                return i;
            case 5:
                char cCharAt3 = str.charAt(4);
                if (cCharAt3 == 'd') {
                    str2 = "fixed";
                    i = 18;
                } else if (cCharAt3 == 'e') {
                    str2 = "slice";
                    i = 15;
                } else if (cCharAt3 == 'h') {
                    str2 = "match";
                    i = 31;
                } else if (cCharAt3 == 't') {
                    str2 = "split";
                    i = 9;
                } else if (cCharAt3 == 'k') {
                    str2 = "blink";
                    i = 22;
                } else if (cCharAt3 != 'l') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "small";
                    i = 20;
                }
                if (str2 != null) {
                }
                return i;
            case 6:
                char cCharAt4 = str.charAt(1);
                if (cCharAt4 == 'e') {
                    str2 = "search";
                    i = 32;
                } else if (cCharAt4 == 'h') {
                    str2 = "charAt";
                    i = 5;
                } else if (cCharAt4 == 'q') {
                    str2 = "equals";
                    i = 29;
                } else if (cCharAt4 == 'n') {
                    str2 = "anchor";
                    i = 28;
                } else if (cCharAt4 == 'o') {
                    str2 = "concat";
                    i = 14;
                } else if (cCharAt4 == 't') {
                    str2 = "strike";
                    i = 19;
                } else if (cCharAt4 != 'u') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "substr";
                    i = 13;
                }
                if (str2 != null) {
                }
                return i;
            case 7:
                char cCharAt5 = str.charAt(1);
                if (cCharAt5 == 'a') {
                    str2 = "valueOf";
                    i = 4;
                } else if (cCharAt5 == 'e') {
                    str2 = "replace";
                    i = 33;
                } else if (cCharAt5 == 'n') {
                    str2 = "indexOf";
                    i = 7;
                } else if (cCharAt5 != 't') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "italics";
                    i = 17;
                }
                if (str2 != null) {
                }
                return i;
            case 8:
                char cCharAt6 = str.charAt(4);
                if (cCharAt6 == 'r') {
                    str2 = "toString";
                    i = 2;
                } else if (cCharAt6 == 's') {
                    str2 = "fontsize";
                    i = 25;
                } else if (cCharAt6 == 'u') {
                    str2 = "toSource";
                    i = 3;
                } else {
                    str2 = null;
                    i = 0;
                }
                if (str2 != null) {
                }
                return i;
            case 9:
                char cCharAt7 = str.charAt(0);
                if (cCharAt7 == 'f') {
                    str2 = "fontcolor";
                    i = 26;
                } else if (cCharAt7 == 's') {
                    str2 = "substring";
                    i = 10;
                } else {
                    str2 = null;
                    i = 0;
                }
                if (str2 != null) {
                }
                return i;
            case 10:
                str2 = "charCodeAt";
                i = 6;
                if (str2 != null) {
                }
                return i;
            case 11:
                char cCharAt8 = str.charAt(2);
                if (cCharAt8 == 'L') {
                    str2 = "toLowerCase";
                    i = 11;
                } else if (cCharAt8 == 'U') {
                    str2 = "toUpperCase";
                    i = 12;
                } else if (cCharAt8 == 'n') {
                    str2 = "constructor";
                    i = 1;
                } else if (cCharAt8 != 's') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "lastIndexOf";
                }
                if (str2 != null) {
                }
                return i;
            case 12:
            case 14:
            case 15:
            default:
                str2 = null;
                i = 0;
                if (str2 != null) {
                }
                return i;
            case 13:
                str2 = "localeCompare";
                i = 34;
                if (str2 != null) {
                }
                return i;
            case 16:
                str2 = "equalsIgnoreCase";
                i = 30;
                if (str2 != null) {
                }
                return i;
            case 17:
                char cCharAt9 = str.charAt(8);
                if (cCharAt9 == 'L') {
                    str2 = "toLocaleLowerCase";
                    i = 35;
                } else if (cCharAt9 == 'U') {
                    str2 = "toLocaleUpperCase";
                    i = 36;
                } else {
                    str2 = null;
                    i = 0;
                }
                if (str2 != null) {
                }
                return i;
        }
    }
}
