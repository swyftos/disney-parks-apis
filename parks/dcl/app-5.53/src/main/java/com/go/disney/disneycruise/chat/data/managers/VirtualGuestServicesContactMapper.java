package com.go.disney.disneycruise.chat.data.managers;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualGuestServicesContactMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/managers/VirtualGuestServicesContactMapper;", "", "<init>", "()V", "getTemplate", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", "jsonDto", "", "getVirtualGuestServicesInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "section", "Lcom/google/gson/JsonArray;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nVirtualGuestServicesContactMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualGuestServicesContactMapper.kt\ncom/go/disney/disneycruise/chat/data/managers/VirtualGuestServicesContactMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class VirtualGuestServicesContactMapper {
    public final Template getTemplate(String jsonDto) {
        Intrinsics.checkNotNullParameter(jsonDto, "jsonDto");
        Template template = new Template();
        template.setId(10101);
        template.setName("virtual_guest_services_contact");
        template.setTitle("virtual_guest_services_contact");
        template.setCode("00000038");
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(jsonDto);
        template.setSections(jsonArray);
        return template;
    }

    public final VirtualGuestServicesInfo getVirtualGuestServicesInfo(JsonArray section) {
        Intrinsics.checkNotNullParameter(section, "section");
        return (VirtualGuestServicesInfo) GsonInstrumentation.fromJson(new Gson(), section.get(0).getAsString(), VirtualGuestServicesInfo.class);
    }
}
