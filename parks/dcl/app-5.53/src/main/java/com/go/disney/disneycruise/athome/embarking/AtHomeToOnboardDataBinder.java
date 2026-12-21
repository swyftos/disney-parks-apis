package com.go.disney.disneycruise.athome.embarking;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.embarking.PrePopulationErrorReasons;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AtHomeToOnboardDataBinder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\fH\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J*\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "", "atHomeToOnboardDataSource", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "<init>", "(Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;)V", AnalyticsConstants.KEY_SWID, "", "reservationListData", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "dateOfBirth", "saveProfileData", "", "saveReservationData", "validateData", "getClosestReservations", "", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", OnBoardMetricsAnalyticsConstants.ITEMS, "shouldSave", "", "profile", "Lcom/go/disney/disneycruise/athome/model/reservation/ResProfile;", "saveData", "stateroom", "sailingId", "shipName", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Singleton
@SourceDebugExtension({"SMAP\nAtHomeToOnboardDataBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeToOnboardDataBinder.kt\ncom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StringExtensions.kt\ncom/go/disney/disneycruise/common/ext/StringUtils__StringExtensionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,115:1\n1#2:116\n774#3:117\n865#3,2:118\n268#4:120\n269#4,3:123\n12364#5,2:121\n*S KotlinDebug\n*F\n+ 1 AtHomeToOnboardDataBinder.kt\ncom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder\n*L\n72#1:117\n72#1:118,2\n99#1:120\n99#1:123,3\n99#1:121,2\n*E\n"})
public final class AtHomeToOnboardDataBinder {
    private static final String SEMICOLON = ";";
    private final AtHomeToOnboardDataSource atHomeToOnboardDataSource;
    private String dateOfBirth;
    private ReservationDataClass reservationListData;
    private String swid;
    public static final int $stable = 8;

    @Inject
    public AtHomeToOnboardDataBinder(AtHomeToOnboardDataSource atHomeToOnboardDataSource) {
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataSource, "atHomeToOnboardDataSource");
        this.atHomeToOnboardDataSource = atHomeToOnboardDataSource;
    }

    public final void saveProfileData(String swid, String dateOfBirth) {
        Intrinsics.checkNotNullParameter(swid, AnalyticsConstants.KEY_SWID);
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        this.swid = swid;
        this.dateOfBirth = dateOfBirth;
        validateData();
    }

    public final void saveReservationData(ReservationDataClass reservationListData) {
        Intrinsics.checkNotNullParameter(reservationListData, "reservationListData");
        this.reservationListData = reservationListData;
        validateData();
    }

    private final void validateData() {
        ReservationDataClass reservationDataClass;
        String str = this.swid;
        if (str == null || (reservationDataClass = this.reservationListData) == null) {
            return;
        }
        List<Item> items = reservationDataClass.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        for (Item item : getClosestReservations(items)) {
            ResProfile[] profiles = reservationDataClass.getProfiles();
            Object obj = null;
            ArrayList<ResProfile> profileData = ReservationUtils.getProfileData(profiles != null ? ArraysKt.asList(profiles) : null, item.getGuests());
            Intrinsics.checkNotNull(profileData);
            for (Object obj2 : profileData) {
                ResProfile resProfile = (ResProfile) obj2;
                Intrinsics.checkNotNull(resProfile);
                if (shouldSave(resProfile, str)) {
                    obj = obj2;
                    break;
                }
            }
            ResProfile resProfile2 = (ResProfile) obj;
            if (resProfile2 != null) {
                String number = item.getItemStateroom().getNumber();
                Intrinsics.checkNotNullExpressionValue(number, "getNumber(...)");
                String sailingId = item.getSailingId();
                String name = item.getSailingAsset().getResShip().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                saveData(resProfile2, number, sailingId, name);
            } else {
                this.atHomeToOnboardDataSource.savePrePopulationErrorReason(PrePopulationErrorReasons.NOT_THE_GUEST);
            }
        }
    }

    private final List<Item> getClosestReservations(List<? extends Item> items) {
        ArrayList arrayList = new ArrayList();
        if (!items.isEmpty()) {
            Item item = items.get(0);
            arrayList.add(item);
            List<? extends Item> listSubList = items.subList(1, items.size());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listSubList) {
                Item item2 = (Item) obj;
                if (Intrinsics.areEqual(item2.getSailingId(), item.getSailingId()) && Intrinsics.areEqual(item2.getStartDate(), item.getStartDate())) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    private final boolean shouldSave(ResProfile profile, String swid) {
        ResProfile[] profiles;
        String id = profile.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        ResProfile resProfile = null;
        if (StringsKt.contains$default(id, swid, false, 2, (Object) null)) {
            return true;
        }
        ReservationDataClass reservationDataClass = this.reservationListData;
        if (reservationDataClass != null && (profiles = reservationDataClass.getProfiles()) != null) {
            for (ResProfile resProfile2 : profiles) {
                String id2 = resProfile2.getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                if (StringsKt.contains$default(id2, swid, false, 2, (Object) null)) {
                    resProfile = resProfile2;
                    break;
                }
            }
        }
        return resProfile != null && StringsKt.equals(profile.getName().getFirstName(), resProfile.getName().getFirstName(), true) && StringsKt.equals(profile.getName().getLastName(), resProfile.getName().getLastName(), true);
    }

    private final void saveData(ResProfile profile, String stateroom, String sailingId, String shipName) {
        String[] strArr = {profile.getName().getFirstName(), profile.getName().getLastName(), this.dateOfBirth, stateroom, sailingId};
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= 5) {
                List listFilterNotNull = ArraysKt.filterNotNull(strArr);
                String string = (String) listFilterNotNull.get(0);
                String string2 = (String) listFilterNotNull.get(1);
                String str = (String) listFilterNotNull.get(2);
                String str2 = (String) listFilterNotNull.get(3);
                String str3 = (String) listFilterNotNull.get(4);
                if (StringUtils.isNumber(str2)) {
                    AtHomeToOnboardDataSource atHomeToOnboardDataSource = this.atHomeToOnboardDataSource;
                    if (string.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(string.charAt(0));
                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        sb.append((Object) upperCase);
                        String strSubstring = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        string = sb.toString();
                    }
                    if (string2.length() > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        String strValueOf2 = String.valueOf(string2.charAt(0));
                        Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                        String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        sb2.append((Object) upperCase2);
                        String strSubstring2 = string2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb2.append(strSubstring2);
                        string2 = sb2.toString();
                    }
                    atHomeToOnboardDataSource.saveAtHomeToOnboardLoginData(new AtHomeToOnboardLoginData(string, string2, str, str2, StringsKt.substringBefore$default(str3, ";", (String) null, 2, (Object) null), shipName));
                    return;
                }
                this.atHomeToOnboardDataSource.savePrePopulationErrorReason(PrePopulationErrorReasons.GTY_SR);
                return;
            }
            String str4 = strArr[i];
            if (str4 != null && str4.length() != 0) {
                z = false;
            }
            if (z) {
                return;
            } else {
                i++;
            }
        }
    }
}
