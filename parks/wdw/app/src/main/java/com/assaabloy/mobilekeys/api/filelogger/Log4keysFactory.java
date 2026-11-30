package com.assaabloy.mobilekeys.api.filelogger;

import android.text.AndroidCharacter;
import android.view.MotionEvent;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class Log4keysFactory {
    private static final Map<String, Log4KeysLogger> loggerMap = new HashMap();

    private Log4keysFactory() {
    }

    public static Log4KeysLogger getLogger(Class<?> cls) {
        return getLogger(cls.getName());
    }

    public static Log4KeysLogger getLogger(String str) {
        Log4KeysLogger log4KeysLogger;
        Map<String, Log4KeysLogger> map = loggerMap;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    try {
                        Object[] objArr = {str};
                        Object objE = e.e(-1680605217);
                        if (objE == null) {
                            objE = e.a(330 - AndroidCharacter.getMirror('0'), 46 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1035454150, false, null, new Class[]{String.class});
                        }
                        map.put(str, (Log4KeysLogger) ((Constructor) objE).newInstance(objArr));
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
                log4KeysLogger = map.get(str);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return log4KeysLogger;
    }
}
