package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.google.common.base.Strings;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class DclUnifyMessagingImpl implements DclUnifyMessaging {
    private final ConfigurationManager configurationManager;
    private final Context context;
    private final DclGuestManager guestManager;

    public static /* synthetic */ void $r8$lambda$e1Oq9v4vqvUCZWsZhVmzI6WYDN8() {
    }

    @Inject
    public DclUnifyMessagingImpl(ConfigurationManager configurationManager, DclGuestManager guestManager, Context context) {
        this.configurationManager = configurationManager;
        this.guestManager = guestManager;
        this.context = context;
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public Collection<SubscriptionList> fetchAllListDataByTag(String swid, String tag, boolean includeProperties) throws Exception {
        UMUtils uMUtils = UMUtils.INSTANCE;
        return uMUtils.buListsToSubscriptionLists(((BuListPage) uMUtils.unwrapResult(this.guestManager.fetchAllListData(swid, 0, tag, includeProperties))).getLists());
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public SubscriptionList fetchListData(String swid, String listId) throws Exception {
        UMUtils uMUtils = UMUtils.INSTANCE;
        return uMUtils.buListToSubscriptionList((BuList) uMUtils.unwrapResult(this.guestManager.fetchListData(swid, listId)));
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public void enableList(String swid, String listId, String name) throws Exception {
        UMUtils.INSTANCE.unwrapResult(this.guestManager.enableList(swid, listId));
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public void disableList(String swid, String listId) throws Exception {
        UMUtils.INSTANCE.unwrapResult(this.guestManager.disableList(swid, listId));
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public void subscribeToSwidRecipientLists(final String swid) {
        if (Strings.isNullOrEmpty(swid)) {
            return;
        }
        this.guestManager.fetchAllListDataAsync(swid, this.context.getString(R.string.umSwidTag), false, new Callback<List<BuList>>() { // from class: com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl.1
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(List<BuList> result) {
                DclUnifyMessagingImpl.this.guestManager.subscribeSwidToRecipientLists(swid, UMUtils.INSTANCE.buListsToExternalIdLists(result));
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure - fetchAllListDataAsync (umSwidTag) ");
                sb.append(ex != null ? ex.getMessage() : "");
                DLog.e(sb.toString(), new Object[0]);
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.messaging.DclUnifyMessaging
    public void unsubscribeSwid() {
        this.guestManager.unsubscribeCurrentGuest(new DclGuestManager.ExecutionCallback() { // from class: com.go.disney.disneycruise.athome.messaging.DclUnifyMessagingImpl$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.athome.messaging.DclGuestManager.ExecutionCallback
            public final void completed() {
                DclUnifyMessagingImpl.$r8$lambda$e1Oq9v4vqvUCZWsZhVmzI6WYDN8();
            }
        });
    }
}
