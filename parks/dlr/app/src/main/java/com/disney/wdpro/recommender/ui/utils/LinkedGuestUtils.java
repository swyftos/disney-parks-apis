package com.disney.wdpro.recommender.ui.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spanned;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.commons.utils.StringktKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.services.model.GuestName;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.LinkedGuest;
import com.disney.wdpro.recommender.services.model.ProfileType;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ShippingInfo;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.widget.l;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.v;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u0000 52\u00020\u0001:\u00015B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J \u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010!H\u0016J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0!H\u0016J.\u0010%\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190!\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130!H\u0016J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010\u0012\u001a\u00020\u001dH\u0012J\u0018\u0010*\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,H\u0012J\u0018\u0010-\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,H\u0012J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0012J\u0018\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020,H\u0012J\u0010\u00102\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0019H\u0012J\u001a\u00103\u001a\u00020\u00112\b\u00104\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0092\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "", "context", "Landroid/content/Context;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "wdwGuestPassIconId", "", "wdwDefaultAvatarId", "wdwDefaultAvatar", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "loadGuestImage", "", "guest", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "imageView", "Landroid/widget/ImageView;", "textView", "Landroid/widget/TextView;", "displayNameFull", "", "displayName", "accessibilityName", "toGuest", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "linkedGuest", "fromGuest", "linkedGuests", "", "processPackageGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "guests", "generateGuestsAndGuestIdsList", "Lkotlin/Pair;", "Lcom/disney/wdpro/recommender/services/model/Guest;", "getGuestType", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;", "shortName", "isIdAccessible", "", "fullName", "lastFourDigits", "formatId", "id", "accessible", "makeIdAccessible", "loadAvatar", "avatarUrl", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nLinkedGuestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkedGuestUtils.kt\ncom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n295#2,2:293\n774#2:295\n865#2,2:296\n1491#2:298\n1516#2,3:299\n1519#2,3:309\n1869#2:312\n1869#2:313\n1870#2:315\n1870#2:316\n1491#2:317\n1516#2,3:318\n1519#2,3:328\n1869#2:331\n1878#2,3:332\n1870#2:335\n1056#2:336\n1563#2:337\n1634#2,3:338\n1563#2:341\n1634#2,3:342\n382#3,7:302\n382#3,7:321\n1#4:314\n*S KotlinDebug\n*F\n+ 1 LinkedGuestUtils.kt\ncom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils\n*L\n115#1:293,2\n128#1:295\n128#1:296,2\n131#1:298\n131#1:299,3\n131#1:309,3\n134#1:312\n135#1:313\n135#1:315\n134#1:316\n149#1:317\n149#1:318,3\n149#1:328,3\n153#1:331\n154#1:332,3\n153#1:335\n160#1:336\n167#1:337\n167#1:338,3\n168#1:341\n168#1:342,3\n131#1:302,7\n149#1:321,7\n*E\n"})
public class LinkedGuestUtils {

