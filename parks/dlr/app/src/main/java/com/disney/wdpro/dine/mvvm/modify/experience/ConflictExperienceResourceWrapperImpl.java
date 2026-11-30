package com.disney.wdpro.dine.mvvm.modify.experience;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapper;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", "facilityName", "Ljava/util/Calendar;", "selectedDateCalendar", "getConflictExperienceMessageSelection", "(Ljava/lang/String;Ljava/util/Calendar;)Ljava/lang/String;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictExperienceResourceWrapperImpl implements ConflictExperienceResourceWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final x time;

    @Inject
    public ConflictExperienceResourceWrapperImpl(@NotNull Context context, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.context = context;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.experience.ConflictExperienceResourceWrapper
    @NotNull
    public String getConflictExperienceMessageSelection(@NotNull String facilityName, @NotNull Calendar selectedDateCalendar) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(selectedDateCalendar, "selectedDateCalendar");
        Context context = this.context;
        String string = context.getString(R.string.dine_conflict_message_selection, facilityName, TimeExtensionsUtil.getShortTimeFormatterBasedOnSystemSettings(this.time, context).format(selectedDateCalendar.getTime()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
