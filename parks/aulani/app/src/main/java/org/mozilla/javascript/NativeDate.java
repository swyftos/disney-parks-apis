package org.mozilla.javascript;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
final class NativeDate extends IdScriptableObject {
    private static final int ConstructorId_UTC = -1;
    private static final int ConstructorId_now = -3;
    private static final int ConstructorId_parse = -2;
    private static final Object DATE_TAG = "Date";
    private static final double HalfTimeDomain = 8.64E15d;
    private static final double HoursPerDay = 24.0d;
    private static final int Id_constructor = 1;
    private static final int Id_getDate = 17;
    private static final int Id_getDay = 19;
    private static final int Id_getFullYear = 13;
    private static final int Id_getHours = 21;
    private static final int Id_getMilliseconds = 27;
    private static final int Id_getMinutes = 23;
    private static final int Id_getMonth = 15;
    private static final int Id_getSeconds = 25;
    private static final int Id_getTime = 11;
    private static final int Id_getTimezoneOffset = 29;
    private static final int Id_getUTCDate = 18;
    private static final int Id_getUTCDay = 20;
    private static final int Id_getUTCFullYear = 14;
    private static final int Id_getUTCHours = 22;
    private static final int Id_getUTCMilliseconds = 28;
    private static final int Id_getUTCMinutes = 24;
    private static final int Id_getUTCMonth = 16;
    private static final int Id_getUTCSeconds = 26;
    private static final int Id_getYear = 12;
    private static final int Id_setDate = 39;
    private static final int Id_setFullYear = 43;
    private static final int Id_setHours = 37;
    private static final int Id_setMilliseconds = 31;
    private static final int Id_setMinutes = 35;
    private static final int Id_setMonth = 41;
    private static final int Id_setSeconds = 33;
    private static final int Id_setTime = 30;
    private static final int Id_setUTCDate = 40;
    private static final int Id_setUTCFullYear = 44;
    private static final int Id_setUTCHours = 38;
    private static final int Id_setUTCMilliseconds = 32;
    private static final int Id_setUTCMinutes = 36;
    private static final int Id_setUTCMonth = 42;
    private static final int Id_setUTCSeconds = 34;
    private static final int Id_setYear = 45;
    private static final int Id_toDateString = 4;
    private static final int Id_toGMTString = 8;
    private static final int Id_toISOString = 46;
    private static final int Id_toJSON = 47;
    private static final int Id_toLocaleDateString = 7;
    private static final int Id_toLocaleString = 5;
    private static final int Id_toLocaleTimeString = 6;
    private static final int Id_toSource = 9;
    private static final int Id_toString = 2;
    private static final int Id_toTimeString = 3;
    private static final int Id_toUTCString = 8;
    private static final int Id_valueOf = 10;
    private static double LocalTZA = 0.0d;
    private static final int MAXARGS = 7;
    private static final int MAX_PROTOTYPE_ID = 47;
    private static final double MinutesPerDay = 1440.0d;
    private static final double MinutesPerHour = 60.0d;
    private static final double SecondsPerDay = 86400.0d;
    private static final double SecondsPerHour = 3600.0d;
    private static final double SecondsPerMinute = 60.0d;
    private static final DateFormat isoFormat;
    private static final String js_NaN_date_str = "Invalid Date";
    private static DateFormat localeDateFormatter = null;
    private static DateFormat localeDateTimeFormatter = null;
    private static DateFormat localeTimeFormatter = null;
    private static final double msPerDay = 8.64E7d;
    private static final double msPerHour = 3600000.0d;
    private static final double msPerMinute = 60000.0d;
    private static final double msPerSecond = 1000.0d;
    static final long serialVersionUID = -8307438915861678966L;
    private static TimeZone thisTimeZone;
    private static DateFormat timeZoneFormatter;
    private double date;

    private static double MakeDate(double d, double d2) {
        return (d * msPerDay) + d2;
    }

    private static double MakeTime(double d, double d2, double d3, double d4) {
        return (((((d * 60.0d) + d2) * 60.0d) + d3) * msPerSecond) + d4;
    }

    private static double TimeWithinDay(double d) {
        double d2 = d % msPerDay;
        return d2 < 0.0d ? d2 + msPerDay : d2;
    }

