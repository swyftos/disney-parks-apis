package com.venuenext.vncoredata.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Debug;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Base64InputStream;
import android.util.Base64OutputStream;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.content.b;
import com.venuenext.vncoredata.data.http.Http;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Utils {

    public static class Compare {
        public static int compare(int i, int i2) {
            if (i2 == i) {
                return 0;
            }
            return i > i2 ? 1 : -1;
        }

        public static int compare(boolean z, boolean z2) {
            if (z2 == z) {
                return 0;
            }
            return z ? 1 : -1;
        }

        public static int compare(String str, String str2) {
            if (str != null && str2 != null) {
                return str.compareTo(str2);
            }
            if (str == null) {
                return str2 == null ? 0 : -1;
            }
            return str2 == null ? 1 : 0;
        }

        public static int compare(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
            int iCompare = 0;
            if (arrayList == null || arrayList2 == null) {
                if (arrayList == null) {
                    return arrayList2 == null ? 0 : -1;
                }
                return arrayList2 == null ? 1 : 0;
            }
            Iterator<String> it = arrayList.iterator();
            Iterator<String> it2 = arrayList2.iterator();
            while (iCompare == 0 && it.hasNext() && it2.hasNext()) {
                iCompare = compare(it.next(), it2.next());
            }
            return iCompare == 0 ? compare(it.hasNext(), it2.hasNext()) : iCompare;
        }
    }

    public static class Constants {
        public static final String SESSION_ID_KEY = "session_id";
    }

    public static class Crypto {
        public static String toBase64String(Serializable serializable) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new Base64OutputStream(byteArrayOutputStream, 3));
                objectOutputStream.writeObject(serializable);
                objectOutputStream.close();
                return byteArrayOutputStream.toString(com.wdpr.ee.ra.rahybrid.util.Constants.UTF_8);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }

        public static Object toObject(String str) {
            try {
                return new ObjectInputStream(new Base64InputStream(new ByteArrayInputStream(str.getBytes()), 3)).readObject();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    public static class DateTime {
        public static final String DATE_FORMAT = "M.d.yy";
        public static final String DATE_FORMAT_2 = "yyyy-MM-dd";
        public static final String DATE_FORMAT_3 = "MM/dd/yy";
        public static final String DATE_FORMAT_4 = "MMMM dd, yyyy";
        public static final String DATE_FORMAT_5 = "MMMM dd, yyyy h:mm a";
        public static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
        public static final String ISO_8601_DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
        public static final String TIME_FORMAT = "hh:mm a";

        public static Date addMillisToDate(Date date, int i) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(14, i);
            return calendar.getTime();
        }

        public static int compare(Date date, Date date2) {
            if (date == null) {
                return date2 != null ? -1 : 0;
            }
            if (date2 != null) {
                return date.compareTo(date2);
            }
            return 1;
        }

        public static Date getCurrentDateFromTime(String str) {
            int hoursFromTime = getHoursFromTime(str);
            int minutesFromTime = getMinutesFromTime(str);
            Calendar calendar = Calendar.getInstance();
            if (hoursFromTime >= 0 && hoursFromTime <= 24) {
                calendar.set(11, hoursFromTime);
            }
            if (minutesFromTime >= 0 && minutesFromTime <= 59) {
                calendar.set(12, minutesFromTime);
                calendar.set(13, 0);
                calendar.set(14, 0);
            }
            return calendar.getTime();
        }

        public static String getFormatedDate(Date date, String str) {
            return getFormatedDate(date, str, null);
        }

        public static String getFormatedTime(Date date) {
            return getFormatedDate(date, TIME_FORMAT);
        }

        public static int getHoursFromTime(String str) {
            String[] timeValues = getTimeValues(str);
            if (timeValues.length != 2) {
                return -1;
            }
            try {
                return Integer.parseInt(timeValues[0]);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return -1;
            }
        }

        public static int getMinutesFromTime(String str) {
            String[] timeValues = getTimeValues(str);
            if (timeValues != null && timeValues.length == 2) {
                try {
                    return Integer.parseInt(timeValues[1]);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
            return -1;
        }

        public static long getTimeFromString(String str) {
            if (str == null) {
                return 0L;
            }
            int i = 0;
            try {
                String[] strArrSplit = str.split(":| ");
                if (strArrSplit.length > 1 && strArrSplit.length <= 3) {
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    if (strArrSplit.length == 3 && Pattern.compile(Pattern.quote(strArrSplit[2]), 2).matcher("PM").find() && i2 != 12) {
                        i2 += 12;
                    }
                    i = ((i2 * 60) + i3) * 60000;
                }
            } catch (Exception unused) {
            }
            return i;
        }

        public static String[] getTimeValues(String str) {
            if (Str.isEmpty(str)) {
                return null;
            }
            return str.split(":");
        }

        public static String getWalkMins(long j) {
            int iCeil = (int) Math.ceil(j / 60000.0d);
            if (iCeil <= 60 && iCeil != 0) {
                return String.format("%d", Integer.valueOf(Math.max(iCeil, 1)));
            }
            return null;
        }

        public static boolean isDateBetween(Date date, Date date2, Date date3) {
            if (date != null && date2 != null && date3 != null) {
                boolean zAfter = date.after(date2);
                boolean zBefore = date.before(date3);
                if (zAfter && zBefore) {
                    return true;
                }
            }
            return false;
        }

        public static boolean isDateBetweenIncluding(Date date, Date date2, Date date3) {
            return isDateBetween(date, date2, date3) || isEqual(date, date2) || isEqual(date, date3);
        }

        public static boolean isEqual(Date date, Date date2) {
            if (date == null || date2 == null || !date.equals(date2)) {
                return date == null && date2 == null;
            }
            return true;
        }

        public static boolean isFutureDate(Date date) {
            return date != null && compare(date, new Date()) > 0;
        }

        public static boolean isInSameWeekOfSameYear(Date date, Date date2) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-ww");
            return simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
        }

        public static boolean isSameDay(Date date, Date date2) {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar.setTime(date);
            calendar2.setTime(date2);
            return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
        }

        public static boolean isWithinLastHour(Date date, Date date2) {
            return ((int) (date2.getTime() - date.getTime())) / 3600000 == 0;
        }

        public static Date midnightDate() {
            return midnightDate(new Date());
        }

        public static Date parseDate(String str, String str2) {
            try {
                return new SimpleDateFormat(str2).parse(str);
            } catch (Exception unused) {
                return null;
            }
        }

        public static String getFormatedDate(Date date, String str, String str2) {
            if (date == null || Str.isEmpty(str)) {
                return null;
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
                if (str2 != null) {
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str2));
                }
                return simpleDateFormat.format(date);
            } catch (Exception e) {
                e.printStackTrace();
                return Str.EMPTY_STRING;
            }
        }

        public static String getFormatedTime(Date date, String str) {
            return getFormatedDate(date, str);
        }

        public static Date midnightDate(Date date) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(date);
            return new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5)).getTime();
        }

        public static Date parseDate(String str, String str2, String str3) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str3));
            try {
                return simpleDateFormat.parse(str);
            } catch (Exception unused) {
                return null;
            }
        }

        public static String getFormatedDate(Date date) {
            return getFormatedDate(date, DATE_FORMAT);
        }
    }

    public static class DebugInfo {
        public static void logHeap(String str) {
            Double dValueOf = Double.valueOf(Debug.getNativeHeapAllocatedSize() / 1048576.0d);
            Double dValueOf2 = Double.valueOf(Debug.getNativeHeapSize() / 1048576.0d);
            Double dValueOf3 = Double.valueOf(Debug.getNativeHeapFreeSize() / 1048576.0d);
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.setMaximumFractionDigits(2);
            decimalFormat.setMinimumFractionDigits(2);
            VenueNextLog.d(str, "debug. =================================");
            VenueNextLog.d(str, "debug.heap native: allocated " + decimalFormat.format(dValueOf) + "MB of " + decimalFormat.format(dValueOf2) + "MB (" + decimalFormat.format(dValueOf3) + "MB free)");
            VenueNextLog.d(str, "debug.memory: allocated: " + decimalFormat.format(Double.valueOf((double) Runtime.getRuntime().totalMemory())) + "Bytes of " + decimalFormat.format(Double.valueOf((double) (Runtime.getRuntime().maxMemory() / 1048576))) + "MB (" + decimalFormat.format(Double.valueOf((double) (Runtime.getRuntime().freeMemory() / 1048576))) + "MB free without expanding Dalvik heap)");
        }
    }

    public static class File {
        public static void create(Context context, String str, String str2) {
            java.io.File file = new java.io.File(context.getExternalFilesDir(null), str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                bufferedWriter.append((CharSequence) str2);
                bufferedWriter.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static class GameClock {
        public static int calcGameTime(int i, int i2) {
            if (i <= 0 || i2 < 0) {
                return -1;
            }
            return ((i - 1) * 900) + (900 - i2);
        }

        @SuppressLint({"SimpleDateFormat"})
        public static int parseTime(String str) {
            try {
                Date date = new SimpleDateFormat("mm:ss").parse(str);
                return (date.getMinutes() * 60) + date.getSeconds();
            } catch (Exception unused) {
                return -1;
            }
        }

        public static int calcGameTime(int i, String str) {
            return calcGameTime(i, parseTime(str));
        }
    }

    public static class Geometry {

        public static class Size {
            public int m_Height;
            public int m_Width;

            public Size() {
                this.m_Height = 0;
                this.m_Width = 0;
            }

            public int getHeight() {
                return this.m_Height;
            }

            public int getWidth() {
                return this.m_Width;
            }

            public void setHeight(int i) {
                this.m_Height = i;
            }

            public void setWidth(int i) {
                this.m_Width = i;
            }

            public Size(int i, int i2) {
                this.m_Width = i;
                this.m_Height = i2;
            }

            public Size(Size size) {
                this.m_Width = size.getWidth();
                this.m_Height = size.getHeight();
            }
        }

        public static Size scaleToFit(Size size, Size size2) {
            return scaleToFit(size.getWidth(), size.getHeight(), size2.getWidth(), size2.getHeight());
        }

        public static Size shrinkToFit(Size size, Size size2) {
            return shrinkToFit(size.getHeight(), size.getHeight(), size2.getHeight(), size2.getHeight());
        }

        public static Size scaleToFit(int i, int i2, int i3, int i4) {
            double d = i3 > 0 ? ((double) i) / ((double) i3) : 0.0d;
            double d2 = i4 > 0 ? ((double) i2) / ((double) i4) : 0.0d;
            if (d < d2) {
                if (i2 > 0) {
                    i3 = (int) Math.ceil(((double) (i * i4)) / ((double) i2));
                }
            } else if (d2 < d && i > 0) {
                i4 = (int) Math.ceil(((double) (i2 * i3)) / ((double) i));
            }
            return new Size(i3, i4);
        }

        public static Size shrinkToFit(int i, int i2, int i3, int i4) {
            return (i3 < i || i4 < i2) ? scaleToFit(i, i2, i3, i4) : new Size(i, i2);
        }
    }

    public static class Int {
        public static int valueOf(Object obj) {
            return valueOf(obj, 0);
        }

        public static int valueOf(Object obj, int i) {
            return (obj == null || !(obj instanceof Integer)) ? i : ((Integer) obj).intValue();
        }
    }

    public static class JSON {
        public static JSONObject buildQueryListContent(List<Map<String, Object>> list, int i) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("size", String.valueOf(i));
                        jSONObject3.put("list", list);
                        jSONArray.put(jSONObject3);
                        jSONObject2.put("section", jSONArray);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    return jSONObject;
                }
            }
            jSONObject.put("content", jSONObject2);
            return jSONObject;
        }

        public static List<Map<String, Object>> convertToList(JSONArray jSONArray) {
            return convertToList(false, null, jSONArray);
        }

        public static Map<String, Object> convertToMap(boolean z, String str, JSONObject jSONObject) {
            HashMap nonJsonValue;
            HashMap map = new HashMap();
            if (jSONObject != null) {
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        if (!TextUtils.isEmpty(str)) {
                            next = str + "." + next;
                        }
                        if (z && (obj instanceof JSONObject) && (nonJsonValue = getNonJsonValue(map, next, obj)) != null) {
                            map.putAll(nonJsonValue);
                        }
                        map.put(next, obj);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return map;
                }
            }
            return map;
        }

        public static JSONArray createJSONArray(String str) {
            if (str == null) {
                return null;
            }
            try {
                return new JSONArray(str);
            } catch (JSONException unused) {
                return null;
            }
        }

        public static JSONObject createJSONObject(String str) {
            if (str == null) {
                return null;
            }
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
                return null;
            }
        }

        public static JSONObject deepCopy(JSONObject jSONObject) {
            String[] strArr;
            String string;
            if (jSONObject != null && jSONObject.length() != 0) {
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames != null) {
                    int length = jSONArrayNames.length();
                    strArr = new String[length];
                    for (int i = 0; i < length; i++) {
                        try {
                            string = jSONArrayNames.getString(i);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            string = null;
                        }
                        strArr[i] = string;
                    }
                } else {
                    strArr = null;
                }
                try {
                    return new JSONObject(jSONObject, strArr);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            return null;
        }

        public static String[] getErrorCategories(JSONObject jSONObject) {
            ArrayList<String> arrayListOptStringList;
            if (jSONObject == null || (arrayListOptStringList = optStringList(jSONObject, "error_categories", null)) == null) {
                return null;
            }
            return (String[]) arrayListOptStringList.toArray(new String[0]);
        }

        public static String getErrorCategory(JSONObject jSONObject) {
            String[] errorCategories = getErrorCategories(jSONObject);
            if (errorCategories == null || errorCategories.length <= 0) {
                return null;
            }
            return errorCategories[0];
        }

        public static String getErrorMessage(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optString("error_message", null);
        }

        private static JSONObject getErrorsFromResponse(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optJSONObject("errors");
        }

        private static HashMap getNonJsonValue(HashMap map, String str, Object obj) {
            if (map == null) {
                map = new HashMap();
            }
            if (!(obj instanceof JSONObject)) {
                map.put(str, obj);
                return map;
            }
            JSONObject jSONObject = (JSONObject) obj;
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map = getNonJsonValue(map, str + "." + next, jSONObject.get(next));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return map;
        }

        public static Object getValueFrom(Object obj, String str) {
            Object objOpt = null;
            if (obj != null && !Str.isEmpty(str)) {
                String strSubstring = str.contains(".") ? str.substring(0, str.indexOf(".")) : str;
                String strSubstring2 = str.contains(".") ? str.substring(str.indexOf(".") + 1, str.length()) : null;
                if (obj instanceof JSONObject) {
                    objOpt = ((JSONObject) obj).opt(strSubstring);
                } else if (obj instanceof Map) {
                    objOpt = ((Map) obj).get(strSubstring);
                }
                if (Str.isNotEmpty(strSubstring2)) {
                    return getValueFrom(objOpt, strSubstring2);
                }
            }
            return objOpt;
        }

        private static boolean isHexString(String str) {
            if (str == null) {
                return true;
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (Character.digit(str.charAt(i), 16) < 0) {
                    return false;
                }
            }
            return true;
        }

        public static Object isJSONValid(String str) {
            try {
                try {
                    return new JSONObject(str);
                } catch (JSONException unused) {
                    return new JSONArray(str);
                }
            } catch (JSONException unused2) {
                return null;
            }
        }

        public static boolean isNotJsonFriendly(double d) {
            return Double.isNaN(d) || Double.isInfinite(d);
        }

        public static boolean isStringEqual(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject == null && jSONObject2 == null) {
                return true;
            }
            if (jSONObject == null && jSONObject2 != null) {
                return false;
            }
            if (jSONObject == null || jSONObject2 != null) {
                return toString(jSONObject).equals(toString(jSONObject2));
            }
            return false;
        }

        public static boolean isStringNotEqual(JSONObject jSONObject, JSONObject jSONObject2) {
            return !isStringEqual(jSONObject, jSONObject2);
        }

        public static Object loadFromAssets(Context context, String str) {
            Object objConvertToJSON = null;
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                objConvertToJSON = Stream.convertToJSON(inputStreamOpen);
                inputStreamOpen.close();
                return objConvertToJSON;
            } catch (Exception unused) {
                return objConvertToJSON;
            }
        }

        public static Object loadFromResource(Context context, int i) {
            Object objConvertToJSON = null;
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
                objConvertToJSON = Stream.convertToJSON(inputStreamOpenRawResource);
                inputStreamOpenRawResource.close();
                return objConvertToJSON;
            } catch (Exception unused) {
                return objConvertToJSON;
            }
        }

        public static JSONObject merge(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject == null) {
                return shallowCopy(jSONObject2);
            }
            JSONObject jSONObjectShallowCopy = shallowCopy(jSONObject);
            if (jSONObject2 != null) {
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject2.opt(next);
                        boolean zHas = jSONObjectShallowCopy.has(next);
                        Object objOpt2 = jSONObjectShallowCopy.opt(next);
                        if (zHas && objOpt2.getClass().equals(objOpt.getClass()) && (objOpt2 instanceof JSONObject)) {
                            objOpt = merge((JSONObject) objOpt2, (JSONObject) objOpt);
                        }
                        jSONObjectShallowCopy.put(next, objOpt);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return jSONObjectShallowCopy;
        }

        public static Object opt(JSONObject jSONObject, String str, Object obj) {
            return (jSONObject == null || jSONObject.isNull(str)) ? obj : jSONObject.opt(str);
        }

        public static boolean optBoolean(JSONObject jSONObject, String str, boolean z) {
            return jSONObject.optBoolean(str, z);
        }

        public static double optDouble(JSONObject jSONObject, String str, double d) {
            return jSONObject.optDouble(str, d);
        }

        public static float optFloat(JSONObject jSONObject, String str, float f) {
            try {
                return (float) jSONObject.optDouble(str, f);
            } catch (Exception unused) {
                return f;
            }
        }

        public static int optHexColor(JSONObject jSONObject, String str, int i) {
            String strOptString = optString(jSONObject, str, null);
            if (strOptString != null) {
                try {
                    return Color.parseColor(new String("#").concat(strOptString));
                } catch (Exception unused) {
                }
            }
            return i;
        }

        public static int optHtmlColor(JSONObject jSONObject, String str, int i) {
            String strOptString = optString(jSONObject, str, null);
            if (isHexString(strOptString)) {
                strOptString = Str.isNotEmpty(strOptString) ? new String("#").concat(strOptString) : new String("#");
            }
            if (strOptString != null) {
                try {
                    return Color.parseColor(strOptString);
                } catch (Exception unused) {
                }
            }
            return i;
        }

        public static int optInt(JSONObject jSONObject, String str, int i) {
            return jSONObject.optInt(str, i);
        }

        public static Date optIsoDate(JSONObject jSONObject, String str, Date date) {
            String strOptString = optString(jSONObject, str, null);
            if (strOptString != null) {
                try {
                    return new DateParse(strOptString).getTime();
                } catch (Exception unused) {
                }
            }
            return date;
        }

        public static List<String> optList(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        arrayList.add((String) jSONArray.get(i));
                    } catch (Exception e) {
                        e.printStackTrace();
                        return arrayList;
                    }
                }
            }
            return arrayList;
        }

        public static long optLong(JSONObject jSONObject, String str, long j) {
            return jSONObject.optLong(str, j);
        }

        public static Map<String, Object> optMap(JSONObject jSONObject, String str) {
            JSONArray jSONArrayNames;
            HashMap map = new HashMap();
            if (jSONObject != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                    if (jSONObjectOptJSONObject != null && (jSONArrayNames = jSONObjectOptJSONObject.names()) != null) {
                        for (int i = 0; i < jSONArrayNames.length(); i++) {
                            String str2 = (String) jSONArrayNames.get(i);
                            map.put(str2, jSONObjectOptJSONObject.get(str2));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return map;
                }
            }
            return map;
        }

        public static Set<String> optSet(JSONObject jSONObject, String str, Set<String> set) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        set.add((String) jSONArrayOptJSONArray.get(i));
                    }
                }
                return set;
            } catch (Exception e) {
                e.printStackTrace();
                return set;
            }
        }

        public static String optString(JSONObject jSONObject, String str, String str2) {
            return (jSONObject == null || jSONObject.isNull(str)) ? str2 : jSONObject.optString(str, str2);
        }

        public static ArrayList<String> optStringList(JSONObject jSONObject, String str, ArrayList<String> arrayList) {
            if (jSONObject == null || str == null || jSONObject.isNull(str)) {
                return arrayList;
            }
            try {
                Object objOpt = jSONObject.opt(str);
                JSONArray jSONArray = (objOpt == null || objOpt == JSONObject.NULL || !(objOpt instanceof JSONArray)) ? null : (JSONArray) objOpt;
                if (jSONArray == null) {
                    return arrayList;
                }
                ArrayList<String> arrayList2 = new ArrayList<>();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        String string = toString(jSONArray.opt(i));
                        if (string != null && string.length() > 0) {
                            arrayList2.add(string);
                        }
                    } catch (Exception unused) {
                        return arrayList2;
                    }
                }
                return arrayList2;
            } catch (Exception unused2) {
                return arrayList;
            }
        }

        public static String optStringTrimmed(JSONObject jSONObject, String str, String str2) {
            if (!jSONObject.isNull(str)) {
                str2 = jSONObject.optString(str, str2);
            }
            return str2 != null ? str2.trim() : str2;
        }

        public static TimeZone optTimeZone(JSONObject jSONObject, String str, TimeZone timeZone) {
            String strOptString = optString(jSONObject, str, null);
            if (strOptString != null) {
                try {
                    return TimeZone.getTimeZone(strOptString);
                } catch (Exception unused) {
                }
            }
            return timeZone;
        }

        public static Date optUnixDate(JSONObject jSONObject, String str, Date date) {
            long jOptLong = optLong(jSONObject, str, 0L);
            return 0 < jOptLong ? new Date(jOptLong * 1000) : date;
        }

        public static String optUrl(JSONObject jSONObject, String str, String str2) {
            String strOptString = optString(jSONObject, str, str2);
            if (strOptString == null || strOptString.endsWith(com.wdpr.ee.ra.rahybrid.util.Constants.SEPARATOR)) {
                return strOptString;
            }
            return strOptString + com.wdpr.ee.ra.rahybrid.util.Constants.SEPARATOR;
        }

        public static void putPropertiesFromJson(Map<String, String> map, JSONObject jSONObject, JSONObject jSONObject2) {
            boolean z = jSONObject2 != null;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = z ? jSONObject2.optString(next, null) : null;
                if (strOptString != null) {
                    map.put(next, strOptString);
                }
            }
        }

        private static JSONObject shallowCopy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return jSONObject2;
        }

        public static String toString(Object obj, String str) {
            if (obj != null && obj != JSONObject.NULL) {
                if (!(obj instanceof String)) {
                    return obj.toString();
                }
                String str2 = (String) obj;
                if (!str2.toLowerCase().equals("null")) {
                    return str2;
                }
            }
            return str;
        }

        public static List<Map<String, Object>> convertToList(boolean z, String str, JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        Object obj = jSONArray.get(i);
                        if (obj instanceof JSONObject) {
                            arrayList.add(convertToMap(z, str, (JSONObject) obj));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            return arrayList;
        }

        public static boolean isNotJsonFriendly(float f) {
            return Float.isNaN(f) || Float.isInfinite(f);
        }

        public static List<String> optList(String str, String str2) {
            ArrayList arrayList = new ArrayList();
            if (str != null) {
                try {
                    String[] strArrSplit = str.split(str2);
                    for (String str3 : strArrSplit) {
                        arrayList.add(str3);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return arrayList;
                }
            }
            return arrayList;
        }

        public static String toString(Object obj) {
            return toString(obj, null);
        }

        public static Map<String, Object> convertToMap(String str, JSONObject jSONObject) {
            return convertToMap(false, str, jSONObject);
        }

        public static List<JSONObject> optList(JSONArray jSONArray, JSONObject jSONObject) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i);
                    if (jSONObject2 == null) {
                        jSONObject2 = jSONObject;
                    }
                    arrayList.add(jSONObject2);
                } catch (Exception e) {
                    e.printStackTrace();
                    return arrayList;
                }
            }
            return arrayList;
        }
    }

    public static class Location {
        public static double getDistance(double d, double d2, double d3, double d4) {
            double radians = Math.toRadians(d3 - d);
            double d5 = radians / 2.0d;
            double radians2 = Math.toRadians(d4 - d2) / 2.0d;
            double dSin = (Math.sin(d5) * Math.sin(d5)) + (Math.cos(Math.toRadians(d)) * Math.cos(Math.toRadians(d3)) * Math.sin(radians2) * Math.sin(radians2));
            return ((double) 6371) * Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d;
        }

        public static android.location.Location getJsonFriendlyLocation(android.location.Location location) {
            if (location == null) {
                return null;
            }
            if (JSON.isNotJsonFriendly(location.getAccuracy())) {
                location.setAccuracy(0.0f);
            }
            if (JSON.isNotJsonFriendly(location.getBearing())) {
                location.setBearing(0.0f);
            }
            if (JSON.isNotJsonFriendly(location.getSpeed())) {
                location.setSpeed(0.0f);
            }
            if (JSON.isNotJsonFriendly(location.getAltitude())) {
                location.setAltitude(0.0d);
            }
            if (JSON.isNotJsonFriendly(location.getLatitude())) {
                location.setLatitude(0.0d);
            }
            if (JSON.isNotJsonFriendly(location.getLongitude())) {
                location.setLongitude(0.0d);
            }
            return location;
        }
    }

    public static class Package {
        public static boolean isDebugBuild(Context context) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                int i = 0;
                while (true) {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (i >= signatureArr.length) {
                        break;
                    }
                    if (new String(signatureArr[i].toByteArray()).contains("Android Debug")) {
                        return true;
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
            return false;
        }
    }

    public static class Pdf {
        private static final String PDF_MIME_TYPE = "application/pdf";

        public static void downloadAndOpenPDF(Context context, final ProgressBar progressBar, String str) {
            String strSubstring = str.substring(str.lastIndexOf(com.wdpr.ee.ra.rahybrid.util.Constants.SEPARATOR) + 1);
            final java.io.File file = new java.io.File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), strSubstring);
            if (file.exists()) {
                openPDF(context, file);
                return;
            }
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, strSubstring);
            final DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            context.registerReceiver(new BroadcastReceiver() { // from class: com.venuenext.vncoredata.utils.Utils.Pdf.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    context2.unregisterReceiver(this);
                    ProgressBar progressBar2 = progressBar;
                    if (progressBar2 != null) {
                        progressBar2.setVisibility(8);
                    }
                    Cursor cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(intent.getLongExtra("extra_download_id", -1L)));
                    if (cursorQuery.moveToFirst() && cursorQuery.getInt(cursorQuery.getColumnIndex("status")) == 8) {
                        Pdf.openPDF(context2, file);
                    }
                    cursorQuery.close();
                }
            }, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            downloadManager.enqueue(request);
        }

        public static boolean isPDFSupported(Context context) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.fromFile(new java.io.File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "test.pdf")), PDF_MIME_TYPE);
            return context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void openPDF(Context context, java.io.File file) {
            Intent intent = new Intent("android.intent.action.VIEW", b.getUriForFile(context, context.getPackageName() + ".provider", file));
            intent.addFlags(1);
            context.startActivity(intent);
        }
    }

    public static class PermissionsConstants {
        public static final int ACCESS_FINE_LOCATION = 4;
        public static final int CALENDAR_WRITE_PERMISSION_REQUEST = 7;
        public static final int CALL_PHONE_REQUEST = 1;
        public static final int CAMERA_PERMISSION_QR_CODE = 6;
        public static final int CAMERA_PERMISSION_REQUEST_CODE = 5;
        public static final int READ_EXTERNAL_STORAGE = 3;
        public static final int WRITE_EXTERNAL_STORAGE = 2;
    }

    public static class Str {
        public static final String EMPTY_STRING = "";

        public static String addSpacesAfterDots(String str) {
            if (str == null || str.isEmpty()) {
                return EMPTY_STRING;
            }
            StringBuilder sb = new StringBuilder();
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null) {
                for (int i = 0; i < strArrSplit.length; i++) {
                    sb.append(strArrSplit[i]);
                    if (i < strArrSplit.length - 1) {
                        sb.append(". ");
                    }
                }
            }
            return sb.toString();
        }

        public static String combinePath(String str, String str2) {
            if (str == null || str.length() <= 0) {
                return str2;
            }
            if (str2 == null || str2.length() <= 0) {
                return str;
            }
            if (str.charAt(str.length() - 1) == '/') {
                return str2.charAt(0) == '/' ? str.concat(str2.substring(1)) : str.concat(str2);
            }
            return str2.charAt(0) == '/' ? str.concat(str2) : String.format("%s/%s", str, str2);
        }

        public static int compare(String str, String str2) {
            if (str == null) {
                return str2 != null ? -1 : 0;
            }
            if (str2 != null) {
                return str.compareTo(str2);
            }
            return 1;
        }

        public static int compareVersion(String str, String str2) {
            int iIntValue;
            int iIntValue2;
            if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
                return 0;
            }
            if ((str == null || str.length() == 0) && str2 != null && str2.length() > 0) {
                return 1;
            }
            if (str != null && str.length() > 0 && (str2 == null || str2.length() == 0)) {
                return -1;
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int i = 0;
            while (true) {
                if (i >= strArrSplit.length && i >= strArrSplit2.length) {
                    return 0;
                }
                if (i < strArrSplit.length) {
                    try {
                        iIntValue = Integer.valueOf(strArrSplit[i]).intValue();
                    } catch (Exception unused) {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                if (i < strArrSplit2.length) {
                    try {
                        iIntValue2 = Integer.valueOf(strArrSplit2[i]).intValue();
                    } catch (Exception unused2) {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue != iIntValue2) {
                    return iIntValue > iIntValue2 ? -1 : 1;
                }
                i++;
            }
        }

        public static boolean equals(String str, String str2) {
            if (str == null || str2 == null || !str.equals(str2)) {
                return str == null && str2 == null;
            }
            return true;
        }

        public static boolean equalsIgnoringCase(String str, String str2) {
            if (str == null || str2 == null || !str.equalsIgnoreCase(str2)) {
                return str == null && str2 == null;
            }
            return true;
        }

        @SuppressLint({"SimpleDateFormat"})
        public static String formatDate(Date date, String str) {
            try {
                return new SimpleDateFormat(str).format(date);
            } catch (Exception unused) {
                return EMPTY_STRING;
            }
        }

        public static String formatOrdinal(int i) {
            if (i <= 0) {
                return EMPTY_STRING;
            }
            if (i == 1) {
                return "1st";
            }
            if (i != 2) {
                return i != 3 ? String.format("%dth", Integer.valueOf(i)) : "3rd";
            }
            return "2nd";
        }

        public static String formatPrice(float f) {
            return String.format("$%.2f", Float.valueOf(f));
        }

        public static String formatPriceInCents(int i) {
            if (i >= 0) {
                return String.format("$%d.%02d", Integer.valueOf(i / 100), Integer.valueOf(i % 100));
            }
            int i2 = -i;
            return String.format("-$%d.%02d", Integer.valueOf(i2 / 100), Integer.valueOf(i2 % 100));
        }

        public static Spanned fromHtml(String str) {
            if (str == null) {
                return null;
            }
            return Html.fromHtml(Html.fromHtml(str).toString());
        }

        public static String getOptEmptyStringValue(String str) {
            return getOptStringValue(str, EMPTY_STRING);
        }

        public static String getOptStringValue(String str, String str2) {
            return str == null ? str2 : str;
        }

        public static String getQueryStringValueFrom(boolean z) {
            return z ? "1" : "0";
        }

        public static boolean isEmpty(CharSequence charSequence) {
            return lenght(charSequence) <= 0;
        }

        public static boolean isNotEmpty(CharSequence charSequence) {
            return lenght(charSequence) > 0;
        }

        public static boolean isValidEmail(String str) {
            if (str == null) {
                return false;
            }
            return Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(str).matches();
        }

        public static boolean isValidPhoneNumber(String str) {
            return lenght(str) != 0;
        }

        public static int lenght(CharSequence charSequence) {
            if (charSequence != null) {
                return charSequence.length();
            }
            return 0;
        }

        public static String limitStringValueIfNeeded(String str, int i) {
            if (str == null) {
                return null;
            }
            return str.length() > i ? str.substring(0, i) : str;
        }

        public static String randomString(int i) {
            SecureRandom secureRandom = new SecureRandom();
            StringBuilder sb = new StringBuilder(i);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(secureRandom.nextInt(62)));
            }
            return sb.toString();
        }

        public static String removeCircumflexCapA(String str) {
            return str.replaceAll("Â", EMPTY_STRING);
        }

        public static String removeNewLines(String str) {
            return (!isEmpty(str) && str.contains("\n")) ? str.replaceAll("\n", EMPTY_STRING) : str;
        }

        public static String removeNonAsciiChars(String str) {
            return (str == null || str.isEmpty()) ? str : str.replaceAll("[^\\p{ASCII}]", EMPTY_STRING);
        }

        public static String trim(String str) {
            return isEmpty(str) ? str : str.trim();
        }

        public static String trimStart(String str) {
            return (!isEmpty(str) && str.charAt(0) == ' ') ? trimStart(str.substring(1)) : str;
        }

        public static String formatPrice(BigDecimal bigDecimal) {
            return NumberFormat.getCurrencyInstance(Locale.US).format(bigDecimal);
        }
    }

    public static class Stream {
        public static byte[] convertToByteArray(InputStream inputStream) {
            if (inputStream == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable unused) {
            }
            return byteArrayOutputStream.toByteArray();
        }

        public static Object convertToJSON(InputStream inputStream) throws JSONException {
            String strConvertToString = convertToString(inputStream);
            if (strConvertToString == null || strConvertToString.length() <= 0) {
                throw new JSONException("No JSON string");
            }
            if (strConvertToString.trim().startsWith(com.wdpr.ee.ra.rahybrid.util.Constants.URL_TOKEN_CHARACTER_START)) {
                return new JSONObject(strConvertToString);
            }
            if (strConvertToString.trim().startsWith("[")) {
                return new JSONArray(strConvertToString);
            }
            throw new JSONException("Unparsable JSON string: " + strConvertToString);
        }

        public static String convertToString(InputStream inputStream) {
            if (inputStream == null) {
                return null;
            }
            StringWriter stringWriter = new StringWriter();
            try {
                char[] cArr = new char[1024];
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.wdpr.ee.ra.rahybrid.util.Constants.UTF_8));
                while (true) {
                    int i = bufferedReader.read(cArr);
                    if (i == -1) {
                        break;
                    }
                    stringWriter.write(cArr, 0, i);
                }
            } catch (Exception unused) {
            }
            return stringWriter.toString();
        }
    }

    public static class Thread {
        public static boolean isUiThread() {
            return Looper.getMainLooper().getThread() == java.lang.Thread.currentThread();
        }

        public static void runOnUiThread(Runnable runnable) {
            if (runnable != null) {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
        }

        public static void runOnUiThread(View view, Runnable runnable) {
            runOnUiThread(view != null ? view.getContext() : null, runnable);
        }

        public static void runOnUiThread(Context context, Runnable runnable) {
            Activity activity = null;
            if (context != null) {
                try {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                } catch (Exception unused) {
                }
            }
            if (activity != null) {
                runOnUiThread(activity, runnable);
            } else {
                runOnUiThread(runnable);
            }
        }

        public static void runOnUiThread(Activity activity, Runnable runnable) {
            if (activity == null || runnable == null) {
                return;
            }
            activity.runOnUiThread(runnable);
        }
    }

    public static class Url {
        public static String convertParams(Map<String, Object> map) {
            StringBuilder sb = new StringBuilder();
            if (map == null || map.isEmpty()) {
                return sb.toString();
            }
            for (String str : map.keySet()) {
                sb.append(String.format("%s%s=%s", sb.length() > 0 ? "&" : "?", encodeRfc(str), encodeRfc(String.valueOf(map.get(str)))));
            }
            return sb.toString();
        }

        public static String encodeRfc(String str) {
            try {
                return URLEncoder.encode(str, "utf-8").replace("+", "%20").replace("*", "%2A").replace("~", "%7E");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return null;
            }
        }

        public static boolean hasSameDomain(String str, String str2) {
            if (str != null && str2 != null) {
                try {
                    URL url = new URL(str);
                    URL url2 = new URL(str2);
                    String host = url.getHost();
                    if (host.startsWith("www.")) {
                        host = host.substring(4);
                    }
                    String host2 = url2.getHost();
                    if (host2.startsWith("www.")) {
                        host2 = host2.substring(4);
                    }
                    return Str.equals(host, host2);
                } catch (MalformedURLException unused) {
                }
            }
            return false;
        }
    }

    public static class WordUtils {
        public static String capitalize(String str) {
            if (str.isEmpty()) {
                return str;
            }
            char[] charArray = str.toCharArray();
            boolean z = true;
            for (int i = 0; i < charArray.length; i++) {
                char c = charArray[i];
                if (z) {
                    charArray[i] = Character.toTitleCase(c);
                    z = false;
                }
            }
            return new String(charArray);
        }
    }

    public static class HTTP {
        public static String[] getResponseErrorCategories(Http.ObjectQueryResponse objectQueryResponse) {
            return getResponseErrorCategories(getResponseErrorString(objectQueryResponse));
        }

        public static String getResponseErrorMessage(Http.ObjectQueryResponse objectQueryResponse) {
            return getResponseErrorMessage(getResponseErrorString(objectQueryResponse));
        }

        public static String getResponseErrorString(Http.ObjectQueryResponse objectQueryResponse) {
            if (objectQueryResponse == null || objectQueryResponse.getResponseCode() < 400) {
                return null;
            }
            String string = objectQueryResponse.getString();
            return Str.isEmpty(string) ? String.format("Request failed with code: %d", Integer.valueOf(objectQueryResponse.getResponseCode())) : string;
        }

        public static boolean isSucceededCode(Http.ObjectQueryResponse objectQueryResponse) {
            return objectQueryResponse != null && objectQueryResponse.getResponseCode() >= 200 && objectQueryResponse.getResponseCode() <= 299;
        }

        public static String[] getResponseErrorCategories(String str) {
            if (Str.isEmpty(str)) {
                return null;
            }
            try {
                return JSON.getErrorCategories(new JSONObject(str));
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        public static String getResponseErrorMessage(String str) {
            if (Str.isEmpty(str)) {
                return null;
            }
            try {
                return JSON.getErrorMessage(new JSONObject(str));
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class DateParse {
        private Calendar m_Calendar;
        private final int[] m_Fields;
        private int m_Offset;
        private String m_Value;

        public DateParse() {
            this.m_Fields = new int[]{1, 2, 5, 11, 12, 13};
            this.m_Calendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        }

        private int next() {
            int i;
            int i2 = -1;
            while (this.m_Offset < this.m_Value.length()) {
                char cCharAt = this.m_Value.charAt(this.m_Offset);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    if (i2 < 0) {
                        i = cCharAt - '0';
                    } else {
                        i = (cCharAt - '0') + (i2 * 10);
                    }
                    this.m_Offset++;
                    i2 = i;
                } else {
                    if (i2 >= 0) {
                        break;
                    }
                    this.m_Offset++;
                }
            }
            return i2;
        }

        private void parseFields() {
            this.m_Calendar.clear();
            this.m_Offset = 0;
            for (int i = 0; i < this.m_Fields.length; i++) {
                int next = next();
                if (next >= 0) {
                    int i2 = this.m_Fields[i];
                    if (i2 == 2) {
                        next--;
                    }
                    this.m_Calendar.set(i2, next);
                }
            }
        }

        private void parseTimeZone() {
            char cCharAt;
            int next;
            if (this.m_Value.charAt(this.m_Offset) == 'Z') {
                this.m_Offset++;
            }
            boolean zRegionMatches = this.m_Value.regionMatches(this.m_Offset, "UT", 0, 2);
            if (zRegionMatches) {
                this.m_Offset += 2;
            } else {
                zRegionMatches = this.m_Value.regionMatches(this.m_Offset, "GMT", 0, 3);
                if (zRegionMatches) {
                    this.m_Offset += 3;
                }
            }
            if (this.m_Offset >= this.m_Value.length() || !((cCharAt = this.m_Value.charAt(this.m_Offset)) == '+' || cCharAt == '-')) {
                if (zRegionMatches) {
                    this.m_Calendar.setTimeZone(TimeZone.getTimeZone("GMT"));
                    return;
                }
                return;
            }
            this.m_Offset++;
            int next2 = next();
            int i = next2 * 3600000;
            if (this.m_Offset < this.m_Value.length() && this.m_Value.charAt(this.m_Offset) == ':') {
                next = next();
                if (next >= 0) {
                    i += next * 60000;
                }
            } else if (next2 >= 24) {
                i = (next2 / 100) * 3600000;
                next = next2 % 100;
                i += next * 60000;
            }
            if (cCharAt == '-') {
                i = -i;
            }
            this.m_Calendar.setTimeZone(new SimpleTimeZone(i, Str.EMPTY_STRING));
        }

        public Date getTime() {
            return this.m_Calendar.getTime();
        }

        public DateParse parse(String str) {
            this.m_Value = str;
            parseFields();
            parseTimeZone();
            return this;
        }

        public DateParse(String str) {
            this();
            parse(str);
        }
    }
}