    @NotNull
    private final Context context;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    private final Bitmap wdwDefaultAvatar;
    private final int wdwDefaultAvatarId;
    private final int wdwGuestPassIconId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils$Companion;", "", "<init>", "()V", "getSortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getSortComparator$lambda$0(ILinkedGuest iLinkedGuest, ILinkedGuest iLinkedGuest2) {
            String lowerCase;
            String lowerCase2;
            String lowerCase3;
            String firstName;
            String firstName2;
            String lastName;
            String lastName2;
            z zVarK = z.k();
            Boolean boolIsPrimaryGuest = iLinkedGuest.isPrimaryGuest();
            boolean zBooleanValue = boolIsPrimaryGuest != null ? boolIsPrimaryGuest.booleanValue() : false;
            Boolean boolIsPrimaryGuest2 = iLinkedGuest2.isPrimaryGuest();
            z zVarI = zVarK.i(zBooleanValue, boolIsPrimaryGuest2 != null ? boolIsPrimaryGuest2.booleanValue() : false);
            boolean z = iLinkedGuest instanceof V3LinkedGuest;
            String lowerCase4 = null;
            V3LinkedGuest v3LinkedGuest = z ? (V3LinkedGuest) iLinkedGuest : null;
            String packageReservationNumber = v3LinkedGuest != null ? v3LinkedGuest.getPackageReservationNumber() : null;
            boolean z2 = iLinkedGuest2 instanceof V3LinkedGuest;
            V3LinkedGuest v3LinkedGuest2 = z2 ? (V3LinkedGuest) iLinkedGuest2 : null;
            z zVarG = zVarI.g(packageReservationNumber, v3LinkedGuest2 != null ? v3LinkedGuest2.getPackageReservationNumber() : null, d2.natural().nullsFirst());
            V3LinkedGuest v3LinkedGuest3 = z ? (V3LinkedGuest) iLinkedGuest : null;
            Integer packageIndexCount = v3LinkedGuest3 != null ? v3LinkedGuest3.getPackageIndexCount() : null;
            V3LinkedGuest v3LinkedGuest4 = z2 ? (V3LinkedGuest) iLinkedGuest2 : null;
            z zVarG2 = zVarG.g(packageIndexCount, v3LinkedGuest4 != null ? v3LinkedGuest4.getPackageIndexCount() : null, d2.natural().nullsFirst());
            GuestName guestName = iLinkedGuest.getGuestName();
            if (guestName == null || (lastName2 = guestName.getLastName()) == null) {
                lowerCase = null;
            } else {
                lowerCase = lastName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            GuestName guestName2 = iLinkedGuest2.getGuestName();
            if (guestName2 == null || (lastName = guestName2.getLastName()) == null) {
                lowerCase2 = null;
            } else {
                lowerCase2 = lastName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            z zVarG3 = zVarG2.g(lowerCase, lowerCase2, d2.natural().nullsFirst());
            GuestName guestName3 = iLinkedGuest.getGuestName();
            if (guestName3 == null || (firstName2 = guestName3.getFirstName()) == null) {
                lowerCase3 = null;
            } else {
                lowerCase3 = firstName2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            }
            GuestName guestName4 = iLinkedGuest2.getGuestName();
            if (guestName4 != null && (firstName = guestName4.getFirstName()) != null) {
                lowerCase4 = firstName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            }
            return zVarG3.g(lowerCase3, lowerCase4, d2.natural().nullsFirst()).j();
        }

        @NotNull
        public final Comparator<ILinkedGuest> getSortComparator() {
            return new Comparator() { // from class: com.disney.wdpro.recommender.ui.utils.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return LinkedGuestUtils.Companion.getSortComparator$lambda$0((ILinkedGuest) obj, (ILinkedGuest) obj2);
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ILinkedGuest.Type.values().length];
            try {
                iArr[ILinkedGuest.Type.TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ILinkedGuest.Type.PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ILinkedGuest.Type.SPECIAL_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ILinkedGuest.Type.DAS_VOUCHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ILinkedGuest.Type.RESORT_GUEST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LinkedGuestUtils(@NotNull Context context, @NotNull DestinationCode destinationCode, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.context = context;
        this.destinationCode = destinationCode;
        this.recommenderThemer = recommenderThemer;
        this.wdwGuestPassIconId = R.drawable.icon_guest_pass;
        int i = R.drawable.mdx_default_avatar;
        this.wdwDefaultAvatarId = i;
        this.wdwDefaultAvatar = BitmapFactoryInstrumentation.decodeResource(context.getResources(), i);
    }

    private String formatId(String id, boolean accessible) {
        return accessible ? makeIdAccessible(id) : id;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0032  */
    /* JADX WARN: Code duplicated, block: B:24:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    private String fullName(ILinkedGuest guest, boolean isIdAccessible) {
        GuestName guestName;
        String firstName;
        GuestName guestName2;
        String lastName;
        String string;
        String string2;
        String packageGuestName;
        if (this.destinationCode != DestinationCode.DLR) {
            return Intrinsics.areEqual(guest.isPrimaryGuest(), Boolean.TRUE) ? this.recommenderThemer.getString(MerlinStringType.CreatePartyPrimaryGuestFullName, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, shortName(guest, isIdAccessible)))) : shortName(guest, isIdAccessible);
        }
        V3LinkedGuest v3LinkedGuest = guest instanceof V3LinkedGuest ? (V3LinkedGuest) guest : null;
        if (v3LinkedGuest != null && (packageGuestName = v3LinkedGuest.getPackageGuestName()) != null) {
            return packageGuestName;
        }
        GuestName guestName3 = guest.getGuestName();
        if (guestName3 == null || (string = guestName3.getNickname()) == null) {
            guestName = guest.getGuestName();
            if (guestName != null) {
                firstName = guestName.getFirstName();
            } else {
                firstName = null;
            }
            guestName2 = guest.getGuestName();
            if (guestName2 != null) {
                lastName = guestName2.getLastName();
            } else {
                lastName = null;
            }
            string = firstName + " " + lastName;
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string2 = guest.getType() == ILinkedGuest.Type.RESORT_GUEST ? this.recommenderThemer.getString(MerlinStringType.ItineraryUnknownResortGuest) : null;
                if (string2 == null) {
                    string = this.recommenderThemer.getString(MerlinStringType.CreatePartyTicketDescription);
                } else {
                    string = string2;
                }
            }
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                guestName = guest.getGuestName();
                if (guestName != null) {
                    firstName = guestName.getFirstName();
                } else {
                    firstName = null;
                }
                guestName2 = guest.getGuestName();
                if (guestName2 != null) {
                    lastName = guestName2.getLastName();
                } else {
                    lastName = null;
                }
                string = firstName + " " + lastName;
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string == null) {
                    if (guest.getType() == ILinkedGuest.Type.RESORT_GUEST) {
                    }
                    if (string2 == null) {
                        string = this.recommenderThemer.getString(MerlinStringType.CreatePartyTicketDescription);
                    } else {
                        string = string2;
                    }
                }
            }
        }
        return string + " " + lastFourDigits(guest);
    }

    private ILinkedGuest.Type getGuestType(Guest guest) {
        String guestType = guest.getGuestType();
        ILinkedGuest.Type type = ILinkedGuest.Type.TICKET;
        if (Intrinsics.areEqual(guestType, type.getValue())) {
            return type;
        }
        ILinkedGuest.Type type2 = ILinkedGuest.Type.PASS;
        if (Intrinsics.areEqual(guestType, type2.getValue())) {
            return type2;
        }
        ILinkedGuest.Type type3 = ILinkedGuest.Type.SPECIAL_EVENT;
        if (Intrinsics.areEqual(guestType, type3.getValue())) {
            return type3;
        }
        ILinkedGuest.Type type4 = ILinkedGuest.Type.RESORT_GUEST;
        if (Intrinsics.areEqual(guestType, type4.getValue())) {
            return type4;
        }
        return null;
    }

    private String lastFourDigits(ILinkedGuest guest) {
        return StringsKt.takeLast(guest.getGuestId(), 4);
    }

    private void loadAvatar(String avatarUrl, ImageView imageView) {
        v.h().l(avatarUrl).n().u(new PicassoUtils.CircleTransform()).r(new l(this.wdwDefaultAvatar)).j(imageView);
    }

    private String makeIdAccessible(String id) {
        if (StringsKt.isBlank(id)) {
            return "";
        }
        char[] charArray = id.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return ArraysKt.joinToString$default(charArray, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private String shortName(ILinkedGuest guest, boolean isIdAccessible) {
        if (guest.getMepSerialNumber() != null && !Intrinsics.areEqual(guest.getMepSerialNumber(), ShippingInfo.HANDLING_CHARGES_VALUE) && !StringsKt.isBlank(String.valueOf(guest.getMepSerialNumber()))) {
            return this.recommenderThemer.getString(MerlinStringType.CreatePartyGuestPass, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, formatId(String.valueOf(guest.getMepSerialNumber()), isIdAccessible))));
        }
        GuestName guestName = guest.getGuestName();
        Pair pair = TuplesKt.to("first", StringktKt.isNullOrEmptyReturn(guestName != null ? guestName.getFirstName() : null, ""));
        GuestName guestName2 = guest.getGuestName();
        return this.recommenderThemer.getString(MerlinStringType.CreatePartyGuestFirstLastName, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("last", StringktKt.isNullOrEmptyReturn(guestName2 != null ? guestName2.getLastName() : null, ""))}));
    }

    @NotNull
    public String accessibilityName(@NotNull ILinkedGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return fullName(guest, true);
    }

    @NotNull
    public String displayName(@NotNull ILinkedGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return shortName(guest, false);
    }

    @NotNull
    public String displayNameFull(@NotNull ILinkedGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        return fullName(guest, false);
    }

    @NotNull
    public ILinkedGuest fromGuest(@NotNull Guest guest, @Nullable List<? extends ILinkedGuest> linkedGuests) {
        GuestName guestName;
        String nickname;
        Intrinsics.checkNotNullParameter(guest, "guest");
        ILinkedGuest iLinkedGuest = null;
        Object obj = null;
        if (linkedGuests != null) {
            for (Object obj2 : linkedGuests) {
                if (Intrinsics.areEqual(((ILinkedGuest) obj2).getGuestId(), guest.getGuestId())) {
                    obj = obj2;
                    break;
                }
            }
            iLinkedGuest = (ILinkedGuest) obj;
        }
        String guestId = guest.getGuestId();
        Intrinsics.checkNotNullExpressionValue(guestId, "getGuestId(...)");
        String firstName = guest.getFirstName();
        String str = "";
        if (firstName == null) {
            firstName = "";
        }
        String lastName = guest.getLastName();
        if (lastName == null) {
            lastName = "";
        }
        if (iLinkedGuest != null && (guestName = iLinkedGuest.getGuestName()) != null && (nickname = guestName.getNickname()) != null) {
            str = nickname;
        }
        return new LinkedGuest(guestId, new GuestName(firstName, lastName, str), null, Boolean.FALSE, false, guest.getAgeGroup(), guest.getAvatar().getImageAvatar(), null, getGuestType(guest), null, 660, null);
    }

    @NotNull
    public Pair<List<String>, List<com.disney.wdpro.recommender.services.model.Guest>> generateGuestsAndGuestIdsList(@NotNull List<? extends ILinkedGuest> guests) {
        String strName;
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<? extends ILinkedGuest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ILinkedGuest) it.next()).getGuestId());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ILinkedGuest iLinkedGuest : list) {
            if (this.recommenderThemer.getDestinationCode() == DestinationCode.DLR) {
                Intrinsics.checkNotNull(iLinkedGuest, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.V3LinkedGuest");
                V3LinkedGuest v3LinkedGuest = (V3LinkedGuest) iLinkedGuest;
                if (v3LinkedGuest.getProfileType() == ProfileType.PACKAGE_ADMISSION) {
                    ProfileType profileType = v3LinkedGuest.getProfileType();
                    strName = profileType != null ? profileType.name() : null;
                } else {
                    strName = "TICKET";
                }
            } else {
                strName = "XID";
            }
            arrayList2.add(new com.disney.wdpro.recommender.services.model.Guest(iLinkedGuest.getGuestId(), strName));
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public void loadGuestImage(@NotNull ILinkedGuest guest, @NotNull ImageView imageView, @NotNull TextView textView) {
        Spanned peptasiaIcon;
        Intrinsics.checkNotNullParameter(guest, "guest");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (this.destinationCode == DestinationCode.DLR) {
            ILinkedGuest.Type type = guest.getType();
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                peptasiaIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyTicketIcon);
            } else if (i == 2) {
                peptasiaIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyPassIcon);
            } else if (i == 3) {
                peptasiaIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartySpecialEventIcon);
            } else if (i != 4) {
                peptasiaIcon = i != 5 ? this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyTicketIcon) : this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyResortIcon);
            } else {
                peptasiaIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyDasVoucherIcon);
            }
            if ((guest instanceof V3LinkedGuest) && ((V3LinkedGuest) guest).getProfileType() == ProfileType.PACKAGE_ADMISSION) {
                peptasiaIcon = this.recommenderThemer.getPeptasiaIcon(MerlinIconType.CreatePartyPackageIcon);
            }
            textView.setText(peptasiaIcon.toString());
            textView.setVisibility(0);
            imageView.setVisibility(8);
        } else {
            String mepSerialNumber = guest.getMepSerialNumber();
            if (mepSerialNumber == null || mepSerialNumber.length() == 0) {
                loadAvatar(guest.getAvatarImageUrl(), imageView);
                textView.setVisibility(8);
                imageView.setVisibility(0);
            } else {
                imageView.setImageResource(this.wdwGuestPassIconId);
                textView.setVisibility(8);
                imageView.setVisibility(0);
            }
        }
        imageView.getLayoutParams().width = (int) this.context.getResources().getDimension(R.dimen.recommender_avatar_width);
        imageView.getLayoutParams().height = (int) this.context.getResources().getDimension(R.dimen.recommender_avatar_height);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    @NotNull
    public List<V3LinkedGuest> processPackageGuests(@NotNull List<V3LinkedGuest> guests) {
        String string;
        String nickname;
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<V3LinkedGuest> list = guests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((V3LinkedGuest) obj).getProfileType() == ProfileType.PACKAGE_ADMISSION) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            GuestName guestName = ((V3LinkedGuest) obj2).getGuestName();
            if (guestName == null || (nickname = guestName.getNickname()) == null) {
                nickname = "";
            }
            Object arrayList2 = linkedHashMap.get(nickname);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(nickname, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List<V3LinkedGuest> list2 = (List) entry.getValue();
            for (V3LinkedGuest v3LinkedGuest : list2) {
                if (str == null) {
                    string = this.recommenderThemer.getString(MerlinStringType.CreatePartyTicketDescription);
                } else {
                    string = !StringsKt.isBlank(str) ? str : null;
                    if (string == null) {
                        string = this.recommenderThemer.getString(MerlinStringType.CreatePartyTicketDescription);
                    }
                }
                v3LinkedGuest.setPackageGuestName(string);
                if (str == null || StringsKt.isBlank(str) || list2.size() > 1) {
                    v3LinkedGuest.setPackageGuestName(v3LinkedGuest.getPackageGuestName() + " " + StringsKt.takeLast(v3LinkedGuest.getGuestId(), 4));
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : arrayList) {
            String packageReservationNumber = ((V3LinkedGuest) obj3).getPackageReservationNumber();
            Object arrayList3 = linkedHashMap2.get(packageReservationNumber);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap2.put(packageReservationNumber, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            List list3 = (List) ((Map.Entry) it.next()).getValue();
            int i = 0;
            for (Object obj4 : list3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                V3LinkedGuest v3LinkedGuest2 = (V3LinkedGuest) obj4;
                v3LinkedGuest2.setTotalPackageCount(Integer.valueOf(list3.size()));
                v3LinkedGuest2.setPackageIndexCount(Integer.valueOf(i2));
                i = i2;
            }
        }
        return CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils$processPackageGuests$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((V3LinkedGuest) t).getPackageIndexCount(), ((V3LinkedGuest) t2).getPackageIndexCount());
            }
        });
    }

    @NotNull
    public Guest toGuest(@NotNull ILinkedGuest linkedGuest) {
        String firstName;
        String lastName;
        Intrinsics.checkNotNullParameter(linkedGuest, "linkedGuest");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey(), new Media(linkedGuest.getAvatarImageUrl()))});
        Guest.Builder builderGuestId = new Guest.Builder().guestId(linkedGuest.getGuestId());
        GuestName guestName = linkedGuest.getGuestName();
        String str = "";
        if (guestName == null || (firstName = guestName.getFirstName()) == null) {
            firstName = "";
        }
        Guest.Builder builderFirstName = builderGuestId.firstName(firstName);
        GuestName guestName2 = linkedGuest.getGuestName();
        if (guestName2 != null && (lastName = guestName2.getLastName()) != null) {
            str = lastName;
        }
        Guest.Builder builderLastName = builderFirstName.lastName(str);
        ILinkedGuest.Type type = linkedGuest.getType();
        Guest.Builder builderAvatar = builderLastName.guestType(type != null ? type.getValue() : null).avatar(new Avatar(linkedGuest.getGuestId(), displayNameFull(linkedGuest), mapMutableMapOf));
        String age = linkedGuest.getAge();
        if (age != null) {
            String strVerifyAgeString = StringUtils.verifyAgeString(age);
            builderAvatar.ageGroup(strVerifyAgeString);
            try {
                builderAvatar.age(Integer.parseInt(StringsKt.removeSuffix(strVerifyAgeString, "+")));
            } catch (Exception unused) {
                builderAvatar.age(0);
            }
        }
        Guest guestBuild = builderAvatar.build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }
}
