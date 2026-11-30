package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.RegExpProxy;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class RegExpImpl implements RegExpProxy {
    protected String input;
    protected SubString lastMatch;
    protected SubString lastParen;
    protected SubString leftContext;
    protected boolean multiline;
    protected SubString[] parens;
    protected SubString rightContext;

    @Override // org.mozilla.javascript.RegExpProxy
    public boolean isRegExp(Scriptable scriptable) {
        return scriptable instanceof NativeRegExp;
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public Object compileRegExp(Context context, String str, String str2) {
        return NativeRegExp.compileRE(context, str, str2, false);
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public Scriptable wrapRegExp(Context context, Scriptable scriptable, Object obj) {
        return new NativeRegExp(scriptable, (RECompiled) obj);
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public Object action(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr, int i) {
        String string;
        Function function;
        GlobData globData = new GlobData();
        globData.mode = i;
        if (i == 1) {
            globData.optarg = 1;
            return globData.arrayobj == null ? matchOrReplace(context, scriptable, scriptable2, objArr, this, globData, false) : globData.arrayobj;
        }
        if (i != 2) {
            if (i == 3) {
                globData.optarg = 1;
                return matchOrReplace(context, scriptable, scriptable2, objArr, this, globData, false);
            }
            throw Kit.codeBug();
        }
        Object obj = objArr.length < 2 ? Undefined.instance : objArr[1];
        if (obj instanceof Function) {
            function = (Function) obj;
            string = null;
        } else {
            string = ScriptRuntime.toString(obj);
            function = null;
        }
        globData.optarg = 2;
        globData.lambda = function;
        globData.repstr = string;
        globData.dollar = string == null ? -1 : string.indexOf(36);
        globData.charBuf = null;
        globData.leftIndex = 0;
        Object objMatchOrReplace = matchOrReplace(context, scriptable, scriptable2, objArr, this, globData, true);
        if (globData.charBuf == null) {
            if (globData.global || objMatchOrReplace == null || !objMatchOrReplace.equals(Boolean.TRUE)) {
                return globData.str;
            }
            SubString subString = this.leftContext;
            replace_glob(globData, context, scriptable, this, subString.index, subString.length);
        }
        SubString subString2 = this.rightContext;
        globData.charBuf.append((CharSequence) subString2.str, subString2.index, subString2.index + subString2.length);
        return globData.charBuf.toString();
    }

    private static Object matchOrReplace(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr, RegExpImpl regExpImpl, GlobData globData, boolean z) {
        String string;
        NativeRegExp nativeRegExp;
        GlobData globData2;
        GlobData globData3 = globData;
        String string2 = ScriptRuntime.toString(scriptable2);
        globData3.str = string2;
        Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
        if (objArr.length == 0) {
            nativeRegExp = new NativeRegExp(topLevelScope, NativeRegExp.compileRE(context, "", "", false));
        } else {
            Object obj = objArr[0];
            if (obj instanceof NativeRegExp) {
                nativeRegExp = (NativeRegExp) obj;
            } else {
                String string3 = ScriptRuntime.toString(obj);
                if (globData3.optarg < objArr.length) {
                    objArr[0] = string3;
                    string = ScriptRuntime.toString(objArr[globData3.optarg]);
                } else {
                    string = null;
                }
                nativeRegExp = new NativeRegExp(topLevelScope, NativeRegExp.compileRE(context, string3, string, z));
            }
        }
        NativeRegExp nativeRegExp2 = nativeRegExp;
        globData3.global = (nativeRegExp2.getFlags() & 1) != 0;
        Object obj2 = null;
        int[] iArr = {0};
        if (globData3.mode == 3) {
            Object objExecuteRegExp = nativeRegExp2.executeRegExp(context, scriptable, regExpImpl, string2, iArr, 0);
            if (objExecuteRegExp != null && objExecuteRegExp.equals(Boolean.TRUE)) {
                return Integer.valueOf(regExpImpl.leftContext.length);
            }
            return -1;
        }
        if (!globData3.global) {
            return nativeRegExp2.executeRegExp(context, scriptable, regExpImpl, string2, iArr, globData3.mode == 2 ? 0 : 1);
        }
        nativeRegExp2.lastIndex = 0.0d;
        int i = 0;
        while (iArr[0] <= string2.length()) {
            Object objExecuteRegExp2 = nativeRegExp2.executeRegExp(context, scriptable, regExpImpl, string2, iArr, 0);
            NativeRegExp nativeRegExp3 = nativeRegExp2;
            String str = string2;
            int[] iArr2 = iArr;
            if (objExecuteRegExp2 != null && objExecuteRegExp2.equals(Boolean.TRUE)) {
                if (globData3.mode == 1) {
                    match_glob(globData3, context, scriptable, i, regExpImpl);
                    globData2 = globData3;
                } else {
                    if (globData3.mode != 2) {
                        Kit.codeBug();
                    }
                    SubString subString = regExpImpl.lastMatch;
                    int i2 = globData3.leftIndex;
                    int i3 = subString.index - i2;
                    globData3.leftIndex = subString.index + subString.length;
                    globData2 = globData3;
                    replace_glob(globData2, context, scriptable, regExpImpl, i2, i3);
                }
                if (regExpImpl.lastMatch.length == 0) {
                    if (iArr2[0] != str.length()) {
                        iArr2[0] = iArr2[0] + 1;
                    }
                }
                i++;
                globData3 = globData2;
                obj2 = objExecuteRegExp2;
                string2 = str;
                nativeRegExp2 = nativeRegExp3;
                iArr = iArr2;
            }
            return objExecuteRegExp2;
        }
        return obj2;
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public int find_split(Context context, Scriptable scriptable, String str, String str2, Scriptable scriptable2, int[] iArr, int[] iArr2, boolean[] zArr, String[][] strArr) {
        int i;
        int i2 = iArr[0];
        int length = str.length();
        int languageVersion = context.getLanguageVersion();
        NativeRegExp nativeRegExp = (NativeRegExp) scriptable2;
        while (true) {
            int i3 = iArr[0];
            iArr[0] = i2;
            if (nativeRegExp.executeRegExp(context, scriptable, this, str, iArr, 0) != Boolean.TRUE) {
                iArr[0] = i3;
                iArr2[0] = 1;
                zArr[0] = false;
                return length;
            }
            i = iArr[0];
            iArr[0] = i3;
            zArr[0] = true;
            int i4 = this.lastMatch.length;
            iArr2[0] = i4;
            if (i4 != 0 || i != iArr[0]) {
                i -= i4;
                break;
            }
            if (i == length) {
                if (languageVersion != 120) {
                    i = -1;
                    break;
                }
                iArr2[0] = 1;
                break;
            }
            i2 = i + 1;
        }
        SubString[] subStringArr = this.parens;
        int length2 = subStringArr == null ? 0 : subStringArr.length;
        strArr[0] = new String[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            strArr[0][i5] = getParenSubString(i5).toString();
        }
        return i;
    }

    SubString getParenSubString(int i) {
        SubString subString;
        SubString[] subStringArr = this.parens;
        return (subStringArr == null || i >= subStringArr.length || (subString = subStringArr[i]) == null) ? SubString.emptySubString : subString;
    }

    private static void match_glob(GlobData globData, Context context, Scriptable scriptable, int i, RegExpImpl regExpImpl) {
        if (globData.arrayobj == null) {
            globData.arrayobj = context.newArray(scriptable, 0);
        }
        globData.arrayobj.put(i, globData.arrayobj, regExpImpl.lastMatch.toString());
    }

    private static void replace_glob(GlobData globData, Context context, Scriptable scriptable, RegExpImpl regExpImpl, int i, int i2) {
        int length;
        String string;
        int i3;
        if (globData.lambda != null) {
            SubString[] subStringArr = regExpImpl.parens;
            int length2 = subStringArr == null ? 0 : subStringArr.length;
            Object[] objArr = new Object[length2 + 3];
            objArr[0] = regExpImpl.lastMatch.toString();
            for (int i4 = 0; i4 < length2; i4++) {
                SubString subString = subStringArr[i4];
                if (subString != null) {
                    objArr[i4 + 1] = subString.toString();
                } else {
                    objArr[i4 + 1] = Undefined.instance;
                }
            }
            objArr[length2 + 1] = Integer.valueOf(regExpImpl.leftContext.length);
            objArr[length2 + 2] = globData.str;
            if (regExpImpl != ScriptRuntime.getRegExpProxy(context)) {
                Kit.codeBug();
            }
            RegExpImpl regExpImpl2 = new RegExpImpl();
            regExpImpl2.multiline = regExpImpl.multiline;
            regExpImpl2.input = regExpImpl.input;
            ScriptRuntime.setRegExpProxy(context, regExpImpl2);
            try {
                Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
                string = ScriptRuntime.toString(globData.lambda.call(context, topLevelScope, topLevelScope, objArr));
                ScriptRuntime.setRegExpProxy(context, regExpImpl);
                length = string.length();
            } catch (Throwable th) {
                ScriptRuntime.setRegExpProxy(context, regExpImpl);
                throw th;
            }
        } else {
            length = globData.repstr.length();
            if (globData.dollar >= 0) {
                int[] iArr = new int[1];
                int iIndexOf = globData.dollar;
                do {
                    SubString subStringInterpretDollar = interpretDollar(context, regExpImpl, globData.repstr, iIndexOf, iArr);
                    if (subStringInterpretDollar != null) {
                        int i5 = subStringInterpretDollar.length;
                        int i6 = iArr[0];
                        length += i5 - i6;
                        i3 = iIndexOf + i6;
                    } else {
                        i3 = iIndexOf + 1;
                    }
                    iIndexOf = globData.repstr.indexOf(36, i3);
                } while (iIndexOf >= 0);
            }
            string = null;
        }
        int i7 = length + i2 + regExpImpl.rightContext.length;
        StringBuilder sb = globData.charBuf;
        if (sb == null) {
            sb = new StringBuilder(i7);
            globData.charBuf = sb;
        } else {
            sb.ensureCapacity(globData.charBuf.length() + i7);
        }
        sb.append((CharSequence) regExpImpl.leftContext.str, i, i2 + i);
        if (globData.lambda != null) {
            sb.append(string);
        } else {
            do_replace(globData, context, regExpImpl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    private static SubString interpretDollar(Context context, RegExpImpl regExpImpl, String str, int i, int[] iArr) {
        int length;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (str.charAt(i) != '$') {
            Kit.codeBug();
        }
        int languageVersion = context.getLanguageVersion();
        if ((languageVersion != 0 && languageVersion <= 140 && i > 0 && str.charAt(i - 1) == '\\') || (i2 = i + 1) >= (length = str.length())) {
            return null;
        }
        char cCharAt = str.charAt(i2);
        if (NativeRegExp.isDigit(cCharAt)) {
            if (languageVersion != 0 && languageVersion <= 140) {
                if (cCharAt != '0') {
                    i3 = i;
                    i4 = 0;
                    while (true) {
                        i3++;
                        if (i3 >= length) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i3);
                        if (!NativeRegExp.isDigit(cCharAt2) || (i6 = (i4 * 10) + (cCharAt2 - '0')) < i4) {
                            break;
                        }
                        i4 = i6;
                    }
                } else {
                    return null;
                }
            } else {
                SubString[] subStringArr = regExpImpl.parens;
                int length2 = subStringArr == null ? 0 : subStringArr.length;
                int i7 = cCharAt - '0';
                if (i7 > length2) {
                    return null;
                }
                int i8 = i + 2;
                if (i8 < length) {
                    char cCharAt3 = str.charAt(i8);
                    if (!NativeRegExp.isDigit(cCharAt3) || (i5 = (i7 * 10) + (cCharAt3 - '0')) > length2) {
                        i3 = i8;
                        i4 = i7;
                    } else {
                        i3 = i + 3;
                        i4 = i5;
                    }
                } else {
                    i3 = i8;
                    i4 = i7;
                }
                if (i4 == 0) {
                    return null;
                }
            }
            iArr[0] = i3 - i;
            return regExpImpl.getParenSubString(i4 - 1);
        }
        iArr[0] = 2;
        if (cCharAt == '$') {
            return new SubString("$");
        }
        if (cCharAt == '+') {
            return regExpImpl.lastParen;
        }
        if (cCharAt == '`') {
            if (languageVersion == 120) {
                regExpImpl.leftContext.index = 0;
                regExpImpl.leftContext.length = regExpImpl.lastMatch.index;
            }
            return regExpImpl.leftContext;
        }
        if (cCharAt == '&') {
            return regExpImpl.lastMatch;
        }
        if (cCharAt != '\'') {
            return null;
        }
        return regExpImpl.rightContext;
    }

    private static void do_replace(GlobData globData, Context context, RegExpImpl regExpImpl) {
        int i;
        StringBuilder sb = globData.charBuf;
        String str = globData.repstr;
        int iIndexOf = globData.dollar;
        int i2 = 0;
        if (iIndexOf != -1) {
            int[] iArr = new int[1];
            int i3 = 0;
            do {
                sb.append(str.substring(i3, iIndexOf));
                SubString subStringInterpretDollar = interpretDollar(context, regExpImpl, str, iIndexOf, iArr);
                if (subStringInterpretDollar != null) {
                    int i4 = subStringInterpretDollar.length;
                    if (i4 > 0) {
                        sb.append((CharSequence) subStringInterpretDollar.str, subStringInterpretDollar.index, subStringInterpretDollar.index + i4);
                    }
                    int i5 = iArr[0];
                    int i6 = iIndexOf + i5;
                    i = iIndexOf + i5;
                    i3 = i6;
                } else {
                    i3 = iIndexOf;
                    i = iIndexOf + 1;
                }
                iIndexOf = str.indexOf(36, i);
            } while (iIndexOf >= 0);
            i2 = i3;
        }
        int length = str.length();
        if (length > i2) {
            sb.append(str.substring(i2, length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    @Override // org.mozilla.javascript.RegExpProxy
    public Object js_split(Context context, Scriptable scriptable, String str, Object[] objArr) {
        long uint32;
        RegExpProxy regExpProxy;
        Scriptable scriptable2;
        String string;
        int i = 0;
        Scriptable scriptableNewArray = context.newArray(scriptable, 0);
        if (objArr.length < 1) {
            scriptableNewArray.put(0, scriptableNewArray, str);
            return scriptableNewArray;
        }
        boolean z = objArr.length > 1 && objArr[1] != Undefined.instance;
        if (z) {
            uint32 = ScriptRuntime.toUint32(objArr[1]);
            if (uint32 > str.length()) {
                uint32 = str.length() + 1;
            }
        } else {
            uint32 = 0;
        }
        long j = uint32;
        int[] iArr = new int[1];
        if (objArr[0] instanceof Scriptable) {
            regExpProxy = ScriptRuntime.getRegExpProxy(context);
            if (regExpProxy != null) {
                scriptable2 = (Scriptable) objArr[0];
                if (!regExpProxy.isRegExp(scriptable2)) {
                    scriptable2 = null;
                }
            } else {
                scriptable2 = null;
            }
        } else {
            regExpProxy = null;
            scriptable2 = null;
        }
        if (scriptable2 == null) {
            string = ScriptRuntime.toString(objArr[0]);
            iArr[0] = string.length();
        } else {
            string = null;
        }
        int[] iArr2 = {0};
        boolean[] zArr = {false};
        String[][] strArr = {null};
        RegExpProxy regExpProxy2 = regExpProxy;
        int languageVersion = context.getLanguageVersion();
        String str2 = string;
        Context context2 = context;
        Scriptable scriptable3 = scriptable;
        while (true) {
            int iFind_split = find_split(context2, scriptable3, str, str2, languageVersion, regExpProxy2, scriptable2, iArr2, iArr, zArr, strArr);
            if (iFind_split >= 0 && ((!z || i < j) && iFind_split <= str.length())) {
                scriptableNewArray.put(i, scriptableNewArray, str.length() == 0 ? str : str.substring(iArr2[0], iFind_split));
                i++;
                if (scriptable2 != null && zArr[0]) {
                    int length = strArr[0].length;
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = length;
                        int i4 = i2;
                        if (z && i >= j) {
                            break;
                        }
                        scriptableNewArray.put(i, scriptableNewArray, strArr[0][i4]);
                        i++;
                        i2 = i4 + 1;
                        length = i3;
                    }
                    zArr[0] = false;
                }
                int i5 = iFind_split + iArr[0];
                iArr2[0] = i5;
                if (languageVersion < 130 && languageVersion != 0 && !z && i5 == str.length()) {
                    break;
                }
                context2 = context;
                scriptable3 = scriptable;
            } else {
                break;
            }
        }
        return scriptableNewArray;
    }

    private static int find_split(Context context, Scriptable scriptable, String str, String str2, int i, RegExpProxy regExpProxy, Scriptable scriptable2, int[] iArr, int[] iArr2, boolean[] zArr, String[][] strArr) {
        int iIndexOf;
        int i2 = iArr[0];
        int length = str.length();
        if (i == 120 && scriptable2 == null && str2.length() == 1 && str2.charAt(0) == ' ') {
            if (i2 == 0) {
                while (i2 < length && Character.isWhitespace(str.charAt(i2))) {
                    i2++;
                }
                iArr[0] = i2;
            }
            if (i2 == length) {
                return -1;
            }
            while (i2 < length && !Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < length && Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            iArr2[0] = i3 - i2;
            return i2;
        }
        if (i2 > length) {
            return -1;
        }
        if (scriptable2 != null) {
            return regExpProxy.find_split(context, scriptable, str, str2, scriptable2, iArr, iArr2, zArr, strArr);
        }
        if (i != 0 && i < 130 && length == 0) {
            return -1;
        }
        if (str2.length() != 0) {
            int i4 = iArr[0];
            return (i4 < length && (iIndexOf = str.indexOf(str2, i4)) != -1) ? iIndexOf : length;
        }
        if (i != 120) {
            if (i2 == length) {
                return -1;
            }
            return i2 + 1;
        }
        if (i2 != length) {
            return i2 + 1;
        }
        iArr2[0] = 1;
        return i2;
    }
}
