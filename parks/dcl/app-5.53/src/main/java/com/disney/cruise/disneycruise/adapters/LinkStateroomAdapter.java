package com.disney.cruise.disneycruise.adapters;

import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomUnderThirteenDelegate;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkStateroomAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010\u0015R0\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030=0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "atHomeToOnboardLoginData", "Lcom/go/disney/disneycruise/settings/ShipTimeCache;", "shipTimeCache", "Lkotlin/Function0;", "", "onChangeNetwork", "<init>", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;Lcom/go/disney/disneycruise/settings/ShipTimeCache;Lkotlin/jvm/functions/Function0;)V", "prePopulateIfThereIsSavedData", "()V", "showUnderThirteenErrorComponent", "showMandatoryComponents", "Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$OnFormStateChangeListener;", "listener", "setOnFormStateChangeListener", "(Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$OnFormStateChangeListener;)V", "Ljava/util/Calendar;", "getDefaultDate", "()Ljava/util/Calendar;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "birthDate", "Ljava/util/Calendar;", "getBirthDate", "setBirthDate", "(Ljava/util/Calendar;)V", "", "firstName", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "lastName", "getLastName", "setLastName", "", "stateroom", "J", "getStateroom", "()J", "setStateroom", "(J)V", "", "completedForm", "Z", "getCompletedForm", "()Z", "setCompletedForm", "(Z)V", "Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$OnFormStateChangeListener;", "getListener", "()Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$OnFormStateChangeListener;", "setListener", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "getDelegatesMap", "()Landroidx/collection/SparseArrayCompat;", "setDelegatesMap", "(Landroidx/collection/SparseArrayCompat;)V", "LinkStateroomViewType", "OnFormStateChangeListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LinkStateroomAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    private final AtHomeToOnboardLoginData atHomeToOnboardLoginData;
    private Calendar birthDate;
    private boolean completedForm;
    private SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap;
    private String firstName;
    private String lastName;
    private OnFormStateChangeListener listener;
    private final RemoteConfig remoteConfig;
    private long stateroom;

    /* JADX INFO: compiled from: LinkStateroomAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$LinkStateroomViewType;", "", "<init>", "(Ljava/lang/String;I)V", "LINK_STATEROOM_HEADER", "LINK_STATEROOM_UNDER_THIRTEEN", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum LinkStateroomViewType {
        LINK_STATEROOM_HEADER,
        LINK_STATEROOM_UNDER_THIRTEEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: LinkStateroomAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH&J\b\u0010\u000b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter$OnFormStateChangeListener;", "", "onFormFieldSelected", "", "onFormStateChanged", "completed", "", "onHandledException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onViewClickListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnFormStateChangeListener {
        void onFormFieldSelected();

        void onFormStateChanged(boolean completed);

        void onHandledException(Exception e);

        void onViewClickListener();
    }

    public LinkStateroomAdapter(RemoteConfig remoteConfig, AtHomeToOnboardLoginData atHomeToOnboardLoginData, ShipTimeCache shipTimeCache, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(shipTimeCache, "shipTimeCache");
        Intrinsics.checkNotNullParameter(function0, "onChangeNetwork");
        this.remoteConfig = remoteConfig;
        this.atHomeToOnboardLoginData = atHomeToOnboardLoginData;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, (DefaultConstructorMarker) null);
        this.delegatesMap = sparseArrayCompat;
        sparseArrayCompat.put(LinkStateroomViewType.LINK_STATEROOM_HEADER.ordinal(), new LinkStateroomHeaderDelegate(getDefaultDate(), remoteConfig.isShipSpecificWiFiEnabled(), shipTimeCache.formattedCurrentShipName(), function0, new LinkStateroomHeaderDelegate.OnInteractionListener() { // from class: com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.1
            @Override // com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate.OnInteractionListener
            public void onBirthDateSet(Calendar birthDate) {
                Intrinsics.checkNotNullParameter(birthDate, "birthDate");
                LinkStateroomAdapter.this.setBirthDate(birthDate);
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate.OnInteractionListener
            public void onFormFieldSelected() {
                OnFormStateChangeListener listener = LinkStateroomAdapter.this.getListener();
                if (listener != null) {
                    listener.onFormFieldSelected();
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate.OnInteractionListener
            public void onFormStateChanged(String firstName, String lastName, long stateroom, boolean completed) {
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                LinkStateroomAdapter.this.setFirstName(firstName);
                LinkStateroomAdapter.this.setLastName(lastName);
                LinkStateroomAdapter.this.setStateroom(stateroom);
                LinkStateroomAdapter.this.setCompletedForm(completed);
                OnFormStateChangeListener listener = LinkStateroomAdapter.this.getListener();
                if (listener != null) {
                    listener.onFormStateChanged(completed);
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate.OnInteractionListener
            public void onHandledException(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                OnFormStateChangeListener listener = LinkStateroomAdapter.this.getListener();
                if (listener != null) {
                    listener.onHandledException(e);
                }
            }
        }));
        this.delegatesMap.put(LinkStateroomViewType.LINK_STATEROOM_UNDER_THIRTEEN.ordinal(), new LinkStateroomUnderThirteenDelegate(new LinkStateroomUnderThirteenDelegate.OnInteractionListener() { // from class: com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.2
            @Override // com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomUnderThirteenDelegate.OnInteractionListener
            public void onViewClickListener() {
                OnFormStateChangeListener listener = LinkStateroomAdapter.this.getListener();
                if (listener != null) {
                    listener.onViewClickListener();
                }
            }
        }));
        showMandatoryComponents();
    }

    public final Calendar getBirthDate() {
        return this.birthDate;
    }

    public final void setBirthDate(Calendar calendar) {
        this.birthDate = calendar;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final long getStateroom() {
        return this.stateroom;
    }

    public final void setStateroom(long j) {
        this.stateroom = j;
    }

    public final void setCompletedForm(boolean z) {
        this.completedForm = z;
    }

    public final OnFormStateChangeListener getListener() {
        return this.listener;
    }

    public final void prePopulateIfThereIsSavedData() {
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = this.atHomeToOnboardLoginData;
        if (atHomeToOnboardLoginData != null) {
            this.delegateAdapters.putAll(this.delegatesMap);
            Calendar calendarCreateCalendar = OnBoardDateUtils.createCalendar(atHomeToOnboardLoginData.getDateOfBirth());
            this.birthDate = calendarCreateCalendar;
            setItemAndNotify(new LinkStateroomHeaderRM(calendarCreateCalendar, atHomeToOnboardLoginData));
            return;
        }
        showMandatoryComponents();
    }

    public final void showUnderThirteenErrorComponent() {
        setItemsAndNotify(CollectionsKt.mutableListOf(new RecyclerViewType[]{new LinkStateroomHeaderRM(this.birthDate, null, 2, null), new LinkStateroomUnderThirteenRM()}));
    }

    public final void showMandatoryComponents() {
        this.delegateAdapters.putAll(this.delegatesMap);
        setItemAndNotify(new LinkStateroomHeaderRM(this.birthDate, null, 2, null));
    }

    public final void setOnFormStateChangeListener(OnFormStateChangeListener listener) {
        this.listener = listener;
    }

    public final Calendar getDefaultDate() {
        Calendar currentCalendarNoTime = OnBoardDateUtils.getCurrentCalendarNoTime();
        currentCalendarNoTime.add(1, (int) (-this.remoteConfig.getChatBirthdayDefaultYearsAgo()));
        return currentCalendarNoTime;
    }
}
