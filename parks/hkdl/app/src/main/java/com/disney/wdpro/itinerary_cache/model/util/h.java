package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class h extends c {
    public static String a(AccessClassificationType accessClassificationType) {
        if (accessClassificationType == null) {
            return null;
        }
        return accessClassificationType.name();
    }

    public static String b(Avatar avatar) {
        return avatar == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), avatar);
    }

    public static String c(List<GuestDTO.EmailDTO> list) {
        if (list == null) {
            return C4Constants.LogDomain.DEFAULT;
        }
        return list.isEmpty() ? "[]" : c.encryptionHelper.a(GsonInstrumentation.toJson(new Gson(), list));
    }

    public static String d(GroupClassificationType groupClassificationType) {
        if (groupClassificationType == null) {
            return null;
        }
        return groupClassificationType.name();
    }

    public static String e(List<GuestDTO.PhoneDTO> list) {
        if (list == null) {
            return C4Constants.LogDomain.DEFAULT;
        }
        return list.isEmpty() ? "[]" : c.encryptionHelper.a(GsonInstrumentation.toJson(new Gson(), list));
    }
}