    private static int msFromTime(double d) {
        double d2 = d % msPerSecond;
        if (d2 < 0.0d) {
            d2 += msPerSecond;
        }
        return (int) d2;
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        isoFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "UTC"));
        simpleDateFormat.setLenient(false);
    }

    static void init(Scriptable scriptable, boolean z) {
        NativeDate nativeDate = new NativeDate();
        nativeDate.date = ScriptRuntime.NaN;
        nativeDate.exportAsJSClass(47, scriptable, z);
    }

    private NativeDate() {
        if (thisTimeZone == null) {
            TimeZone timeZone = TimeZone.getDefault();
            thisTimeZone = timeZone;
            LocalTZA = timeZone.getRawOffset();
        }
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Date";
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public Object getDefaultValue(Class<?> cls) {
        if (cls == null) {
            cls = ScriptRuntime.StringClass;
        }
        return super.getDefaultValue(cls);
    }

    double getJSTimeValue() {
        return this.date;
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    protected void fillConstructorProperties(IdFunctionObject idFunctionObject) {
        Object obj = DATE_TAG;
        addIdFunctionProperty(idFunctionObject, obj, -3, "now", 0);
        addIdFunctionProperty(idFunctionObject, obj, -2, "parse", 1);
        addIdFunctionProperty(idFunctionObject, obj, -1, "UTC", 1);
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
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 2:
                str = "toString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 3:
                str = "toTimeString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 4:
                str = "toDateString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 5:
                str = "toLocaleString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 6:
                str = "toLocaleTimeString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 7:
                str = "toLocaleDateString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 8:
                str = "toUTCString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 9:
                str = "toSource";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 10:
                str = "valueOf";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 11:
                str = "getTime";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 12:
                str = "getYear";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 13:
                str = "getFullYear";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 14:
                str = "getUTCFullYear";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 15:
                str = "getMonth";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 16:
                str = "getUTCMonth";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 17:
                str = "getDate";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 18:
                str = "getUTCDate";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 19:
                str = "getDay";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 20:
                str = "getUTCDay";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 21:
                str = "getHours";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 22:
                str = "getUTCHours";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 23:
                str = "getMinutes";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 24:
                str = "getUTCMinutes";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 25:
                str = "getSeconds";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 26:
                str = "getUTCSeconds";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 27:
                str = "getMilliseconds";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 28:
                str = "getUTCMilliseconds";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 29:
                str = "getTimezoneOffset";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 30:
                str = "setTime";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 31:
                str = "setMilliseconds";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 32:
                str = "setUTCMilliseconds";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 33:
                str = "setSeconds";
                i2 = 2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 34:
                str = "setUTCSeconds";
                i2 = 2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 35:
                str = "setMinutes";
                i2 = 3;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 36:
                str = "setUTCMinutes";
                i2 = 3;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 37:
                str2 = "setHours";
                i2 = 4;
                str = str2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 38:
                str2 = "setUTCHours";
                i2 = 4;
                str = str2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 39:
                str = "setDate";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 40:
                str = "setUTCDate";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 41:
                str = "setMonth";
                i2 = 2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 42:
                str = "setUTCMonth";
                i2 = 2;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 43:
                str = "setFullYear";
                i2 = 3;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 44:
                str = "setUTCFullYear";
                i2 = 3;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 45:
                str = "setYear";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 46:
                str = "toISOString";
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            case 47:
                str = "toJSON";
                i2 = 1;
                initPrototypeMethod(DATE_TAG, i, str, i2);
                return;
            default:
                throw new IllegalArgumentException(String.valueOf(i));
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double dTimeClip;
        if (!idFunctionObject.hasTag(DATE_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        if (iMethodId == -3) {
            return ScriptRuntime.wrapNumber(now());
        }
        if (iMethodId == -2) {
            return ScriptRuntime.wrapNumber(date_parseString(ScriptRuntime.toString(objArr, 0)));
        }
        if (iMethodId == -1) {
            return ScriptRuntime.wrapNumber(jsStaticFunction_UTC(objArr));
        }
        if (iMethodId == 1) {
            if (scriptable2 != null) {
                return date_format(now(), 2);
            }
            return jsConstructor(objArr);
        }
        if (iMethodId == 47) {
            if (scriptable2 instanceof NativeDate) {
                return ((NativeDate) scriptable2).toISOString();
            }
            Scriptable object = ScriptRuntime.toObject(context, scriptable, scriptable2);
            Object primitive = ScriptRuntime.toPrimitive(object, ScriptRuntime.NumberClass);
            if (primitive instanceof Number) {
                double dDoubleValue = ((Number) primitive).doubleValue();
                if (dDoubleValue != dDoubleValue || Double.isInfinite(dDoubleValue)) {
                    return null;
                }
            }
            Object obj = object.get("toISOString", object);
            if (obj == NOT_FOUND) {
                throw ScriptRuntime.typeError2("msg.function.not.found.in", "toISOString", ScriptRuntime.toString(object));
            }
            if (!(obj instanceof Callable)) {
                throw ScriptRuntime.typeError3("msg.isnt.function.in", "toISOString", ScriptRuntime.toString(object), ScriptRuntime.toString(obj));
            }
            Object objCall = ((Callable) obj).call(context, scriptable, object, ScriptRuntime.emptyArgs);
            if (ScriptRuntime.isPrimitive(objCall)) {
                return objCall;
            }
            throw ScriptRuntime.typeError1("msg.toisostring.must.return.primitive", ScriptRuntime.toString(objCall));
        }
        if (!(scriptable2 instanceof NativeDate)) {
            throw incompatibleCallError(idFunctionObject);
        }
        NativeDate nativeDate = (NativeDate) scriptable2;
        double dYearFromTime = nativeDate.date;
        switch (iMethodId) {
            case 2:
            case 3:
            case 4:
                if (dYearFromTime != dYearFromTime) {
                    return js_NaN_date_str;
                }
                return date_format(dYearFromTime, iMethodId);
            case 5:
            case 6:
            case 7:
                if (dYearFromTime != dYearFromTime) {
                    return js_NaN_date_str;
                }
                return toLocale_helper(dYearFromTime, iMethodId);
            case 8:
                if (dYearFromTime != dYearFromTime) {
                    return js_NaN_date_str;
                }
                return js_toUTCString(dYearFromTime);
            case 9:
                return "(new Date(" + ScriptRuntime.toString(dYearFromTime) + "))";
            case 10:
            case 11:
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 12:
            case 13:
            case 14:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId != 14) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = YearFromTime(dYearFromTime);
                    if (iMethodId == 12 && (!context.hasFeature(1) || (1900.0d <= dYearFromTime && dYearFromTime < 2000.0d))) {
                        dYearFromTime -= 1900.0d;
                    }
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 15:
            case 16:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 15) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = MonthFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 17:
            case 18:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 17) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = DateFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 19:
            case 20:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 19) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = WeekDay(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 21:
            case 22:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 21) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = HourFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 23:
            case 24:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 23) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = MinFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 25:
            case 26:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 25) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = SecFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 27:
            case 28:
                if (dYearFromTime == dYearFromTime) {
                    if (iMethodId == 27) {
                        dYearFromTime = LocalTime(dYearFromTime);
                    }
                    dYearFromTime = msFromTime(dYearFromTime);
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 29:
                if (dYearFromTime == dYearFromTime) {
                    dYearFromTime = (dYearFromTime - LocalTime(dYearFromTime)) / msPerMinute;
                }
                return ScriptRuntime.wrapNumber(dYearFromTime);
            case 30:
                double dTimeClip2 = TimeClip(ScriptRuntime.toNumber(objArr, 0));
                nativeDate.date = dTimeClip2;
                return ScriptRuntime.wrapNumber(dTimeClip2);
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
                double dMakeTime = makeTime(dYearFromTime, objArr, iMethodId);
                nativeDate.date = dMakeTime;
                return ScriptRuntime.wrapNumber(dMakeTime);
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
                double dMakeDate = makeDate(dYearFromTime, objArr, iMethodId);
                nativeDate.date = dMakeDate;
                return ScriptRuntime.wrapNumber(dMakeDate);
            case 45:
                double number = ScriptRuntime.toNumber(objArr, 0);
                if (number != number || Double.isInfinite(number)) {
                    dTimeClip = ScriptRuntime.NaN;
                } else {
                    double dLocalTime = dYearFromTime != dYearFromTime ? 0.0d : LocalTime(dYearFromTime);
                    if (number >= 0.0d && number <= 99.0d) {
                        number += 1900.0d;
                    }
                    dTimeClip = TimeClip(internalUTC(MakeDate(MakeDay(number, MonthFromTime(dLocalTime), DateFromTime(dLocalTime)), TimeWithinDay(dLocalTime))));
                }
                nativeDate.date = dTimeClip;
                return ScriptRuntime.wrapNumber(dTimeClip);
            case 46:
                return nativeDate.toISOString();
            default:
                throw new IllegalArgumentException(String.valueOf(iMethodId));
        }
    }

    private String toISOString() {
        String str;
        double d = this.date;
        if (d == d) {
            DateFormat dateFormat = isoFormat;
            synchronized (dateFormat) {
                str = dateFormat.format(new Date((long) this.date));
            }
            return str;
        }
        throw ScriptRuntime.constructError("RangeError", ScriptRuntime.getMessage0("msg.invalid.date"));
    }

    private static double Day(double d) {
        return Math.floor(d / msPerDay);
    }

    private static boolean IsLeapYear(int i) {
        if (i % 4 == 0) {
            return i % 100 != 0 || i % 400 == 0;
        }
        return false;
    }

    private static double DayFromYear(double d) {
        return ((((d - 1970.0d) * 365.0d) + Math.floor((d - 1969.0d) / 4.0d)) - Math.floor((d - 1901.0d) / 100.0d)) + Math.floor((d - 1601.0d) / 400.0d);
    }

    private static double TimeFromYear(double d) {
        return DayFromYear(d) * msPerDay;
    }

    private static int YearFromTime(double d) {
        double d2 = d / msPerDay;
        int iFloor = ((int) Math.floor(d2 / 366.0d)) + 1970;
        int iFloor2 = ((int) Math.floor(d2 / 365.0d)) + 1970;
        if (iFloor2 >= iFloor) {
            iFloor = iFloor2;
            iFloor2 = iFloor;
        }
        while (iFloor > iFloor2) {
            int i = (iFloor + iFloor2) / 2;
            if (TimeFromYear(i) > d) {
                iFloor = i - 1;
            } else {
                iFloor2 = i + 1;
                if (TimeFromYear(iFloor2) > d) {
                    return i;
                }
            }
        }
        return iFloor2;
    }

    private static double DayFromMonth(int i, int i2) {
        int i3;
        int i4;
        int i5 = i * 30;
        if (i >= 7) {
            i4 = i / 2;
        } else {
            if (i >= 2) {
                i4 = (i - 1) / 2;
            } else {
                i3 = i5 + i;
            }
            if (i >= 2 && IsLeapYear(i2)) {
                i3++;
            }
            return i3;
        }
        i3 = i5 + (i4 - 1);
        if (i >= 2) {
            i3++;
        }
        return i3;
    }

    private static int MonthFromTime(double d) {
        int i;
        int iYearFromTime = YearFromTime(d);
        int iDay = (int) (Day(d) - DayFromYear(iYearFromTime));
        int i2 = iDay - 59;
        if (i2 < 0) {
            return i2 < -28 ? 0 : 1;
        }
        if (IsLeapYear(iYearFromTime)) {
            if (i2 == 0) {
                return 1;
            }
            i2 = iDay - 60;
        }
        int i3 = i2 / 30;
        switch (i3) {
            case 0:
                return 2;
            case 1:
                i = 31;
                break;
            case 2:
                i = 61;
                break;
            case 3:
                i = 92;
                break;
            case 4:
                i = 122;
                break;
            case 5:
                i = 153;
                break;
            case 6:
                i = 184;
                break;
            case 7:
                i = 214;
                break;
            case 8:
                i = 245;
                break;
            case 9:
                i = 275;
                break;
            case 10:
                return 11;
            default:
                throw Kit.codeBug();
        }
        return i2 >= i ? i3 + 2 : i3 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    private static int DateFromTime(double d) {
        int i;
        int i2;
        int iYearFromTime = YearFromTime(d);
        int iDay = (int) (Day(d) - DayFromYear(iYearFromTime));
        int i3 = iDay - 59;
        if (i3 < 0) {
            return i3 < -28 ? iDay + 1 : iDay - 30;
        }
        if (IsLeapYear(iYearFromTime)) {
            if (i3 == 0) {
                return 29;
            }
            i3 = iDay - 60;
        }
        int i4 = 30;
        int i5 = 31;
        switch (i3 / 30) {
            case 0:
                return i3 + 1;
            case 1:
                i4 = 31;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 2:
                i5 = 61;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 3:
                i = 92;
                i4 = 31;
                i5 = i;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 4:
                i5 = 122;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 5:
                i = 153;
                i4 = 31;
                i5 = i;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 6:
                i = 184;
                i4 = 31;
                i5 = i;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 7:
                i5 = 214;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 8:
                i = 245;
                i4 = 31;
                i5 = i;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 9:
                i5 = 275;
                i2 = i3 - i5;
                if (i2 < 0) {
                    i2 += i4;
                }
                return i2 + 1;
            case 10:
                return i3 - 274;
            default:
                throw Kit.codeBug();
        }
    }

    private static int WeekDay(double d) {
        double dDay = (Day(d) + 4.0d) % 7.0d;
        if (dDay < 0.0d) {
            dDay += 7.0d;
        }
        return (int) dDay;
    }

    private static double now() {
        return System.currentTimeMillis();
    }

    private static double DaylightSavingTA(double d) {
        if (d < 0.0d) {
            d = MakeDate(MakeDay(EquivalentYear(YearFromTime(d)), MonthFromTime(d), DateFromTime(d)), TimeWithinDay(d));
        }
        if (thisTimeZone.inDaylightTime(new Date((long) d))) {
            return msPerHour;
        }
        return 0.0d;
    }

    private static int EquivalentYear(int i) {
        int iDayFromYear = (((int) DayFromYear(i)) + 4) % 7;
        if (iDayFromYear < 0) {
            iDayFromYear += 7;
        }
        if (IsLeapYear(i)) {
            switch (iDayFromYear) {
                case 0:
                    return 1984;
                case 1:
                    return 1996;
                case 2:
                    return 1980;
                case 3:
                    return 1992;
                case 4:
                    return 1976;
                case 5:
                    return 1988;
                case 6:
                    return 1972;
            }
        }
        switch (iDayFromYear) {
            case 0:
                return 1978;
            case 1:
                return 1973;
            case 2:
                return 1985;
            case 3:
                return 1986;
            case 4:
                return 1981;
            case 5:
                return 1971;
            case 6:
                return 1977;
        }
        throw Kit.codeBug();
    }

    private static double LocalTime(double d) {
        return LocalTZA + d + DaylightSavingTA(d);
    }

    private static double internalUTC(double d) {
        double d2 = LocalTZA;
        return (d - d2) - DaylightSavingTA(d - d2);
    }

    private static int HourFromTime(double d) {
        double dFloor = Math.floor(d / msPerHour) % HoursPerDay;
        if (dFloor < 0.0d) {
            dFloor += HoursPerDay;
        }
        return (int) dFloor;
    }

    private static int MinFromTime(double d) {
        double dFloor = Math.floor(d / msPerMinute) % 60.0d;
        if (dFloor < 0.0d) {
            dFloor += 60.0d;
        }
        return (int) dFloor;
    }

    private static int SecFromTime(double d) {
        double dFloor = Math.floor(d / msPerSecond) % 60.0d;
        if (dFloor < 0.0d) {
            dFloor += 60.0d;
        }
        return (int) dFloor;
    }

    private static double MakeDay(double d, double d2, double d3) {
        double dFloor = d + Math.floor(d2 / 12.0d);
        double d4 = d2 % 12.0d;
        if (d4 < 0.0d) {
            d4 += 12.0d;
        }
        return ((Math.floor(TimeFromYear(dFloor) / msPerDay) + DayFromMonth((int) d4, (int) dFloor)) + d3) - 1.0d;
    }

    private static double TimeClip(double d) {
        if (d != d || d == Double.POSITIVE_INFINITY || d == Double.NEGATIVE_INFINITY || Math.abs(d) > HalfTimeDomain) {
            return ScriptRuntime.NaN;
        }
        if (d > 0.0d) {
            return Math.floor(d + 0.0d);
        }
        return Math.ceil(d + 0.0d);
    }

    private static double date_msecFromDate(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        return MakeDate(MakeDay(d, d2, d3), MakeTime(d4, d5, d6, d7));
    }

    private static double date_msecFromArgs(Object[] objArr) {
        double[] dArr = new double[7];
        for (int i = 0; i < 7; i++) {
            if (i < objArr.length) {
                double number = ScriptRuntime.toNumber(objArr[i]);
                if (number != number || Double.isInfinite(number)) {
                    return ScriptRuntime.NaN;
                }
                dArr[i] = ScriptRuntime.toInteger(objArr[i]);
            } else if (i == 2) {
                dArr[i] = 1.0d;
            } else {
                dArr[i] = 0.0d;
            }
        }
        double d = dArr[0];
        if (d >= 0.0d && d <= 99.0d) {
            dArr[0] = d + 1900.0d;
        }
        return date_msecFromDate(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5], dArr[6]);
    }

    private static double jsStaticFunction_UTC(Object[] objArr) {
        return TimeClip(date_msecFromArgs(objArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0110  */
    /* JADX WARN: Code duplicated, block: B:115:0x0114  */
    /* JADX WARN: Code duplicated, block: B:116:0x0117  */
    /* JADX WARN: Code duplicated, block: B:118:0x011f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0124  */
    /* JADX WARN: Code duplicated, block: B:151:0x0167  */
    /* JADX WARN: Code duplicated, block: B:156:0x0178  */
    /* JADX WARN: Code duplicated, block: B:160:0x0189  */
    /* JADX WARN: Code duplicated, block: B:170:0x019c  */
    /* JADX WARN: Code duplicated, block: B:173:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:175:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:179:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:181:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:182:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:183:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:184:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:185:0x01cd A[PHI: r0
  0x01cd: PHI (r0v21 double) = (r0v18 double), (r0v22 double), (r0v23 double) binds: [B:180:0x01be, B:184:0x01cb, B:182:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:187:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:188:0x01d8 A[PHI: r12 r16
  0x01d8: PHI (r12v5 int) = (r12v1 int), (r12v1 int), (r12v1 int), (r12v1 int), (r12v4 int), (r12v1 int), (r12v1 int) binds: [B:171:0x019f, B:185:0x01cd, B:183:0x01c8, B:181:0x01c1, B:176:0x01a8, B:166:0x0194, B:164:0x0190] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r16v9 double) = (r16v1 double), (r16v7 double), (r16v8 double), (r16v1 double), (r16v1 double), (r16v1 double), (r16v1 double) binds: [B:171:0x019f, B:185:0x01cd, B:183:0x01c8, B:181:0x01c1, B:176:0x01a8, B:166:0x0194, B:164:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:190:0x01de A[LOOP:3: B:152:0x016d->B:190:0x01de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0184 A[SYNTHETIC] */
    private static double date_parseString(String str) {
        char c;
        int i;
        int i2;
        int i3;
        String str2;
        int i4;
        int i5;
        int iIndexOf;
        char c2;
        boolean zRegionMatches;
        String str3;
        int i6;
        int i7;
        double d;
        char c3;
        int i8;
        Date date;
        try {
            if (str.length() == 24) {
                DateFormat dateFormat = isoFormat;
                synchronized (dateFormat) {
                    date = dateFormat.parse(str);
                }
                return date.getTime();
            }
        } catch (ParseException unused) {
        }
        int length = str.length();
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        char c4 = 0;
        int i15 = 0;
        double d2 = -1.0d;
        boolean z = false;
        while (i15 < length) {
            char cCharAt = str.charAt(i15);
            int i16 = i15 + 1;
            if (cCharAt <= ' ' || cCharAt == ',' || cCharAt == '-') {
                i = i9;
                char c5 = c4;
                c = 24;
                if (i16 < length) {
                    char cCharAt2 = str.charAt(i16);
                    if (cCharAt == '-' && '0' <= cCharAt2 && cCharAt2 <= '9') {
                        c4 = cCharAt;
                        i15 = i16;
                        i9 = i;
                    }
                }
                i15 = i16;
                i9 = i;
                c4 = c5;
            } else {
                int i17 = 1;
                if (cCharAt == '(') {
                    i15 = i16;
                    while (i15 < length) {
                        char cCharAt3 = str.charAt(i15);
                        i15++;
                        if (cCharAt3 == '(') {
                            i17++;
                        } else if (cCharAt3 != ')' || (i17 = i17 - 1) > 0) {
                        }
                    }
                } else if ('0' <= cCharAt && cCharAt <= '9') {
                    int i18 = cCharAt - '0';
                    i15 = i16;
                    while (i15 < length) {
                        cCharAt = str.charAt(i15);
                        if ('0' > cCharAt || cCharAt > '9') {
                            if (c4 != '+' || c4 == '-') {
                                c3 = 24;
                                if (i18 < 24) {
                                    i8 = i18 * 60;
                                } else {
                                    i8 = ((i18 / 100) * 60) + (i18 % 100);
                                }
                                if (c4 == '+') {
                                    i8 = -i8;
                                }
                                if (d2 == 0.0d && d2 != -1.0d) {
                                    return ScriptRuntime.NaN;
                                }
                                d2 = i8;
                                z = true;
                            } else {
                                if (i18 >= 70 || (c4 == '/' && i11 >= 0 && i12 >= 0 && i10 < 0)) {
                                    if (i10 >= 0) {
                                        return ScriptRuntime.NaN;
                                    }
                                    if (cCharAt > ' ' && cCharAt != ',' && cCharAt != '/' && i15 < length) {
                                        return ScriptRuntime.NaN;
                                    }
                                    if (i18 < 100) {
                                        i18 += 1900;
                                    }
                                    i10 = i18;
                                } else if (cCharAt == ':') {
                                    if (i9 < 0) {
                                        i9 = i18;
                                    } else {
                                        if (i14 >= 0) {
                                            return ScriptRuntime.NaN;
                                        }
                                        i14 = i18;
                                    }
                                } else if (cCharAt != '/') {
                                    if (i15 < length && cCharAt != ',' && cCharAt > ' ' && cCharAt != '-') {
                                        return ScriptRuntime.NaN;
                                    }
                                    if (z && i18 < 60) {
                                        d2 = d2 < 0.0d ? d2 - ((double) i18) : d2 + ((double) i18);
                                    } else if (i9 >= 0 && i14 < 0) {
                                        i14 = i18;
                                    } else if (i14 < 0 || i13 >= 0) {
                                        if (i12 >= 0) {
                                            return ScriptRuntime.NaN;
                                        }
                                        i12 = i18;
                                    } else {
                                        i13 = i18;
                                    }
                                } else if (i11 < 0) {
                                    i11 = i18 - 1;
                                } else {
                                    if (i12 >= 0) {
                                        return ScriptRuntime.NaN;
                                    }
                                    i12 = i18;
                                }
                                c3 = 24;
                            }
                            c4 = 0;
                        } else {
                            i18 = ((i18 * 10) + cCharAt) - 48;
                            i15++;
                        }
                    }
                    if (c4 != '+') {
                        c3 = 24;
                        if (i18 < 24) {
                            i8 = i18 * 60;
                        } else {
                            i8 = ((i18 / 100) * 60) + (i18 % 100);
                        }
                        if (c4 == '+') {
                            i8 = -i8;
                        }
                        if (d2 == 0.0d) {
                        }
                        d2 = i8;
                        z = true;
                    } else {
                        c3 = 24;
                        if (i18 < 24) {
                            i8 = i18 * 60;
                        } else {
                            i8 = ((i18 / 100) * 60) + (i18 % 100);
                        }
                        if (c4 == '+') {
                            i8 = -i8;
                        }
                        if (d2 == 0.0d) {
                        }
                        d2 = i8;
                        z = true;
                    }
                    c4 = 0;
                } else if (cCharAt == '/' || cCharAt == ':' || cCharAt == '+' || cCharAt == '-') {
                    i = i9;
                    c = 24;
                    c4 = cCharAt;
                    i15 = i16;
                    i9 = i;
                } else {
                    for (int i19 = i16; i19 < length; i19++) {
                        char cCharAt4 = str.charAt(i19);
                        if (('A' > cCharAt4 || cCharAt4 > 'Z') && ('a' > cCharAt4 || cCharAt4 > 'z')) {
                            i2 = i19 - i15;
                            if (i2 < 2) {
                                return ScriptRuntime.NaN;
                            }
                            i3 = i9;
                            str2 = "am;pm;monday;tuesday;wednesday;thursday;friday;saturday;sunday;january;february;march;april;may;june;july;august;september;october;november;december;gmt;ut;utc;est;edt;cst;cdt;mst;mdt;pst;pdt;";
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                iIndexOf = str2.indexOf(59, i4);
                                if (iIndexOf < 0) {
                                    return ScriptRuntime.NaN;
                                }
                                c2 = c4;
                                zRegionMatches = str2.regionMatches(true, i4, str, i15, i2);
                                str3 = str2;
                                i6 = i2;
                                if (zRegionMatches) {
                                    if (i5 < 2) {
                                        if (i3 <= 12 || i3 < 0) {
                                            return ScriptRuntime.NaN;
                                        }
                                        if (i5 == 0) {
                                            if (i3 == 12) {
                                                i9 = 0;
                                            } else {
                                                i9 = i3;
                                            }
                                        } else if (i3 != 12) {
                                            i9 = i3 + 12;
                                        } else {
                                            i9 = i3;
                                        }
                                    } else if (i5 - 2 >= 7) {
                                        i7 = i5 - 9;
                                        if (i7 < 12) {
                                            d = 420.0d;
                                            switch (i5 - 21) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                    i9 = i3;
                                                    d2 = 0.0d;
                                                    break;
                                                case 3:
                                                case 6:
                                                    i9 = i3;
                                                    d2 = 300.0d;
                                                    break;
                                                case 4:
                                                    d = 240.0d;
                                                    d2 = d;
                                                    break;
                                                case 5:
                                                case 8:
                                                    d2 = 360.0d;
                                                    break;
                                                case 7:
                                                case 10:
                                                    d2 = d;
                                                    break;
                                                case 9:
                                                    d = 480.0d;
                                                    d2 = d;
                                                    break;
                                                default:
                                                    Kit.codeBug();
                                                    break;
                                            }
                                        } else {
                                            if (i11 < 0) {
                                                return ScriptRuntime.NaN;
                                            }
                                            i11 = i7;
                                        }
                                        i9 = i3;
                                    } else {
                                        i9 = i3;
                                    }
                                    i15 = i19;
                                    c4 = c2;
                                } else {
                                    i4 = iIndexOf + 1;
                                    i5++;
                                    i2 = i6;
                                    c4 = c2;
                                    str2 = str3;
                                }
                            }
                        }
                    }
                    i2 = i19 - i15;
                    if (i2 < 2) {
                        return ScriptRuntime.NaN;
                    }
                    i3 = i9;
                    str2 = "am;pm;monday;tuesday;wednesday;thursday;friday;saturday;sunday;january;february;march;april;may;june;july;august;september;october;november;december;gmt;ut;utc;est;edt;cst;cdt;mst;mdt;pst;pdt;";
                    i4 = 0;
                    i5 = 0;
                    while (true) {
                        iIndexOf = str2.indexOf(59, i4);
                        if (iIndexOf < 0) {
                            return ScriptRuntime.NaN;
                        }
                        c2 = c4;
                        zRegionMatches = str2.regionMatches(true, i4, str, i15, i2);
                        str3 = str2;
                        i6 = i2;
                        if (zRegionMatches) {
                            if (i5 < 2) {
                                if (i3 <= 12) {
                                }
                                return ScriptRuntime.NaN;
                            }
                            if (i5 - 2 >= 7) {
                                i7 = i5 - 9;
                                if (i7 < 12) {
                                    d = 420.0d;
                                    switch (i5 - 21) {
                                        case 0:
                                        case 1:
                                        case 2:
                                            i9 = i3;
                                            d2 = 0.0d;
                                            break;
                                        case 3:
                                        case 6:
                                            i9 = i3;
                                            d2 = 300.0d;
                                            break;
                                        case 4:
                                            d = 240.0d;
                                            d2 = d;
                                            break;
                                        case 5:
                                        case 8:
                                            d2 = 360.0d;
                                            break;
                                        case 7:
                                        case 10:
                                            d2 = d;
                                            break;
                                        case 9:
                                            d = 480.0d;
                                            d2 = d;
                                            break;
                                        default:
                                            Kit.codeBug();
                                            break;
                                    }
                                } else {
                                    if (i11 < 0) {
                                        return ScriptRuntime.NaN;
                                    }
                                    i11 = i7;
                                }
                                i9 = i3;
                            } else {
                                i9 = i3;
                            }
                            i15 = i19;
                            c4 = c2;
                        } else {
                            i4 = iIndexOf + 1;
                            i5++;
                            i2 = i6;
                            c4 = c2;
                            str2 = str3;
                        }
                    }
                }
            }
        }
        int i20 = i9;
        if (i10 < 0 || i11 < 0 || i12 < 0) {
            return ScriptRuntime.NaN;
        }
        if (i13 < 0) {
            i13 = 0;
        }
        if (i14 < 0) {
            i14 = 0;
        }
        double dDate_msecFromDate = date_msecFromDate(i10, i11, i12, i20 < 0 ? 0 : i20, i14, i13, 0.0d);
        return d2 == -1.0d ? internalUTC(dDate_msecFromDate) : dDate_msecFromDate + (d2 * msPerMinute);
    }

    private static String date_format(double d, int i) {
        StringBuffer stringBuffer = new StringBuffer(60);
        double dLocalTime = LocalTime(d);
        if (i != 3) {
            appendWeekDayName(stringBuffer, WeekDay(dLocalTime));
            stringBuffer.append(' ');
            appendMonthName(stringBuffer, MonthFromTime(dLocalTime));
            stringBuffer.append(' ');
            append0PaddedUint(stringBuffer, DateFromTime(dLocalTime), 2);
            stringBuffer.append(' ');
            int iYearFromTime = YearFromTime(dLocalTime);
            if (iYearFromTime < 0) {
                stringBuffer.append('-');
                iYearFromTime = -iYearFromTime;
            }
            append0PaddedUint(stringBuffer, iYearFromTime, 4);
            if (i != 4) {
                stringBuffer.append(' ');
            }
        }
        if (i != 4) {
            append0PaddedUint(stringBuffer, HourFromTime(dLocalTime), 2);
            stringBuffer.append(':');
            append0PaddedUint(stringBuffer, MinFromTime(dLocalTime), 2);
            stringBuffer.append(':');
            append0PaddedUint(stringBuffer, SecFromTime(dLocalTime), 2);
            int iFloor = (int) Math.floor((LocalTZA + DaylightSavingTA(d)) / msPerMinute);
            int i2 = ((iFloor / 60) * 100) + (iFloor % 60);
            if (i2 > 0) {
                stringBuffer.append(" GMT+");
            } else {
                stringBuffer.append(" GMT-");
                i2 = -i2;
            }
            append0PaddedUint(stringBuffer, i2, 4);
            if (timeZoneFormatter == null) {
                timeZoneFormatter = new SimpleDateFormat("zzz");
            }
            if (d < 0.0d) {
                d = MakeDate(MakeDay(EquivalentYear(YearFromTime(dLocalTime)), MonthFromTime(d), DateFromTime(d)), TimeWithinDay(d));
            }
            stringBuffer.append(" (");
            Date date = new Date((long) d);
            synchronized (timeZoneFormatter) {
                stringBuffer.append(timeZoneFormatter.format(date));
            }
            stringBuffer.append(')');
        }
        return stringBuffer.toString();
    }

    private static Object jsConstructor(Object[] objArr) {
        double number;
        NativeDate nativeDate = new NativeDate();
        if (objArr.length == 0) {
            nativeDate.date = now();
            return nativeDate;
        }
        if (objArr.length == 1) {
            Object defaultValue = objArr[0];
            if (defaultValue instanceof Scriptable) {
                defaultValue = ((Scriptable) defaultValue).getDefaultValue(null);
            }
            if (defaultValue instanceof CharSequence) {
                number = date_parseString(defaultValue.toString());
            } else {
                number = ScriptRuntime.toNumber(defaultValue);
            }
            nativeDate.date = TimeClip(number);
            return nativeDate;
        }
        double dDate_msecFromArgs = date_msecFromArgs(objArr);
        if (!Double.isNaN(dDate_msecFromArgs) && !Double.isInfinite(dDate_msecFromArgs)) {
            dDate_msecFromArgs = TimeClip(internalUTC(dDate_msecFromArgs));
        }
        nativeDate.date = dDate_msecFromArgs;
        return nativeDate;
    }

    private static String toLocale_helper(double d, int i) {
        DateFormat dateFormat;
        String str;
        if (i == 5) {
            if (localeDateTimeFormatter == null) {
                localeDateTimeFormatter = DateFormat.getDateTimeInstance(1, 1);
            }
            dateFormat = localeDateTimeFormatter;
        } else if (i == 6) {
            if (localeTimeFormatter == null) {
                localeTimeFormatter = DateFormat.getTimeInstance(1);
            }
            dateFormat = localeTimeFormatter;
        } else if (i == 7) {
            if (localeDateFormatter == null) {
                localeDateFormatter = DateFormat.getDateInstance(1);
            }
            dateFormat = localeDateFormatter;
        } else {
            throw new AssertionError();
        }
        synchronized (dateFormat) {
            str = dateFormat.format(new Date((long) d));
        }
        return str;
    }

    private static String js_toUTCString(double d) {
        StringBuffer stringBuffer = new StringBuffer(60);
        appendWeekDayName(stringBuffer, WeekDay(d));
        stringBuffer.append(", ");
        append0PaddedUint(stringBuffer, DateFromTime(d), 2);
        stringBuffer.append(' ');
        appendMonthName(stringBuffer, MonthFromTime(d));
        stringBuffer.append(' ');
        int iYearFromTime = YearFromTime(d);
        if (iYearFromTime < 0) {
            stringBuffer.append('-');
            iYearFromTime = -iYearFromTime;
        }
        append0PaddedUint(stringBuffer, iYearFromTime, 4);
        stringBuffer.append(' ');
        append0PaddedUint(stringBuffer, HourFromTime(d), 2);
        stringBuffer.append(':');
        append0PaddedUint(stringBuffer, MinFromTime(d), 2);
        stringBuffer.append(':');
        append0PaddedUint(stringBuffer, SecFromTime(d), 2);
        stringBuffer.append(" GMT");
        return stringBuffer.toString();
    }

    private static void append0PaddedUint(StringBuffer stringBuffer, int i, int i2) {
        int i3;
        if (i < 0) {
            Kit.codeBug();
        }
        int i4 = i2 - 1;
        if (i >= 10) {
            i3 = 1000000000;
            if (i < 1000000000) {
                i3 = 1;
                while (true) {
                    int i5 = i3 * 10;
                    if (i < i5) {
                        break;
                    }
                    i4--;
                    i3 = i5;
                }
            } else {
                i4 = i2 - 10;
            }
        } else {
            i3 = 1;
        }
        while (i4 > 0) {
            stringBuffer.append('0');
            i4--;
        }
        while (i3 != 1) {
            stringBuffer.append((char) ((i / i3) + 48));
            i %= i3;
            i3 /= 10;
        }
        stringBuffer.append((char) (i + 48));
    }

    private static void appendMonthName(StringBuffer stringBuffer, int i) {
        int i2 = i * 3;
        for (int i3 = 0; i3 != 3; i3++) {
            stringBuffer.append("JanFebMarAprMayJunJulAugSepOctNovDec".charAt(i2 + i3));
        }
    }

    private static void appendWeekDayName(StringBuffer stringBuffer, int i) {
        int i2 = i * 3;
        for (int i3 = 0; i3 != 3; i3++) {
            stringBuffer.append("SunMonTueWedThuFriSat".charAt(i2 + i3));
        }
    }

    private static double makeTime(double d, Object[] objArr, int i) {
        boolean z;
        int i2;
        double dHourFromTime;
        double dMinFromTime;
        double dSecFromTime;
        double dMsFromTime;
        Object[] objArrPadArguments = objArr;
        int i3 = 0;
        switch (i) {
            case 31:
                z = true;
                i2 = 1;
                break;
            case 32:
                z = false;
                i2 = 1;
                break;
            case 33:
                z = true;
                i2 = 2;
                break;
            case 34:
                z = false;
                i2 = 2;
                break;
            case 35:
                z = true;
                i2 = 3;
                break;
            case 36:
                z = false;
                i2 = 3;
                break;
            case 37:
                z = true;
                i2 = 4;
                break;
            case 38:
                z = false;
                i2 = 4;
                break;
            default:
                Kit.codeBug();
                i2 = 0;
                z = true;
                break;
        }
        double[] dArr = new double[4];
        if (d != d) {
            return d;
        }
        if (objArrPadArguments.length == 0) {
            objArrPadArguments = ScriptRuntime.padArguments(objArrPadArguments, 1);
        }
        for (int i4 = 0; i4 < objArrPadArguments.length && i4 < i2; i4++) {
            double number = ScriptRuntime.toNumber(objArrPadArguments[i4]);
            dArr[i4] = number;
            if (number != number || Double.isInfinite(number)) {
                return ScriptRuntime.NaN;
            }
            dArr[i4] = ScriptRuntime.toInteger(dArr[i4]);
        }
        double dLocalTime = z ? LocalTime(d) : d;
        int length = objArrPadArguments.length;
        if (i2 >= 4 && length > 0) {
            dHourFromTime = dArr[0];
            i3 = 1;
        } else {
            dHourFromTime = HourFromTime(dLocalTime);
        }
        if (i2 >= 3 && i3 < length) {
            dMinFromTime = dArr[i3];
            i3++;
        } else {
            dMinFromTime = MinFromTime(dLocalTime);
        }
        if (i2 >= 2 && i3 < length) {
            dSecFromTime = dArr[i3];
            i3++;
        } else {
            dSecFromTime = SecFromTime(dLocalTime);
        }
        double d2 = dSecFromTime;
        if (i2 >= 1 && i3 < length) {
            dMsFromTime = dArr[i3];
        } else {
            dMsFromTime = msFromTime(dLocalTime);
        }
        double dMakeDate = MakeDate(Day(dLocalTime), MakeTime(dHourFromTime, dMinFromTime, d2, dMsFromTime));
        if (z) {
            dMakeDate = internalUTC(dMakeDate);
        }
        return TimeClip(dMakeDate);
    }

    private static double makeDate(double d, Object[] objArr, int i) {
        boolean z;
        int i2;
        double dLocalTime;
        double dYearFromTime;
        double dMonthFromTime;
        double dDateFromTime;
        Object[] objArrPadArguments = objArr;
        int i3 = 0;
        switch (i) {
            case 39:
                z = true;
                i2 = 1;
                break;
            case 40:
                z = false;
                i2 = 1;
                break;
            case 41:
                z = true;
                i2 = 2;
                break;
            case 42:
                z = false;
                i2 = 2;
                break;
            case 43:
                z = true;
                i2 = 3;
                break;
            case 44:
                z = false;
                i2 = 3;
                break;
            default:
                Kit.codeBug();
                i2 = 0;
                z = true;
                break;
        }
        double[] dArr = new double[3];
        if (objArrPadArguments.length == 0) {
            objArrPadArguments = ScriptRuntime.padArguments(objArrPadArguments, 1);
        }
        for (int i4 = 0; i4 < objArrPadArguments.length && i4 < i2; i4++) {
            double number = ScriptRuntime.toNumber(objArrPadArguments[i4]);
            dArr[i4] = number;
            if (number != number || Double.isInfinite(number)) {
                return ScriptRuntime.NaN;
            }
            dArr[i4] = ScriptRuntime.toInteger(dArr[i4]);
        }
        if (d != d) {
            if (objArrPadArguments.length < 3) {
                return ScriptRuntime.NaN;
            }
            dLocalTime = 0.0d;
        } else {
            dLocalTime = z ? LocalTime(d) : d;
        }
        int length = objArrPadArguments.length;
        if (i2 >= 3 && length > 0) {
            dYearFromTime = dArr[0];
            i3 = 1;
        } else {
            dYearFromTime = YearFromTime(dLocalTime);
        }
        if (i2 >= 2 && i3 < length) {
            dMonthFromTime = dArr[i3];
            i3++;
        } else {
            dMonthFromTime = MonthFromTime(dLocalTime);
        }
        if (i2 >= 1 && i3 < length) {
            dDateFromTime = dArr[i3];
        } else {
            dDateFromTime = DateFromTime(dLocalTime);
        }
        double dMakeDate = MakeDate(MakeDay(dYearFromTime, dMonthFromTime, dDateFromTime), TimeWithinDay(dLocalTime));
        if (z) {
            dMakeDate = internalUTC(dMakeDate);
        }
        return TimeClip(dMakeDate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:145:0x0217  */
    @Override // org.mozilla.javascript.IdScriptableObject
    protected int findPrototypeId(String str) {
        String str2;
        int i = 2;
        switch (str.length()) {
            case 6:
                char cCharAt = str.charAt(0);
                if (cCharAt == 'g') {
                    str2 = "getDay";
                    i = 19;
                } else if (cCharAt != 't') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "toJSON";
                    i = 47;
                }
                break;
            case 7:
                char cCharAt2 = str.charAt(3);
                if (cCharAt2 == 'D') {
                    char cCharAt3 = str.charAt(0);
                    if (cCharAt3 == 'g') {
                        str2 = "getDate";
                        i = 17;
                    } else if (cCharAt3 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setDate";
                        i = 39;
                    }
                } else if (cCharAt2 == 'T') {
                    char cCharAt4 = str.charAt(0);
                    if (cCharAt4 == 'g') {
                        str2 = "getTime";
                        i = 11;
                    } else if (cCharAt4 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setTime";
                        i = 30;
                    }
                } else if (cCharAt2 == 'Y') {
                    char cCharAt5 = str.charAt(0);
                    if (cCharAt5 == 'g') {
                        str2 = "getYear";
                        i = 12;
                    } else if (cCharAt5 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setYear";
                        i = 45;
                    }
                } else if (cCharAt2 == 'u') {
                    str2 = "valueOf";
                    i = 10;
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 8:
                char cCharAt6 = str.charAt(3);
                if (cCharAt6 == 'H') {
                    char cCharAt7 = str.charAt(0);
                    if (cCharAt7 == 'g') {
                        str2 = "getHours";
                        i = 21;
                    } else if (cCharAt7 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setHours";
                        i = 37;
                    }
                } else if (cCharAt6 == 'M') {
                    char cCharAt8 = str.charAt(0);
                    if (cCharAt8 == 'g') {
                        str2 = "getMonth";
                        i = 15;
                    } else if (cCharAt8 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setMonth";
                        i = 41;
                    }
                } else if (cCharAt6 == 'o') {
                    str2 = "toSource";
                    i = 9;
                } else if (cCharAt6 == 't') {
                    str2 = "toString";
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 9:
                str2 = "getUTCDay";
                i = 20;
                break;
            case 10:
                char cCharAt9 = str.charAt(3);
                if (cCharAt9 == 'M') {
                    char cCharAt10 = str.charAt(0);
                    if (cCharAt10 == 'g') {
                        str2 = "getMinutes";
                        i = 23;
                    } else if (cCharAt10 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setMinutes";
                        i = 35;
                    }
                } else if (cCharAt9 == 'S') {
                    char cCharAt11 = str.charAt(0);
                    if (cCharAt11 == 'g') {
                        str2 = "getSeconds";
                        i = 25;
                    } else if (cCharAt11 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setSeconds";
                        i = 33;
                    }
                } else if (cCharAt9 == 'U') {
                    char cCharAt12 = str.charAt(0);
                    if (cCharAt12 == 'g') {
                        str2 = "getUTCDate";
                        i = 18;
                    } else if (cCharAt12 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setUTCDate";
                        i = 40;
                    }
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 11:
                char cCharAt13 = str.charAt(3);
                if (cCharAt13 == 'F') {
                    char cCharAt14 = str.charAt(0);
                    if (cCharAt14 == 'g') {
                        str2 = "getFullYear";
                        i = 13;
                    } else if (cCharAt14 != 's') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setFullYear";
                        i = 43;
                    }
                } else {
                    if (cCharAt13 != 'M') {
                        if (cCharAt13 != 's') {
                            switch (cCharAt13) {
                                case 'S':
                                    str2 = "toISOString";
                                    i = 46;
                                    break;
                                case 'T':
                                    str2 = "toUTCString";
                                    break;
                                case 'U':
                                    char cCharAt15 = str.charAt(0);
                                    if (cCharAt15 == 'g') {
                                        char cCharAt16 = str.charAt(9);
                                        if (cCharAt16 == 'r') {
                                            str2 = "getUTCHours";
                                            i = 22;
                                        } else if (cCharAt16 == 't') {
                                            str2 = "getUTCMonth";
                                            i = 16;
                                        }
                                        break;
                                    } else if (cCharAt15 == 's') {
                                        char cCharAt17 = str.charAt(9);
                                        if (cCharAt17 == 'r') {
                                            str2 = "setUTCHours";
                                            i = 38;
                                        } else if (cCharAt17 == 't') {
                                            str2 = "setUTCMonth";
                                            i = 42;
                                        }
                                        break;
                                    }
                                default:
                                    str2 = null;
                                    i = 0;
                                    break;
                            }
                        } else {
                            str2 = "constructor";
                            i = 1;
                            break;
                        }
                    } else {
                        str2 = "toGMTString";
                    }
                    i = 8;
                }
                break;
            case 12:
                char cCharAt18 = str.charAt(2);
                if (cCharAt18 == 'D') {
                    str2 = "toDateString";
                    i = 4;
                } else if (cCharAt18 != 'T') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "toTimeString";
                    i = 3;
                }
                break;
            case 13:
                char cCharAt19 = str.charAt(0);
                if (cCharAt19 == 'g') {
                    char cCharAt20 = str.charAt(6);
                    if (cCharAt20 == 'M') {
                        str2 = "getUTCMinutes";
                        i = 24;
                    } else if (cCharAt20 != 'S') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "getUTCSeconds";
                        i = 26;
                    }
                } else if (cCharAt19 == 's') {
                    char cCharAt21 = str.charAt(6);
                    if (cCharAt21 == 'M') {
                        str2 = "setUTCMinutes";
                        i = 36;
                    } else if (cCharAt21 != 'S') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "setUTCSeconds";
                        i = 34;
                    }
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
            case 14:
                char cCharAt22 = str.charAt(0);
                if (cCharAt22 == 'g') {
                    str2 = "getUTCFullYear";
                    i = 14;
                } else if (cCharAt22 == 's') {
                    str2 = "setUTCFullYear";
                    i = 44;
                } else if (cCharAt22 != 't') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "toLocaleString";
                    i = 5;
                }
                break;
            case 15:
                char cCharAt23 = str.charAt(0);
                if (cCharAt23 == 'g') {
                    str2 = "getMilliseconds";
                    i = 27;
                } else if (cCharAt23 != 's') {
                    str2 = null;
                    i = 0;
                } else {
                    str2 = "setMilliseconds";
                    i = 31;
                }
                break;
            case 16:
            default:
                str2 = null;
                i = 0;
                break;
            case 17:
                str2 = "getTimezoneOffset";
                i = 29;
                break;
            case 18:
                char cCharAt24 = str.charAt(0);
                if (cCharAt24 == 'g') {
                    str2 = "getUTCMilliseconds";
                    i = 28;
                } else if (cCharAt24 == 's') {
                    str2 = "setUTCMilliseconds";
                    i = 32;
                } else if (cCharAt24 == 't') {
                    char cCharAt25 = str.charAt(8);
                    if (cCharAt25 == 'D') {
                        str2 = "toLocaleDateString";
                        i = 7;
                    } else if (cCharAt25 != 'T') {
                        str2 = null;
                        i = 0;
                    } else {
                        str2 = "toLocaleTimeString";
                        i = 6;
                    }
                } else {
                    str2 = null;
                    i = 0;
                }
                break;
        }
        if (str2 == null || str2 == str || str2.equals(str)) {
            return i;
        }
        return 0;
    }
}
