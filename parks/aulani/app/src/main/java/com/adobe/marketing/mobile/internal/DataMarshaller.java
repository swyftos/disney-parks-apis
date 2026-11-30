package com.adobe.marketing.mobile.internal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataMarshaller.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001aH\u0002J)\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001aH\u0001¢\u0006\u0002\b\u001cJ4\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001aH\u0002J\f\u0010\"\u001a\u00020#*\u00020#H\u0002J\f\u0010$\u001a\u00020%*\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0010j\b\u0012\u0004\u0012\u00020\u0004`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/adobe/marketing/mobile/internal/DataMarshaller;", "", "()V", "ADOBE_QUERY_KEYS_DEEPLINK_ID", "", "ADOBE_QUERY_KEYS_PREVIEW_TOKEN", "ADOBE_QUERY_KEYS_PREVIEW_URL", "DEEPLINK_KEY", "KNOWN_KEYS_MAP", "", "LEGACY_PUSH_MESSAGE_ID", "LOCAL_NOTIFICATION_ID_KEY", "LOG_TAG", "NOTIFICATION_IDENTIFIER_KEY", "PUSH_MESSAGE_ID_KEY", "adobeQueryKeys", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "marshal", "activity", "Landroid/app/Activity;", "marshalIntentData", "", "intent", "Landroid/content/Intent;", "marshalledData", "", "marshalIntentExtras", "marshalIntentExtras$core_phoneRelease", "processAndRemoveKnownKey", "bundle", "Landroid/os/Bundle;", "originalKey", "transformedKey", "cleanAdobeQueryKeys", "Landroid/net/Uri;", "containAdobeQueryKeys", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DataMarshaller {
    private static final String DEEPLINK_KEY = "deeplink";
    private static final String LOG_TAG = "DataMarshaller";
    public static final DataMarshaller INSTANCE = new DataMarshaller();
    private static final String LEGACY_PUSH_MESSAGE_ID = "adb_m_id";
    private static final String PUSH_MESSAGE_ID_KEY = "pushmessageid";
    private static final String NOTIFICATION_IDENTIFIER_KEY = "NOTIFICATION_IDENTIFIER";
    private static final String LOCAL_NOTIFICATION_ID_KEY = "notificationid";
    private static final Map<String, String> KNOWN_KEYS_MAP = MapsKt.mapOf(new Pair[]{TuplesKt.to(LEGACY_PUSH_MESSAGE_ID, PUSH_MESSAGE_ID_KEY), TuplesKt.to(NOTIFICATION_IDENTIFIER_KEY, LOCAL_NOTIFICATION_ID_KEY)});
    private static final String ADOBE_QUERY_KEYS_DEEPLINK_ID = "a.deeplink.id";
    private static final String ADOBE_QUERY_KEYS_PREVIEW_TOKEN = "at_preview_token";
    private static final String ADOBE_QUERY_KEYS_PREVIEW_URL = "at_preview_endpoint";
    private static final ArrayList<String> adobeQueryKeys = CollectionsKt.arrayListOf(new String[]{ADOBE_QUERY_KEYS_DEEPLINK_ID, ADOBE_QUERY_KEYS_PREVIEW_TOKEN, ADOBE_QUERY_KEYS_PREVIEW_URL});

    private DataMarshaller() {
    }

    @JvmStatic
    public static final Map<String, Object> marshal(Activity activity) {
        Intent intent;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DataMarshaller dataMarshaller = INSTANCE;
        dataMarshaller.marshalIntentExtras$core_phoneRelease(intent, linkedHashMap);
        dataMarshaller.marshalIntentData(intent, linkedHashMap);
        return linkedHashMap;
    }

    public final void marshalIntentExtras$core_phoneRelease(Intent intent, Map<String, Object> marshalledData) {
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(marshalledData, "marshalledData");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        for (Map.Entry<String, String> entry : KNOWN_KEYS_MAP.entrySet()) {
            INSTANCE.processAndRemoveKnownKey(extras, entry.getKey(), entry.getValue(), marshalledData);
        }
        try {
            Set<String> setKeySet = extras.keySet();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    try {
                        if (!KNOWN_KEYS_MAP.containsKey(str) && (obj = extras.get(str)) != null && (string = obj.toString()) != null && string.length() > 0) {
                            Intrinsics.checkNotNullExpressionValue(str, "key");
                            marshalledData.put(str, obj);
                        }
                    } catch (Exception e) {
                        Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to retrieve data (key = " + str + ") from Activity, error is: " + e.getMessage(), new Object[0]);
                    }
                }
            }
        } catch (Exception e2) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to retrieve data from Activity, error is: " + e2.getMessage(), new Object[0]);
        }
    }

    private final void processAndRemoveKnownKey(Bundle bundle, String originalKey, String transformedKey, Map<String, Object> marshalledData) {
        try {
            String string = bundle.getString(originalKey);
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    marshalledData.put(transformedKey, string);
                }
            }
        } catch (Exception e) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to retrieve data (key = " + originalKey + ") from Activity, error is: " + e.getMessage(), new Object[0]);
        }
        try {
            bundle.remove(originalKey);
        } catch (Exception e2) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to remove known key (" + originalKey + ") from bundle, error is: " + e2.getMessage(), new Object[0]);
        }
    }

    private final void marshalIntentData(Intent intent, Map<String, Object> marshalledData) {
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
        if (string.length() == 0) {
            return;
        }
        Log.trace(CoreConstants.LOG_TAG, LOG_TAG, "Receiving the Activity Uri " + data, new Object[0]);
        String string2 = data.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "data.toString()");
        marshalledData.put("deeplink", string2);
        if (containAdobeQueryKeys(data)) {
            intent.setData(cleanAdobeQueryKeys(data));
        }
    }

    private final boolean containAdobeQueryKeys(Uri uri) {
        Set<String> queryParameterNames;
        if (!uri.isHierarchical() || (queryParameterNames = uri.getQueryParameterNames()) == null) {
            return false;
        }
        ArrayList<String> arrayList = adobeQueryKeys;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            if (queryParameterNames.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final Uri cleanAdobeQueryKeys(Uri uri) {
        List<String> queryParameters;
        if (uri.isHierarchical()) {
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    builderBuildUpon.clearQuery();
                    for (String str : queryParameterNames) {
                        if (!adobeQueryKeys.contains(str) && (queryParameters = uri.getQueryParameters(str)) != null) {
                            Iterator<T> it = queryParameters.iterator();
                            while (it.hasNext()) {
                                builderBuildUpon.appendQueryParameter(str, (String) it.next());
                            }
                        }
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "cleanUriBuilder.build()");
                    return uriBuild;
                }
            } catch (UnsupportedOperationException unused) {
            }
        }
        return uri;
    }
}
