package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.service.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuestType;
import com.disney.wdpro.virtualqueue.service.model.TripGuest;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u00020\f\u001a\f\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u000b*\u00020\u000b\u001a\n\u0010\u0014\u001a\u00020\u0001*\u00020\t\u001a\n\u0010\u0015\u001a\u00020\u000b*\u00020\u000b\u001a\n\u0010\u0016\u001a\u00020\u000b*\u00020\u000b\u001a5\u0010\u0017\u001a\u00020\u0018*\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u001b\u001a\n\u0010\u001f\u001a\u00020 *\u00020!¨\u0006\""}, d2 = {"setOnDebouncedClickListener", "", "Landroid/view/View;", "debounceInterval", "", "task", "Lkotlin/Function0;", "isSafe", "", "Landroidx/fragment/app/Fragment;", "getMobileCarrierName", "", "Landroid/content/Context;", "setGradientBackground", "colorArray", "", "getActiveNetworkConnection", "parkName", "Lcom/disney/wdpro/facility/model/Facility;", "removeArticles", "refreshTipBoard", "removeSpecialCharactersAndSpaces", "removeSpecialChars", "onClickSpannedText", "Landroid/text/SpannableStringBuilder;", "linkedText", "clickEvent", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "toLinkedGuest", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuest;", "virtual-queue-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonExtensions.kt\ncom/disney/wdpro/virtualqueue/ui/common/CommonExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n827#2:186\n855#2,2:187\n1#3:189\n*S KotlinDebug\n*F\n+ 1 CommonExtensions.kt\ncom/disney/wdpro/virtualqueue/ui/common/CommonExtensionsKt\n*L\n106#1:186\n106#1:187,2\n*E\n"})
public final class CommonExtensionsKt {
    @Nullable
    public static final String getActiveNetworkConnection(@NotNull Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return null;
            }
            if (networkCapabilities.hasTransport(1)) {
                return VirtualQueueConstants.Header.NETWORK_HEADER_WIFI;
            }
            if (networkCapabilities.hasTransport(0)) {
                return getMobileCarrierName(context);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NotNull
    public static final String getMobileCarrierName(@NotNull Context context) {
        String networkOperatorName;
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            return (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) ? "" : networkOperatorName;
        } catch (Exception unused) {
        }
    }

    public static final boolean isSafe(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return (fragment.isRemoving() || fragment.getActivity() == null || fragment.isDetached() || !fragment.isAdded() || fragment.getView() == null) ? false : true;
    }

    @NotNull
    public static final SpannableStringBuilder onClickSpannedText(@NotNull String str, @NotNull String str2, @NotNull final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "linkedText");
        Intrinsics.checkNotNullParameter(function1, "clickEvent");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        try {
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt$onClickSpannedText$linkedTextEvent$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    function1.invoke(view);
                }
            };
            int iIndexOf$default = StringsKt.indexOf$default(str, str2, 0, false, 6, (Object) null);
            spannableStringBuilder.setSpan(clickableSpan, iIndexOf$default, str2.length() + iIndexOf$default, 33);
        } catch (Exception unused) {
        }
        return spannableStringBuilder;
    }

    @Nullable
    public static final String parkName(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "<this>");
        String ancestorThemePark = facility.getAncestorThemePark();
        if (ancestorThemePark != null && (!StringsKt.isBlank(ancestorThemePark))) {
            return facility.getAncestorThemePark();
        }
        String ancestorEntertainmentVenue = facility.getAncestorEntertainmentVenue();
        if (ancestorEntertainmentVenue == null || !(!StringsKt.isBlank(ancestorEntertainmentVenue))) {
            return null;
        }
        return facility.getAncestorEntertainmentVenue();
    }

    public static final void refreshTipBoard(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        androidx.fragment.app.r activity = fragment.getActivity();
        if (activity != null) {
            activity.setResult(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.FLOW_JOIN_QUEUE_ERROR_RESULT_CODE);
        }
    }

    @NotNull
    public static final String removeArticles(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new String[]{"A", "An", "AN", "aN", "The", "tHE", "tHe"});
        List listSplit$default = StringsKt.split$default(str, new String[]{com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.SPACE}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!arrayListArrayListOf.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return StringsKt.substringBefore$default(CollectionsKt.joinToString$default(arrayList, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.SPACE, (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String removeSpecialCharactersAndSpaces(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[^A-Za-z0-9]").replace(str, "");
    }

    @NotNull
    public static final String removeSpecialChars(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[^A-Za-z0-9\\s]").replace(str, "");
    }

    public static final void setGradientBackground(@NotNull View view, @NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(iArr, "colorArray");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setCornerRadius(BitmapDescriptorFactory.HUE_RED);
        view.setBackground(gradientDrawable);
    }

    public static final void setOnDebouncedClickListener(@NotNull View view, int i, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function0, "task");
        view.setOnClickListener(new com.disney.wdpro.support.views.n(i) { // from class: com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt.setOnDebouncedClickListener.1
            public void onDebouncedClick(View v) {
                function0.invoke();
            }
        });
    }

    public static /* synthetic */ void setOnDebouncedClickListener$default(View view, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1000;
        }
        setOnDebouncedClickListener(view, i, function0);
    }

    @NotNull
    public static final LinkedGuest toLinkedGuest(@NotNull TripGuest tripGuest) {
        Intrinsics.checkNotNullParameter(tripGuest, "<this>");
        String upperCase = tripGuest.getTicketType().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        LinkedGuestType linkedGuestType = Intrinsics.areEqual(upperCase, "PASS") ? LinkedGuestType.PASS : LinkedGuestType.TICKET;
        return new LinkedGuest(tripGuest.getId(), false, null, tripGuest.getFirstName(), tripGuest.getLastName(), linkedGuestType, tripGuest.getPassNumber(), tripGuest.getIsSelected(), null, tripGuest.getCharacterId(), null, tripGuest.getPrimary(), null, 5382, null);
    }
}
