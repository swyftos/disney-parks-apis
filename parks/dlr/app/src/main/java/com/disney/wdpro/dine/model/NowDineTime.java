package com.disney.wdpro.dine.model;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/model/NowDineTime;", "Lcom/disney/wdpro/dine/model/DineTime;", "<init>", "()V", "", "getMinutes", "()I", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "", "getFormattedTime", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "getTimeType", "getHourOfDay", "getTimeTypeValue", "(Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Ljava/util/Calendar;", "getCalendarTime", "()Ljava/util/Calendar;", "", "isValidAtTime", "(Ljava/util/Calendar;)Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NowDineTime implements DineTime {
    @Override // com.disney.wdpro.dine.model.DineTime
    @Nullable
    public Calendar getCalendarTime() {
        return null;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    @NotNull
    public String getFormattedTime(@Nullable Context context, @Nullable x time) {
        return "";
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getHourOfDay() {
        return 0;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getMinutes() {
        return 0;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getTimeType() {
        return 2;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    @NotNull
    public String getTimeTypeValue(@Nullable x time) {
        return "";
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public boolean isValidAtTime(@Nullable Calendar time) {
        return true;
    }
}
