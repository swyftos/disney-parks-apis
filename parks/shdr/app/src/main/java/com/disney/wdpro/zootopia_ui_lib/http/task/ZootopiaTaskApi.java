package com.disney.wdpro.zootopia_ui_lib.http.task;

import com.disney.wdpro.zootopia_ui_lib.model.requestparams.ZootopiaReportTaskRequestParams;
import com.disney.wdpro.zootopia_ui_lib.model.task.ZootopiaReportTaskResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApi;", "", "reportTask", "Lcom/disney/wdpro/zootopia_ui_lib/model/task/ZootopiaReportTaskResponse;", "params", "Lcom/disney/wdpro/zootopia_ui_lib/model/requestparams/ZootopiaReportTaskRequestParams;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ZootopiaTaskApi {
    ZootopiaReportTaskResponse reportTask(ZootopiaReportTaskRequestParams params);
}
