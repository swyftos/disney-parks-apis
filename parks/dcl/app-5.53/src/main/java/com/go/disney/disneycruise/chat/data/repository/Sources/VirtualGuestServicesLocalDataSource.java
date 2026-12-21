package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.managers.VirtualGuestServicesContactMapper;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.google.gson.JsonArray;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualGuestServicesLocalDataSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/Sources/VirtualGuestServicesLocalDataSource;", "", "chatDatabase", "Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "dbExceptionHandler", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/DatabaseExceptionHandler;", "getVirtualGuestServicesInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "insertTemplate", "", "template", "Lcom/go/disney/disneycruise/onboard/data/futurecruisecontent/model/Template;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualGuestServicesLocalDataSource {
    private final ChatDatabase chatDatabase;
    private final DatabaseExceptionHandler dbExceptionHandler;

    @Inject
    public VirtualGuestServicesLocalDataSource(ChatDatabase chatDatabase, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(chatDatabase, "chatDatabase");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        this.chatDatabase = chatDatabase;
        this.dbExceptionHandler = new DatabaseExceptionHandler("VirtualGuestServicesLocalDS", chatMetricsAnalytics);
    }

    public final VirtualGuestServicesInfo getVirtualGuestServicesInfo() {
        return (VirtualGuestServicesInfo) this.dbExceptionHandler.querySafely("getVirtualGuestServicesInfo", new Callable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return VirtualGuestServicesLocalDataSource.getVirtualGuestServicesInfo$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VirtualGuestServicesInfo getVirtualGuestServicesInfo$lambda$1(VirtualGuestServicesLocalDataSource virtualGuestServicesLocalDataSource) {
        Template template = virtualGuestServicesLocalDataSource.chatDatabase.virtualDeskContactDao().getTemplate("virtual_guest_services_contact");
        if (template == null) {
            return null;
        }
        VirtualGuestServicesContactMapper virtualGuestServicesContactMapper = new VirtualGuestServicesContactMapper();
        JsonArray sections = template.getSections();
        Intrinsics.checkNotNullExpressionValue(sections, "getSections(...)");
        return virtualGuestServicesContactMapper.getVirtualGuestServicesInfo(sections);
    }

    public final void insertTemplate(final Template template) {
        Intrinsics.checkNotNullParameter(template, "template");
        this.dbExceptionHandler.runSafely("insertTemplate", new Runnable() { // from class: com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VirtualGuestServicesLocalDataSource.insertTemplate$lambda$2(this.f$0, template);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insertTemplate$lambda$2(VirtualGuestServicesLocalDataSource virtualGuestServicesLocalDataSource, Template template) {
        virtualGuestServicesLocalDataSource.chatDatabase.virtualDeskContactDao().insertTemplate(template);
    }
}
