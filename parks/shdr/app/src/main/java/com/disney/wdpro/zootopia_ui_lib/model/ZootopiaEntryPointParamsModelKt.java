package com.disney.wdpro.zootopia_ui_lib.model;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"parsingEntryPoint", "Lcom/disney/wdpro/zootopia_ui_lib/model/TicketListEntryPointData;", "data", "", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaEntryPointParamsModelKt {
    public static final TicketListEntryPointData parsingEntryPoint(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            EntryPointBaseData entryPointBaseData = (EntryPointBaseData) new Gson().fromJson(data, new TypeToken<EntryPointBaseData<TicketListEntryPointData>>() { // from class: com.disney.wdpro.zootopia_ui_lib.model.ZootopiaEntryPointParamsModelKt$parsingEntryPoint$type$1
            }.getType());
            if (entryPointBaseData != null) {
                return (TicketListEntryPointData) entryPointBaseData.getData();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
