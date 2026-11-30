package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;
import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/di/DasDeepLinkingModule;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Landroid/net/Uri;", "uri", _UrlKt.FRAGMENT_ENCODE_SET, "readDetailId", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Context;", "context", "facilityId", "facilityType", "facilityDbId", "Ljava/time/LocalDateTime;", "returnDateTime", "completionDeeplink", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getBookingIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/commons/deeplink/c0;", "provideDasDeepLinks$ma_das_ui_release", "(Landroid/content/Context;)Lcom/disney/wdpro/commons/deeplink/c0;", "provideDasDeepLinks", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDeepLinkingModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDeepLinkingModule.kt\ncom/disney/wdpro/ma/das/ui/di/DasDeepLinkingModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
public final class DasDeepLinkingModule {
    public static final int $stable = 0;

    @NotNull
    public static final String BOOKING_ID_KEY = "bookingId";

    @NotNull
    private static final String COMPLETION_DEEPLINK = "magicaccess/mygenieday?tab=day&refreshPlans=true";

    @NotNull
    public static final String DETAIL_DEEPLINK_PATH = "magicaccess/detail";

    private final IntentNavigationEntry getBookingIntent(Context context, String facilityId, String facilityType, String facilityDbId, LocalDateTime returnDateTime, String completionDeeplink) {
        MAFacility.MAThemePark mAEntertainment;
        String string;
        DasBookingFlowActivity.Companion companion = DasBookingFlowActivity.INSTANCE;
        if (Intrinsics.areEqual(facilityType, Facility.FacilityDataType.THEME_PARK.getType())) {
            mAEntertainment = new MAFacility.MAThemePark(facilityDbId, facilityType, facilityId);
        } else if (Intrinsics.areEqual(facilityType, Facility.FacilityDataType.POINT_OF_INTEREST.getType())) {
            mAEntertainment = new MAFacility.MAPointOfInterest(facilityDbId, facilityType, facilityId);
        } else if (Intrinsics.areEqual(facilityType, Facility.FacilityDataType.ATTRACTIONS.getType())) {
            mAEntertainment = new MAFacility.MAAttraction(facilityDbId, facilityType, facilityId, _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET);
        } else {
            if (!Intrinsics.areEqual(facilityType, Facility.FacilityDataType.ENTERTAINMENT.getType())) {
                return null;
            }
            mAEntertainment = new MAFacility.MAEntertainment(facilityDbId, facilityType, facilityId, _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET);
        }
        LocalDate localDate = returnDateTime.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        LocalTime localTime = returnDateTime.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        if (completionDeeplink == null) {
            string = q0.a(context, COMPLETION_DEEPLINK).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = completionDeeplink;
        }
        return new IntentNavigationEntry.b(companion.createIntent(context, new DasBookingFlowActivity.DasBookingConfigData(mAEntertainment, localDate, localTime, string))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDasDeepLinks$lambda$0$0(DasDeepLinkingModule dasDeepLinkingModule, Context context, Uri uri) {
        LocalDateTime localDateTime;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null) {
            throw new IllegalStateException("facilityId is a required query param.");
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(queryParameter, ";entityType=", (String) null, 2, (Object) null);
        String strSubstringBefore$default2 = StringsKt.substringBefore$default(StringsKt.substringAfter(queryParameter, ";entityType=", _UrlKt.FRAGMENT_ENCODE_SET), ";", (String) null, 2, (Object) null);
        String queryParameter2 = uri.getQueryParameter("returnDateTime");
        if (queryParameter2 == null || (localDateTime = LocalDateTime.parse(queryParameter2)) == null) {
            throw new IllegalStateException("returnDateTime is a required query param");
        }
        return dasDeepLinkingModule.getBookingIntent(context, strSubstringBefore$default, strSubstringBefore$default2, queryParameter, localDateTime, uri.getQueryParameter("completionDeepLink"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDasDeepLinks$lambda$0$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("id");
        if (queryParameter == null) {
            throw new IllegalArgumentException("id is a required query param");
        }
        return new IntentNavigationEntry.b(DasCancelActivity.INSTANCE.createIntent(context, queryParameter, uri.getQueryParameter("completionDeepLink"))).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().o().q().v(DasCancelActivity.STANDARD_MA_DETAIL_REFRESH_REQUEST_CODE).m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDasDeepLinks$lambda$0$2(DasDeepLinkingModule dasDeepLinkingModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String detailId = dasDeepLinkingModule.readDetailId(uri);
        if (detailId != null) {
            return new IntentNavigationEntry.b(DasDetailActivity.INSTANCE.createIntent(context, detailId)).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().m();
        }
        throw new IllegalArgumentException("id is a required query param");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDasDeepLinks$lambda$0$3(DasDeepLinkingModule dasDeepLinkingModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String detailId = dasDeepLinkingModule.readDetailId(uri);
        if (detailId != null) {
            return new IntentNavigationEntry.b(DasDetailActivity.INSTANCE.createIntent(context, detailId)).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().m();
        }
        throw new IllegalArgumentException("bookingId is a required query param");
    }

    private final String readDetailId(Uri uri) {
        String queryParameter = uri.getQueryParameter(BOOKING_ID_KEY);
        return queryParameter == null ? uri.getQueryParameter("id") : queryParameter;
    }

    @Singleton
    @NotNull
    public final c0 provideDasDeepLinks$ma_das_ui_release(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(x.FDS_SELECTION.getLink(), new Function1() { // from class: com.disney.wdpro.ma.das.ui.di.a
            public final Object invoke(Object obj) {
                return DasDeepLinkingModule.provideDasDeepLinks$lambda$0$0(this.a, context, (Uri) obj);
            }
        });
        bVar.register(x.FDS_CANCEL.getLink(), new Function1() { // from class: com.disney.wdpro.ma.das.ui.di.b
            public final Object invoke(Object obj) {
                return DasDeepLinkingModule.provideDasDeepLinks$lambda$0$1(context, (Uri) obj);
            }
        });
        bVar.register("magicaccess/das/detail", new Function1() { // from class: com.disney.wdpro.ma.das.ui.di.c
            public final Object invoke(Object obj) {
                return DasDeepLinkingModule.provideDasDeepLinks$lambda$0$2(this.a, context, (Uri) obj);
            }
        });
        bVar.register(DETAIL_DEEPLINK_PATH, new Function1() { // from class: com.disney.wdpro.ma.das.ui.di.d
            public final Object invoke(Object obj) {
                return DasDeepLinkingModule.provideDasDeepLinks$lambda$0$3(this.a, context, (Uri) obj);
            }
        });
        return bVar;
    }
}
