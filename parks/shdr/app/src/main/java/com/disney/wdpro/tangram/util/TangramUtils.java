package com.disney.wdpro.tangram.util;

import android.app.Application;
import android.content.Context;
import android.util.LruCache;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.disney.wdpro.tangram.util.gson.GsonUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010$\u001a\u00020%2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0017\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010-J\u0017\u0010.\u001a\u0004\u0018\u00010\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u00052\b\u0010,\u001a\u0004\u0018\u00010\u0001J\u0010\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u000204J\u0016\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000eJ#\u00109\u001a\u0004\u0018\u0001H:\"\u0004\b\u0000\u0010:2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u0002H:\u0018\u00010<¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0005J\u0010\u0010A\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0005J\u0010\u0010B\u001a\u00020?2\b\u0010C\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0013\u0010&\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006D"}, d2 = {"Lcom/disney/wdpro/tangram/util/TangramUtils;", "", "<init>", "()V", "HOME_PAGE_CATEGORY", "", "HOME_PAGE_HOOK_LEGAL_TYPE", "HOME_PAGE_HOOK_LEGAL_STYLE_ID", "HEADER_MORE_TYPE", "HEADER_PREFIX_KEY", "FOOTER_PREFIX_KEY", "headerTypes", "", "DEFAULT_ZERO_MARGIN", "", "DEFAULT_NORMAL_GAP", "DEFAULT_NORMAL_MARGIN", "DEFAULT_HEADER_MARGIN", "DEFAULT_LARGE_MARGIN", "application", "Landroid/app/Application;", "gsonBuilder", "Lcom/google/gson/GsonBuilder;", "getGsonBuilder", "()Lcom/google/gson/GsonBuilder;", "gson", "Lcom/google/gson/Gson;", "clickLruCache", "Landroid/util/LruCache;", "", "previousTrackData", "Lcom/disney/wdpro/tangram/config/model/TrackingData;", "getPreviousTrackData", "()Lcom/disney/wdpro/tangram/config/model/TrackingData;", "setPreviousTrackData", "(Lcom/disney/wdpro/tangram/config/model/TrackingData;)V", "init", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "toFloat", "", UIProperty.action_value, "(Ljava/lang/Object;)Ljava/lang/Float;", "toDouble", "(Ljava/lang/Object;)Ljava/lang/Double;", "toString", "getJSONDataFromStream", "Lorg/json/JSONObject;", "inputStream", "Ljava/io/InputStream;", "getItemWidth", "itemCount", "", "totalDistance", "newInstance", "T", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "isHeaderCell", "", "typeStr", "isFooterCell", "isHookType", "styleId", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramUtils {
    public static final double DEFAULT_HEADER_MARGIN = 18.0d;
    public static final double DEFAULT_LARGE_MARGIN = 40.0d;
    public static final double DEFAULT_NORMAL_GAP = 8.0d;
    public static final double DEFAULT_NORMAL_MARGIN = 14.0d;
    public static final double DEFAULT_ZERO_MARGIN = 0.0d;
    private static final String FOOTER_PREFIX_KEY = "Custom Footer";
    public static final String HEADER_MORE_TYPE = "Title More Header";
    private static final String HEADER_PREFIX_KEY = "Custom Header";
    public static final String HOME_PAGE_CATEGORY = "Home Page";
    public static final String HOME_PAGE_HOOK_LEGAL_STYLE_ID = "Legal-Card-1";
    public static final String HOME_PAGE_HOOK_LEGAL_TYPE = "Customized Legal Card";
    private static Application application;
    public static final LruCache<String, Long> clickLruCache;
    public static final Gson gson;
    private static final GsonBuilder gsonBuilder;
    private static TrackingData previousTrackData;
    public static final TangramUtils INSTANCE = new TangramUtils();
    private static final List<String> headerTypes = CollectionsKt.listOf((Object[]) new String[]{"segment header", "custom header", "title more header", "simple header", "customized mycenter simple header", "sitemap section header"});

    static {
        GsonBuilder gsonBuilder2 = GsonUtil.gsonBuilder;
        gsonBuilder = gsonBuilder2;
        Gson gsonCreate = gsonBuilder2.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        gson = gsonCreate;
        clickLruCache = new LruCache<>(20);
    }

    private TangramUtils() {
    }

    public static final void init(Application application2) {
        application = application2;
    }

    public final Context getContext() {
        return application;
    }

    public final GsonBuilder getGsonBuilder() {
        return gsonBuilder;
    }

    public final double getItemWidth(int itemCount, double totalDistance) {
        int iScreenWidth = TangramViewMetrics.screenWidth();
        if (iScreenWidth < 1 || itemCount < 1) {
            return DEFAULT_ZERO_MARGIN;
        }
        return BigDecimal.valueOf(iScreenWidth).subtract(BigDecimal.valueOf(totalDistance)).divide(BigDecimal.valueOf(itemCount), 2, RoundingMode.FLOOR).subtract(BigDecimal.valueOf(0.1d)).doubleValue();
    }

    public final JSONObject getJSONDataFromStream(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        JSONObject jSONObject = new JSONObject(sb.toString());
                        CloseableKt.closeFinally(bufferedReader, null);
                        return jSONObject;
                    }
                    sb.append(line);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            HelperKt.tangramHandle(e);
            return null;
        } catch (JSONException e2) {
            HelperKt.tangramHandle(e2);
            return null;
        }
    }

    public final TrackingData getPreviousTrackData() {
        return previousTrackData;
    }

    public final boolean isFooterCell(String typeStr) {
        if (typeStr == null || typeStr.length() == 0) {
            return false;
        }
        return StringsKt.startsWith$default(typeStr, FOOTER_PREFIX_KEY, false, 2, (Object) null);
    }

    public final boolean isHeaderCell(String typeStr) {
        if (typeStr == null || typeStr.length() == 0) {
            return false;
        }
        if (!StringsKt.startsWith$default(typeStr, HEADER_PREFIX_KEY, false, 2, (Object) null)) {
            List<String> list = headerTypes;
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = typeStr.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!list.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isHookType(String styleId) {
        return Intrinsics.areEqual(HOME_PAGE_HOOK_LEGAL_STYLE_ID, styleId);
    }

    public final <T> T newInstance(Class<T> clz) {
        if (clz == null) {
            return null;
        }
        try {
            return clz.newInstance();
        } catch (IllegalAccessException e) {
            if (!TangramBuilder.isPrintLog()) {
                return null;
            }
            e.getMessage();
            return null;
        } catch (InstantiationException e2) {
            if (!TangramBuilder.isPrintLog()) {
                return null;
            }
            e2.getMessage();
            return null;
        }
    }

    public final void setPreviousTrackData(TrackingData trackingData) {
        previousTrackData = trackingData;
    }

    public final Double toDouble(Object value) {
        if (value instanceof Double) {
            return (Double) value;
        }
        if (value instanceof Number) {
            return Double.valueOf(((Number) value).doubleValue());
        }
        if (value instanceof String) {
            return StringsKt.toDoubleOrNull((String) value);
        }
        return null;
    }

    public final Float toFloat(Object value) {
        if (value instanceof Float) {
            return (Float) value;
        }
        if (value instanceof Double) {
            return Float.valueOf((float) ((Number) value).doubleValue());
        }
        if (value instanceof Number) {
            return Float.valueOf(((Number) value).floatValue());
        }
        if (value instanceof String) {
            return StringsKt.toFloatOrNull((String) value);
        }
        return null;
    }

    public final String toString(Object value) {
        if (value instanceof String) {
            return (String) value;
        }
        if (value != null) {
            return value.toString();
        }
        return null;
    }
}
