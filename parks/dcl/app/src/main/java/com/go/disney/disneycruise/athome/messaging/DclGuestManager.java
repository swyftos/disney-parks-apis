package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import com.disney.messaging.mobile.android.lib.hook.UmConfigurationHolder;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.manager.UMListSearchFilter;
import com.disney.messaging.mobile.android.lib.manager.UmGuestManager;
import com.disney.messaging.mobile.android.lib.manager.UmListManager;
import com.disney.messaging.mobile.android.lib.manager.UmManagerProvider;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.model.guest.Subscription;
import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.disney.messaging.mobile.android.lib.model.list.BuListPage;
import com.disney.messaging.mobile.android.lib.util.AddressBuilder;
import com.disney.messaging.mobile.android.lib.webService.session.NoSessionException;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.um.DclSubscriptionListsListener;
import com.go.disney.disneycruise.athome.utils.UMUtils;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class DclGuestManager {
    private static final String SWIDS = "SWIDS";
    private static final String UM_PREFERENCES = "um_preferences";
    private final Context context;
    private final FcmTokenData fcmTokenData;
    private final DclSubscriptionListsListener subscriptionListsListener;
    private final Set<String> swids;
    private final UmGuestManager umGuestManager;
    private final UmListManager umListManager;

    public interface ExecutionCallback {
        void completed();
    }

    @Inject
    public DclGuestManager(Context context, DclSubscriptionListsListener subscriptionListsListener, FcmTokenData fcmTokenData) {
        UmContextHolder.setContext(context);
        this.umGuestManager = UmManagerProvider.getUmGuestManager();
        this.umListManager = UmManagerProvider.getUmListManager();
        this.swids = new HashSet(context.getSharedPreferences(UM_PREFERENCES, 0).getStringSet(SWIDS, new HashSet()));
        this.context = context;
        this.subscriptionListsListener = subscriptionListsListener;
        this.fcmTokenData = fcmTokenData;
    }

    public Future<Void> enableList(String swid, String listId) throws Exception {
        return setListStatus(swid, listId, true);
    }

    public Future<Void> disableList(String swid, String listId) throws Exception {
        return setListStatus(swid, listId, false);
    }

    private Future<Void> setListStatus(String swid, final String listId, final boolean enable) throws Exception {
        Guest guestCheckAndSelectGuest = checkAndSelectGuest(swid);
        SettableFutureCallback settableFutureCallback = new SettableFutureCallback();
        String id = guestCheckAndSelectGuest.getCurrentGcmProfile().getId();
        if (enable) {
            this.umGuestManager.enableDeliveryProfileMembershipListForGuestId(id, listId, settableFutureCallback);
        } else {
            this.umGuestManager.disableDeliveryProfileMembershipListForGuestId(id, listId, settableFutureCallback);
        }
        return settableFutureCallback.getFuture();
    }

    public Future<BuListPage> fetchAllListData(String swid, int offset, String tag, boolean includeBuProperties) throws Exception {
        Guest guestCheckAndSelectGuest = checkAndSelectGuest(swid);
        SettableFuture<BuListPage> settableFutureCreate = SettableFuture.create();
        fetchAllListDataRecursive(offset, tag, includeBuProperties, Lists.newArrayList(), guestCheckAndSelectGuest, settableFutureCreate);
        return settableFutureCreate;
    }

    public Future<BuList> fetchListData(String swid, String listId) throws Exception {
        final Guest guestCheckAndSelectGuest = checkAndSelectGuest(swid);
        SettableFuture settableFutureCreate = SettableFuture.create();
        this.umListManager.fetchListsById(listId, new SettableFutureCallback<BuList>(settableFutureCreate) { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.1
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.go.disney.disneycruise.athome.messaging.SettableFutureCallback, com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(BuList buList) {
                Guest guest;
                Subscription membership;
                if (buList != null && (guest = guestCheckAndSelectGuest) != null && guest.getCurrentGcmProfile() != null && (membership = guestCheckAndSelectGuest.getCurrentGcmProfile().getMembership(buList.getExternalId())) != null) {
                    buList.setEnabled(membership.isEnabled());
                }
                this.future.set((T) buList);
            }
        });
        return settableFutureCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAllListDataRecursive(final int offset, final String tag, final boolean includeBuProperties, final List<BuList> lists, final Guest guest, SettableFuture<BuListPage> future) {
        fetchListData(offset, tag, includeBuProperties, new SettableFutureCallback<BuListPage>(future) { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.go.disney.disneycruise.athome.messaging.SettableFutureCallback, com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(BuListPage buListPage) {
                List<BuList> lists2 = buListPage.getLists();
                if (lists2 != null) {
                    Guest guest2 = guest;
                    if (guest2 != null && guest2.getCurrentGcmProfile() != null) {
                        DeliveryProfile currentGcmProfile = guest.getCurrentGcmProfile();
                        for (BuList buList : lists2) {
                            Subscription membership = currentGcmProfile.getMembership(buList.getExternalId());
                            if (membership != null) {
                                buList.setEnabled(membership.isEnabled());
                            }
                        }
                    }
                    lists.addAll(lists2);
                }
                if (buListPage.hasMore()) {
                    DclGuestManager.this.fetchAllListDataRecursive(offset + 1000, tag, includeBuProperties, lists, guest, this.future);
                    return;
                }
                BuListPage buListPage2 = new BuListPage();
                buListPage2.setLists(lists);
                this.future.set((T) buListPage2);
            }
        });
    }

    public void fetchAllListDataAsync(String swid, final String tag, final boolean includeBuProperties, final Callback<List<BuList>> callback) {
        checkAndSelectGuestAsync(swid, new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.3
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Guest ignore) {
                DclGuestManager.this.fetchAllListDataRecursiveAsync(0, tag, includeBuProperties, Lists.newArrayList(), callback);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure - checkAndSelectGuest ");
                sb.append(ex != null ? ex.getMessage() : "");
                DLog.e(sb.toString(), new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAllListDataRecursiveAsync(final int offset, final String tag, final boolean includeBuProperties, final List<BuList> lists, final Callback<List<BuList>> callback) {
        fetchListData(offset, tag, includeBuProperties, new Callback<BuListPage>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.4
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(BuListPage result) {
                if (result.getLists() != null) {
                    lists.addAll(result.getLists());
                }
                if (result.hasMore()) {
                    DclGuestManager.this.fetchAllListDataRecursiveAsync(offset + 1000, tag, includeBuProperties, lists, callback);
                } else {
                    callback.onSuccess(lists);
                }
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                callback.onFailure(ex);
            }
        });
    }

    private void fetchListData(int offset, String tag, boolean includeBuProperties, Callback<BuListPage> umCallback) {
        UMListSearchFilter.Builder builderIncludeBuProps = new UMListSearchFilter.Builder().offset(offset).limit(1000).includeBuProps(includeBuProperties);
        if (tag != null) {
            builderIncludeBuProps.tag(tag);
        }
        this.umListManager.fetchListDataFiltered(builderIncludeBuProps.build(), umCallback);
    }

    public void unsubscribeCurrentGuest(final ExecutionCallback callback) {
        final CopyOnWriteArrayList<String> copyOnWriteArrayListNewCopyOnWriteArrayList = Lists.newCopyOnWriteArrayList(this.swids);
        if (copyOnWriteArrayListNewCopyOnWriteArrayList.isEmpty()) {
            callback.completed();
            return;
        }
        for (final String str : copyOnWriteArrayListNewCopyOnWriteArrayList) {
            unsubscribeGuest(str, new ExecutionCallback() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager$$ExternalSyntheticLambda2
                @Override // com.go.disney.disneycruise.athome.messaging.DclGuestManager.ExecutionCallback
                public final void completed() {
                    DclGuestManager.$r8$lambda$orJ9qIihvznWRxDpjLHbCLmAtck(copyOnWriteArrayListNewCopyOnWriteArrayList, str, callback);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$orJ9qIihvznWRxDpjLHbCLmAtck(List list, String str, ExecutionCallback executionCallback) {
        list.remove(str);
        if (list.isEmpty()) {
            executionCallback.completed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsubscribeGuest(final String id, final ExecutionCallback callback) {
        if (checkPlayServices()) {
            this.umGuestManager.selectGuest(Strings.isNullOrEmpty(id) ? getAnonymousId() : id, new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.5
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(Guest result) {
                    DeliveryProfile currentGcmProfile = result.getCurrentGcmProfile();
                    if (currentGcmProfile == null) {
                        DLog.d("onFailure: unsubscribeGuest", new Object[0]);
                        callback.completed();
                    } else {
                        DclGuestManager.this.umGuestManager.disableProfile(currentGcmProfile.getId(), new Callback<Void>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.5.1
                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onSuccess(Void result2) {
                                DLog.d("onSuccess: unsubscribeGuest", new Object[0]);
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                DclGuestManager.this.handleSwid(id, false);
                                callback.completed();
                            }

                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onFailure(UmError ex) {
                                DLog.d("onFailure: unsubscribeGuest", new Object[0]);
                                callback.completed();
                            }
                        });
                    }
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError ex) {
                    callback.completed();
                }
            });
        }
    }

    private Guest checkAndSelectGuest(String swid) throws Exception {
        SettableFutureCallback settableFutureCallback = new SettableFutureCallback();
        checkAndSelectGuestAsync(swid, settableFutureCallback);
        return (Guest) UMUtils.INSTANCE.unwrapResult(settableFutureCallback.getFuture());
    }

    private void checkAndSelectGuestAsync(final String swid, final Callback<Guest> guestCallback) {
        if (!checkPlayServices()) {
            guestCallback.onFailure(new UmError(new Exception("No Play Services on device")));
        }
        try {
            this.umGuestManager.getGuest(new AnonymousClass6(swid, guestCallback));
        } catch (NoSessionException unused) {
            selectGuestAsync(swid, guestCallback);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.messaging.DclGuestManager$6, reason: invalid class name */
    class AnonymousClass6 implements Callback<Guest> {
        final /* synthetic */ Callback val$guestCallback;
        final /* synthetic */ String val$swid;

        AnonymousClass6(final String val$swid, final Callback val$guestCallback) {
            this.val$swid = val$swid;
            this.val$guestCallback = val$guestCallback;
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onSuccess(Guest guest) {
            if (!guest.getExternalId().equals(this.val$swid) && (!Strings.isNullOrEmpty(this.val$swid) || !guest.getExternalId().equals(DclGuestManager.this.getAnonymousId()))) {
                DclGuestManager dclGuestManager = DclGuestManager.this;
                String externalId = guest.getExternalId();
                final String str = this.val$swid;
                final Callback callback = this.val$guestCallback;
                dclGuestManager.unsubscribeGuest(externalId, new ExecutionCallback() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager$6$$ExternalSyntheticLambda0
                    @Override // com.go.disney.disneycruise.athome.messaging.DclGuestManager.ExecutionCallback
                    public final void completed() {
                        this.f$0.lambda$onSuccess$0(str, callback);
                    }
                });
                return;
            }
            this.val$guestCallback.onSuccess(guest);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(String str, Callback callback) {
            DclGuestManager.this.selectGuestAsync(str, callback);
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onFailure(UmError ex) {
            if (ex instanceof NoSessionException) {
                DclGuestManager.this.selectGuestAsync(this.val$swid, this.val$guestCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectGuestAsync(String swid, final Callback<Guest> guestCallback) {
        Callback<Guest> callback = new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.7
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Guest result) {
                if (result != null) {
                    guestCallback.onSuccess(result);
                } else {
                    guestCallback.onFailure(new UmError(new Exception("Not able to get or register guest")));
                }
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                guestCallback.onFailure(ex);
            }
        };
        if (Strings.isNullOrEmpty(swid)) {
            selectAnonymousGuestAsync(callback);
        } else {
            selectSwidGuestAsync(swid, callback);
        }
    }

    private void selectAnonymousGuestAsync(final Callback<Guest> callback) {
        if (checkPlayServices()) {
            this.umGuestManager.selectGuest(getAnonymousId(), new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.8
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(Guest guest) {
                    callback.onSuccess(guest);
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError ex) {
                    DLog.d("onFailure: selectGuestById", ex);
                    DclGuestManager.this.umGuestManager.registerGuestById(DclGuestManager.this.getAnonymousId(), callback);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.messaging.DclGuestManager$9, reason: invalid class name */
    class AnonymousClass9 implements Callback<Guest> {
        final /* synthetic */ Callback val$callback;
        final /* synthetic */ String val$swid;

        AnonymousClass9(final Callback val$callback, final String val$swid) {
            this.val$callback = val$callback;
            this.val$swid = val$swid;
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onSuccess(final Guest guest) {
            DLog.d("guest selected", new Object[0]);
            this.val$callback.onSuccess(guest);
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onFailure(UmError ex) {
            DLog.d("onFailure: selectGuestById", new Object[0]);
            DclGuestManager.this.umGuestManager.registerGuestWithSwid(this.val$swid, new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.9.1
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(Guest result) {
                    DclGuestManager.this.umGuestManager.selectGuest(AnonymousClass9.this.val$swid, new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.9.1.1
                        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                        public void onSuccess(final Guest guest) {
                            DLog.d("guest selected after registration.", new Object[0]);
                            AnonymousClass9.this.val$callback.onSuccess(guest);
                        }

                        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                        public void onFailure(UmError ex2) {
                            DLog.d("onFailure: select guest after registration.", new Object[0]);
                            AnonymousClass9.this.val$callback.onFailure(ex2);
                        }
                    });
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError ex2) {
                    DLog.d("onFailure: register guest with swid.", new Object[0]);
                    AnonymousClass9.this.val$callback.onFailure(ex2);
                }
            });
        }
    }

    private void selectSwidGuestAsync(final String swid, final Callback<Guest> callback) {
        if (checkPlayServices()) {
            this.umGuestManager.selectGuest(swid, new AnonymousClass9(callback, swid));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleSwid(String swid, boolean add) {
        try {
            if (add) {
                this.swids.add(swid);
            } else {
                this.swids.remove(swid);
            }
            this.context.getSharedPreferences(UM_PREFERENCES, 0).edit().putStringSet(SWIDS, this.swids).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeSwidToRecipientLists$1(final String str, final List list) {
        checkAndSelectGuestAsync(str, new Callback<Guest>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.10
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(final Guest guest) {
                DeliveryProfile currentGcmProfile = guest.getCurrentGcmProfile();
                if (currentGcmProfile != null) {
                    if (currentGcmProfile.isEnabled()) {
                        DclGuestManager.this.handleSwid(str, true);
                        DclGuestManager.this.updateSubscriptions(guest, list);
                    } else {
                        DclGuestManager.this.umGuestManager.enableProfile(currentGcmProfile.getId(), new Callback<Void>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.10.1
                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onSuccess(Void result) {
                                DLog.d("profile enabled", new Object[0]);
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                DclGuestManager.this.handleSwid(str, true);
                                AnonymousClass10 anonymousClass11 = AnonymousClass10.this;
                                DclGuestManager.this.updateSubscriptions(guest, list);
                            }

                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onFailure(UmError ex) {
                                DLog.d("onFailure: enableProfile ", new Object[0]);
                            }
                        });
                    }
                }
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure - checkAndSelectGuest ");
                sb.append(ex != null ? ex.getMessage() : "");
                DLog.e(sb.toString(), new Object[0]);
            }
        });
    }

    public void subscribeSwidToRecipientLists(final String swid, final List<String> featureList) {
        unsubscribePreviousSwids(swid, new ExecutionCallback() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager$$ExternalSyntheticLambda1
            @Override // com.go.disney.disneycruise.athome.messaging.DclGuestManager.ExecutionCallback
            public final void completed() {
                this.f$0.lambda$subscribeSwidToRecipientLists$1(swid, featureList);
            }
        });
    }

    private void unsubscribePreviousSwids(String currentSwid, final ExecutionCallback callback) {
        final CopyOnWriteArrayList<String> copyOnWriteArrayListNewCopyOnWriteArrayList = Lists.newCopyOnWriteArrayList(this.swids);
        copyOnWriteArrayListNewCopyOnWriteArrayList.remove(currentSwid);
        if (copyOnWriteArrayListNewCopyOnWriteArrayList.isEmpty()) {
            callback.completed();
            return;
        }
        for (final String str : copyOnWriteArrayListNewCopyOnWriteArrayList) {
            unsubscribeGuest(str, new ExecutionCallback() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager$$ExternalSyntheticLambda0
                @Override // com.go.disney.disneycruise.athome.messaging.DclGuestManager.ExecutionCallback
                public final void completed() {
                    DclGuestManager.$r8$lambda$WIdypJKGodneJBAV97awWno4ox8(copyOnWriteArrayListNewCopyOnWriteArrayList, str, callback);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$WIdypJKGodneJBAV97awWno4ox8(List list, String str, ExecutionCallback executionCallback) {
        list.remove(str);
        if (list.isEmpty()) {
            executionCallback.completed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSubscriptions(Guest guest, final List<String> recipientList) {
        List<String> subscriptions = getSubscriptions(guest);
        DeliveryProfile currentGcmProfile = guest.getCurrentGcmProfile();
        for (String str : subscriptions) {
            DLog.d("active recipientLists: " + str, new Object[0]);
            if (!recipientList.contains(str)) {
                unsubscribeFromList(str);
            }
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : recipientList) {
            if (!subscriptions.contains(str2)) {
                arrayList.add(str2);
            }
        }
        if (currentGcmProfile != null) {
            subscribeToList(currentGcmProfile.getId(), arrayList, currentGcmProfile);
        }
        if (arrayList.isEmpty()) {
            notifyUpdatedSubscriptionLists(currentGcmProfile);
        }
    }

    private void subscribeToList(String profileId, final ArrayList<String> recipientList, final DeliveryProfile gcmProfile) {
        if (recipientList.isEmpty()) {
            return;
        }
        this.umGuestManager.bulkSubscribeDeliveryProfileToLists(profileId, recipientList, new Callback<Void>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.11
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void result) {
                DLog.d("Just subscribed to: " + recipientList.toString(), new Object[0]);
                DclGuestManager.this.notifyUpdatedSubscriptionLists(gcmProfile);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure - subscribeToList(): ");
                sb.append(ex != null ? ex.getMessage() : "");
                DLog.e(sb.toString(), new Object[0]);
            }
        });
    }

    private void unsubscribeFromList(final String listId) {
        DLog.d("Unsubscribing from: " + listId, new Object[0]);
        this.umGuestManager.unsubscribeFromList(listId, new Callback<Void>() { // from class: com.go.disney.disneycruise.athome.messaging.DclGuestManager.12
            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onSuccess(Void result) {
                DLog.d("Just unsubscribed to: " + listId, new Object[0]);
            }

            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
            public void onFailure(UmError ex) {
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure - unsubscribeFromList(): ");
                sb.append(ex != null ? ex.getMessage() : "");
                DLog.e(sb.toString(), new Object[0]);
            }
        });
    }

    private List<String> getSubscriptions(Guest guest) {
        DeliveryProfile currentGcmProfile;
        ArrayList arrayList = new ArrayList();
        if (guest != null && (currentGcmProfile = guest.getCurrentGcmProfile()) != null) {
            if (currentGcmProfile.getAddress().getAttributes().get(AddressBuilder.Attr.applicationId.name()).equals(UmConfigurationHolder.getUmConfigurationProvider().getAppId())) {
                Iterator<Subscription> it = currentGcmProfile.getMemberships().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getRecipientListId());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAnonymousId() {
        return this.fcmTokenData.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUpdatedSubscriptionLists(DeliveryProfile gcmProfile) {
        List<Subscription> memberships;
        if (gcmProfile == null || this.subscriptionListsListener == null || (memberships = gcmProfile.getMemberships()) == null || memberships.isEmpty()) {
            return;
        }
        this.subscriptionListsListener.onResult(memberships);
    }

    protected boolean checkPlayServices() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(this.context);
        if (iIsGooglePlayServicesAvailable == 0) {
            return true;
        }
        if (!googleApiAvailability.isUserResolvableError(iIsGooglePlayServicesAvailable)) {
            DLog.i("This device is not supported for Google Play Services", new Object[0]);
        }
        return false;
    }
}
