package com.assaabloy.mobilekeys.api.internal.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.d.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class f implements com.assaabloy.mobilekeys.api.internal.d.b {
    private final MobileKeysCallback a;
    private final com.assaabloy.mobilekeys.api.internal.statistics.h b;
    private final Log4KeysLogger c;
    private final a e;

    public f(MobileKeysCallback mobileKeysCallback, com.assaabloy.mobilekeys.api.internal.statistics.h hVar, a aVar) throws Throwable {
        Intrinsics.checkNotNullParameter(f.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {f.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.c = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 704, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 41, (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.a = mobileKeysCallback;
            this.b = hVar;
            this.e = aVar;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final com.assaabloy.mobilekeys.api.internal.d.e d() {
        this.e.l();
        this.e.m();
        this.b.b();
        return new o(this.a);
    }
}
