package co.ujet.android.internal;

import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.app.common.SessionEventData;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.libs.logger.Logger;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/internal/UjetEventNotificationManager;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetEventNotificationManager {
    public static final Companion e = new Companion();
    public static volatile UjetEventNotificationManager f;
    public boolean a;
    public boolean b;
    public boolean c;
    public String d = "";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/internal/UjetEventNotificationManager$Companion;", "", "Lco/ujet/android/internal/UjetEventNotificationManager;", "instance", "Lco/ujet/android/internal/UjetEventNotificationManager;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public static void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "eventData");
        UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
        if (ujetEventListener != null) {
            ujetEventListener.onEvent(UjetEventType.MessageLinkClicked, map);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void b(SessionEventData sessionEventData) {
        UjetEventListener ujetEventListener;
        Intrinsics.checkNotNullParameter(sessionEventData, "eventData");
        if (this.a) {
            Logger.f("Duplicate call to communicationSessionStarted", new Object[0]);
            return;
        }
        this.a = true;
        UjetInternal ujetInternal = UjetInternal.INSTANCE;
        UjetEventListener ujetEventListener2 = ujetInternal.getUjetEventListener();
        if (ujetEventListener2 != null) {
            UjetEventType ujetEventType = UjetEventType.SessionCreated;
            ujetEventListener2.onEvent(ujetEventType, EventNotificationDataHelper.a(ujetEventType, sessionEventData));
        }
        if (!this.b || (ujetEventListener = ujetInternal.getUjetEventListener()) == null) {
            return;
        }
        UjetEventType ujetEventType2 = UjetEventType.SessionResumed;
        ujetEventListener.onEvent(ujetEventType2, EventNotificationDataHelper.b(ujetEventType2, this.d));
    }

    public final void a(SessionEventData sessionEventData) {
        Intrinsics.checkNotNullParameter(sessionEventData, "eventData");
        if (!this.a) {
            Logger.f("communicationSessionEnded called before communicationSessionStarted", new Object[0]);
            return;
        }
        this.a = false;
        UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
        if (ujetEventListener != null) {
            UjetEventType ujetEventType = UjetEventType.SessionEnded;
            ujetEventListener.onEvent(ujetEventType, EventNotificationDataHelper.a(ujetEventType, sessionEventData));
        }
    }
}
