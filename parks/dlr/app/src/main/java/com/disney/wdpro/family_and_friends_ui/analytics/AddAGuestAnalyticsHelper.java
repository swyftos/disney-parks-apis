package com.disney.wdpro.family_and_friends_ui.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.common.collect.q1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "fnfType", "fnfEntry", "", "partySize", "", "sendAddGuestClickedEvent", "(Ljava/lang/String;Ljava/lang/String;I)V", "sendAddConnectedGuestClickedEvent", "(Ljava/lang/String;I)V", "sendAddManualGuestClickedEvent", "(I)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "selectedOption", "sendConnectionMethodSelected", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "guestsList", "checkSelectedGuestsTypeForAnalytics", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddAGuestAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddAGuestAnalyticsHelper.kt\ncom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1788#2,4:76\n1788#2,4:80\n*S KotlinDebug\n*F\n+ 1 AddAGuestAnalyticsHelper.kt\ncom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper\n*L\n57#1:76,4\n58#1:80,4\n*E\n"})
public final class AddAGuestAnalyticsHelper {

    @NotNull
    private final k analyticsHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RadioButtonAdapter.OptionSelectedListener.SelectedOption.values().length];
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AddAGuestAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final void sendAddGuestClickedEvent(String fnfType, String fnfEntry, int partySize) {
        this.analyticsHelper.e(AnalyticsConstants.ACTION_ADD_GUEST_CONFIRM, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, q1.m(AnalyticsConstants.FAMILY_AND_FRIENDS_TYPE, fnfType), q1.m(AnalyticsConstants.ADD_GUEST_FNF_ENTRY, fnfEntry), q1.m(AnalyticsConstants.ADD_GUEST_PARTY_SIZE, String.valueOf(partySize))});
    }

    @NotNull
    public final String checkSelectedGuestsTypeForAnalytics(@NotNull List<? extends UIPerson> guestsList) {
        int i;
        Intrinsics.checkNotNullParameter(guestsList, "guestsList");
        List<? extends UIPerson> list = guestsList;
        boolean z = list instanceof Collection;
        int i2 = 0;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((((UIPerson) it.next()) instanceof UIManagedFriend) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if ((((UIPerson) it2.next()) instanceof UIRegisterFriend) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i <= 0 || i2 <= 0) {
            return (i <= 0 || i2 != 0) ? AnalyticsConstants.FAMILY_AND_FRIENDS_UNMANAGED : AnalyticsConstants.FAMILY_AND_FRIENDS_MANAGED;
        }
        return AnalyticsConstants.ADD_GUEST_BOTH;
    }

    public final void sendAddConnectedGuestClickedEvent(@Nullable String fnfType, int partySize) {
        sendAddGuestClickedEvent(fnfType, AnalyticsConstants.ADD_GUEST_CONNECTED, partySize);
    }

    public final void sendAddManualGuestClickedEvent(int partySize) {
        sendAddGuestClickedEvent(AnalyticsConstants.FAMILY_AND_FRIENDS_MANAGED, AnalyticsConstants.ADD_GUEST_MANUAL, partySize);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void sendConnectionMethodSelected(@NotNull RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        k kVar = this.analyticsHelper;
        int i = WhenMappings.$EnumSwitchMapping$0[selectedOption.ordinal()];
        if (i == 1) {
            str = AnalyticsConstants.ADD_GUEST_CONNECTED;
        } else if (i == 2) {
            str = AnalyticsConstants.ADD_GUEST_MANUAL;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = AnalyticsConstants.ADD_GUEST_SCAN;
        }
        kVar.e(AnalyticsConstants.ACTION_ADD_GUEST_CONNECTION_METHOD, new Map.Entry[]{com.disney.wdpro.profile_ui.AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY, q1.m(AnalyticsConstants.ADD_GUEST_FNF_ENTRY, str)});
    }
}
