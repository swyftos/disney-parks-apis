package com.disney.cruise.disneycruise.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.managers.VirtualGuestServicesContactMapper;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualGuestServicesDatabaseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/VirtualGuestServicesDatabaseHandler;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "guestServicesInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;", "chatDatabase", "Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;", "operation", "Lcom/disney/cruise/disneycruise/manager/VirtualGuestServicesDatabaseHandler$OPERATION;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo;Lcom/go/disney/disneycruise/chat/data/database/ChatDatabase;Lcom/disney/cruise/disneycruise/manager/VirtualGuestServicesDatabaseHandler$OPERATION;)V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeVirtualGuestServicesInfo", "", "deleteVirtualGuestServices", "OPERATION", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class VirtualGuestServicesDatabaseHandler extends DatabaseHandler<Boolean> {
    private final ChatDatabase chatDatabase;
    private final VirtualGuestServicesInfo guestServicesInfo;
    private final OPERATION operation;

    /* JADX INFO: compiled from: VirtualGuestServicesDatabaseHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/VirtualGuestServicesDatabaseHandler$OPERATION;", "", "<init>", "(Ljava/lang/String;I)V", "STORE", "REMOVE", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum OPERATION {
        STORE,
        REMOVE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: VirtualGuestServicesDatabaseHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OPERATION.values().length];
            try {
                iArr[OPERATION.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OPERATION.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualGuestServicesDatabaseHandler(VirtualGuestServicesInfo virtualGuestServicesInfo, ChatDatabase chatDatabase, OPERATION operation) {
        super(false, null, 3, null);
        Intrinsics.checkNotNullParameter(chatDatabase, "chatDatabase");
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.guestServicesInfo = virtualGuestServicesInfo;
        this.chatDatabase = chatDatabase;
        this.operation = operation;
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.operation.ordinal()];
        if (i == 1) {
            storeVirtualGuestServicesInfo();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            deleteVirtualGuestServices();
        }
        return Boxing.boxBoolean(true);
    }

    private final void storeVirtualGuestServicesInfo() {
        VirtualGuestServicesInfo virtualGuestServicesInfo = this.guestServicesInfo;
        if (virtualGuestServicesInfo != null) {
            VirtualGuestServicesContactMapper virtualGuestServicesContactMapper = new VirtualGuestServicesContactMapper();
            String json = GsonInstrumentation.toJson(new Gson(), virtualGuestServicesInfo);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            this.chatDatabase.virtualDeskContactDao().insertTemplate(virtualGuestServicesContactMapper.getTemplate(json));
        }
    }

    private final void deleteVirtualGuestServices() {
        this.chatDatabase.virtualDeskContactDao().deleteTemplates();
    }
}
