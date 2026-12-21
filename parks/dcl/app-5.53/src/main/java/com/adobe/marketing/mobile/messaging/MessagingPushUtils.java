package com.adobe.marketing.mobile.messaging;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class MessagingPushUtils {
    private static final String SELF_TAG = "MessagingPushUtils";

    MessagingPushUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    static Bitmap download(String str) throws Throwable {
        ?? inputStream;
        Throwable th;
        HttpURLConnection httpURLConnection;
        Bitmap bitmapDecodeStream = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                try {
                    inputStream = httpURLConnection.getInputStream();
                    try {
                        bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream((InputStream) inputStream);
                        if (inputStream != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e) {
                                inputStream = e.getMessage();
                                str = new Object[]{str, inputStream};
                                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", str);
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to download push notification image from url (%s). Exception: %s", str, e.getMessage());
                        inputStream = inputStream;
                        str = str;
                        if (inputStream != 0) {
                            try {
                                inputStream.close();
                                inputStream = inputStream;
                                str = str;
                            } catch (IOException e3) {
                                String message = e3.getMessage();
                                Object[] objArr = {str, message};
                                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", objArr);
                                inputStream = message;
                                str = objArr;
                            }
                        }
                        if (httpURLConnection != null) {
                        }
                        return bitmapDecodeStream;
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = 0;
                } catch (Throwable th2) {
                    inputStream = 0;
                    th = th2;
                    if (inputStream != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", str, e5.getMessage());
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
            inputStream = 0;
        } catch (Throwable th4) {
            inputStream = 0;
            th = th4;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
        return bitmapDecodeStream;
    }

    static int getDefaultAppIcon(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Package manager NameNotFoundException while reading default application icon. Exception: %s", e.getMessage());
            return -1;
        }
    }

    static Uri getSoundUriForResourceName(String str, Context context) {
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
    }

    static int getSmallIconWithResourceName(String str, Context context) {
        if (StringUtils.isNullOrEmpty(str)) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }
}
