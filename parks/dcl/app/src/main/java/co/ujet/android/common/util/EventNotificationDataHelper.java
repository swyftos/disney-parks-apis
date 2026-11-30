package co.ujet.android.common.util;

import android.os.Build;
import android.text.TextUtils;
import co.ujet.android.UjetEventType;
import co.ujet.android.UjetPreferredChannel;
import co.ujet.android.UjetVersion;
import co.ujet.android.app.common.MenuData;
import co.ujet.android.app.common.SessionEventData;
import co.ujet.android.internal.Configuration;
import com.braze.models.inappmessage.InAppMessageBase;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.twilio.voice.Constants;
import com.twilio.voice.EventKeys;
import com.twilio.voice.PublisherMetadata;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class EventNotificationDataHelper {
    public static HashMap a(UjetEventType ujetEventType, String str) {
        HashMap map = new HashMap();
        map.put("event_name", ujetEventType.getValue());
        map.put(AnalyticsConstants.LINK, str);
        return map;
    }

    public static HashMap b(UjetEventType ujetEventType, String str) {
        HashMap map = new HashMap();
        TimeZone timeZone = TimeZone.getTimeZone(WebConstants.TIME_ZONE);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        map.put("timestamp", simpleDateFormat.format(new Date()));
        map.put("event_name", ujetEventType.getValue());
        map.put("type", str);
        return map;
    }

    public static HashMap a(UjetEventType ujetEventType, SessionEventData sessionEventData) {
        UjetPreferredChannel ujetPreferredChannel;
        HashMap map = new HashMap();
        a(map);
        MenuData menuData = sessionEventData.i;
        map.put("menu_name", menuData.b);
        map.put("menu_id", menuData.a);
        map.put("menu_path", menuData.c);
        if (!TextUtils.isEmpty(menuData.d)) {
            map.put("menu_key", menuData.d);
        }
        map.put("event_name", ujetEventType.getValue());
        map.put("session_id", sessionEventData.c);
        map.put("type", sessionEventData.a);
        map.put("end_user_identifier", sessionEventData.d);
        if (sessionEventData.a.equalsIgnoreCase("chat")) {
            map.put("messages_end_user", Integer.valueOf(sessionEventData.h));
            map.put("messages_agent", Integer.valueOf(sessionEventData.g));
        }
        if (ujetEventType == UjetEventType.SessionCreated && (ujetPreferredChannel = sessionEventData.j) != null) {
            map.put("preferred_channel", ujetPreferredChannel.getValue());
        }
        if (ujetEventType == UjetEventType.SessionEnded) {
            map.put("agent_name", sessionEventData.b);
            map.put("ended_by", sessionEventData.e);
            if (sessionEventData.a.equalsIgnoreCase("call")) {
                map.put(InAppMessageBase.DURATION, sessionEventData.f);
            }
        }
        return map;
    }

    public static void a(HashMap map) {
        int i;
        TimeZone timeZone = TimeZone.getTimeZone(WebConstants.TIME_ZONE);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        map.put("application", Constants.PLATFORM_ANDROID);
        map.put(PublisherMetadata.APP_ID, Configuration.Companion.a().t);
        map.put(PublisherMetadata.APP_VERSION, Configuration.Companion.a().i);
        map.put(EventKeys.SDK_VERSION_KEY, UjetVersion.BUILD);
        map.put("company", Configuration.Companion.a().b);
        map.put(PublisherMetadata.DEVICE_MODEL, Build.MANUFACTURER + " " + Build.MODEL);
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.RELEASE);
        for (Field field : Build.VERSION_CODES.class.getFields()) {
            String name = field.getName();
            try {
                i = field.getInt(new Object());
            } catch (IllegalAccessException | IllegalArgumentException | NullPointerException e) {
                e.printStackTrace();
                i = -1;
            }
            if (i == Build.VERSION.SDK_INT) {
                sb.append(", ");
                sb.append(name);
                sb.append(", SDK ");
                sb.append(i);
            }
        }
        map.put("device_version", sb.toString());
        map.put("timestamp", simpleDateFormat.format(new Date()));
    }
}
