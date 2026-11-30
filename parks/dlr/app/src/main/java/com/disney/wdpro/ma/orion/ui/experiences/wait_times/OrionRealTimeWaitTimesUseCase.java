package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import androidx.lifecycle.m0;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "", "Landroidx/lifecycle/m0;", "", "", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "receiveWaitTimes", "()Landroidx/lifecycle/m0;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionRealTimeWaitTimesUseCase {
    @NotNull
    m0<Map<String, WaitTimeInfo>> receiveWaitTimes();
}
