package net.zetetic.database;

import android.util.Log;
import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
public class LogcatTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean a(String str, int i) {
        return Log.isLoggable(str, i);
    }

    @Override // net.zetetic.database.LogTarget
    public void b(int i, String str, String str2, Throwable th) {
        switch (i) {
            case 2:
                LogInstrumentation.v(str, str2, th);
                break;
            case 3:
                LogInstrumentation.d(str, str2, th);
                break;
            case 4:
                LogInstrumentation.i(str, str2, th);
                break;
            case RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT /* 5 */:
                LogInstrumentation.w(str, str2, th);
                break;
            case RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM /* 6 */:
                LogInstrumentation.e(str, str2, th);
                break;
            case RecyclerViewConstants.PRICE_CHANGE_ITEM /* 7 */:
                Log.wtf(str, str2, th);
                break;
        }
    }
}
