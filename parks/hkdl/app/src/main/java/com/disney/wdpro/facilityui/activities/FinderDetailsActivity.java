package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import au.q;
import au.x;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.common.base.p;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p70.e;
import t80.c;
import zs.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 I2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002JKB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0007J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020-00H\u0016¢\u0006\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R*\u0010;\u001a\u0016\u0012\u0004\u0012\u000201\u0018\u000109j\n\u0012\u0004\u0012\u000201\u0018\u0001`:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bD\u0010E\u0012\u0004\bF\u0010\u0007R\u0016\u0010G\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/views/CTASection$c;", "", "Lt80/c;", "Lx80/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "T1", "(Landroid/content/Intent;Landroid/os/Bundle;)V", "bundle", "onSaveInstanceState", "onNewIntent", "(Landroid/content/Intent;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/support/views/j;", "callToAction", "q0", "(Lcom/disney/wdpro/support/views/j;)V", "Ldt/c$a;", "event", "onFindOnMapEvent", "(Ldt/c$a;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "c1", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "onBackPressed", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "overlapToolbar", "()Z", "", "", "E0", "()Ljava/util/Map;", "Lau/q;", "facilityFilter", "Lau/q;", "facilityName", "Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "backNavigationIdentifiers", "Ljava/util/ArrayList;", "Lx80/b;", "gradientVisibilityState", "Lx80/b;", "V0", "()Lx80/b;", "setGradientVisibilityState", "(Lx80/b;)V", "locationSource", "I", "getLocationSource$annotations", "showGradient", "Z", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,361:1\n257#2,2:362\n*S KotlinDebug\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity\n*L\n165#1:362,2\n*E\n"})
public class FinderDetailsActivity extends f implements CTASection.c, c, x80.a {

    @JvmField
    public static long creationTime;
    private ArrayList<String> backNavigationIdentifiers;
    private q facilityFilter;
    private String facilityName;

    @Inject
    public x80.b gradientVisibilityState;
    private int locationSource = 3;
    private boolean showGradient = true;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final String FACILITY_PARAM = "facility";

    @JvmField
    public static final String RESORT_HEADER_PARAM = "header";

    @JvmField
    public static final String BACK_NAVIGATION_PARAM = "back_navigation_identifiers";

    @JvmField
    public static final String DETAILS_CONTEXT_PARAM = "DetailsContext";

    @JvmField
    public static final String TRACKING_FACILITY_ID = "facilityID";

    @JvmField
    public static final String TRACKING_FACILITY_NAME = "name";

    @JvmField
    public static final String TRACKING_PAGE_LOAD_TIME = "FinderDetailLoadTime";

    @JvmField
    public static final String INTENT_CREATION_TIME = "intentCreationTime";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.FinderDetailsActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÇ\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010,\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b,\u0010 R\u0014\u0010-\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010 R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010 R\u0016\u00101\u001a\u0002008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lau/x;", "facility", "", "hideRelatedLocationArea", "Lau/q;", "facilityFilter", "", "locationSource", "", "facilityId", "facilityName", "Lcom/disney/wdpro/aligator/d;", "screenType", "headerText", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "backNavigationIdentifiers", "deepLinkContext", "entitlementId", "hideCtas", "Landroid/content/Intent;", "b", "(Landroid/content/Context;Lau/x;ZLau/q;ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/d;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;", "d", "(Landroid/content/Context;Lau/x;Ljava/lang/String;)Landroid/content/Intent;", "FACILITY_PARAM", "Ljava/lang/String;", "RESORT_HEADER_PARAM", "HIDE_RELATED_LOCATION_AREA_PARAM", "FACILITY_FILTER_PARAM", "FACILITY_ID_PARAM", "LOCATION_SOURCE", "FACILITY_NAME_PARAM", "BACK_NAVIGATION_PARAM", "DETAILS_CONTEXT_PARAM", "ENTITLEMENT_ID_PARAM", "TRACKING_FACILITY_ID", "TRACKING_FACILITY_NAME", "TRACKING_PAGE_LOAD_TIME", "INTENT_CREATION_TIME", "TYPE", "MAP", "", "creationTime", "J", "MA_DETAIL_REQUEST_CODE", "I", "MA_DETAIL_REFRESH_RESULT_CODE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1#2:362\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent c(Companion companion, Context context, x xVar, boolean z, q qVar, int i, String str, String str2, d dVar, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                xVar = null;
            }
            return companion.b(context, xVar, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : qVar, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : str2, (i2 & Barcode.ITF) != 0 ? d.FOUNDATION : dVar, (i2 & 256) != 0 ? null : str3, (i2 & Barcode.UPC_A) != 0 ? null : arrayList, (i2 & Barcode.UPC_E) != 0 ? null : str4, (i2 & Barcode.PDF417) == 0 ? str5 : null, (i2 & Barcode.AZTEC) != 0 ? new ArrayList() : arrayList2);
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Context context, x xVar) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            return c(this, context, xVar, false, null, 0, null, null, null, null, null, null, null, null, 8188, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @JvmOverloads
        public final Intent b(Context context, x facility, boolean hideRelatedLocationArea, q facilityFilter, int locationSource, String facilityId, String facilityName, d screenType, String headerText, ArrayList<String> backNavigationIdentifiers, String deepLinkContext, String entitlementId, ArrayList<String> hideCtas) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            FinderDetailsActivity.creationTime = SystemClock.elapsedRealtime();
            Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, facility);
            intent.putExtra("hideRelatedLocationArea", hideRelatedLocationArea);
            if (facilityFilter != 0) {
                intent.putExtra("facility_filter", (Serializable) facilityFilter);
            }
            if (facilityId != null) {
                intent.putExtra("facility_id", facilityId);
            }
            if (facilityName != null) {
                intent.putExtra("facilityName", facilityName);
            }
            if (headerText != null) {
                intent.putExtra(FinderDetailsActivity.RESORT_HEADER_PARAM, headerText);
            }
            if (locationSource != -1) {
                intent.putExtra("locationSource", locationSource);
            }
            intent.putExtra("aligator_extra_activity_type", screenType);
            if (backNavigationIdentifiers != null && !backNavigationIdentifiers.isEmpty()) {
                intent.putStringArrayListExtra(FinderDetailsActivity.BACK_NAVIGATION_PARAM, backNavigationIdentifiers);
            }
            if (deepLinkContext != null) {
                intent.putExtra("deeplinkContext", deepLinkContext);
            }
            if (entitlementId != null) {
                intent.putExtra("entitlementId", entitlementId);
            }
            if (hideCtas != null) {
                intent.putStringArrayListExtra("hideCTA", hideCtas);
            }
            return intent;
        }

        @JvmStatic
        @JvmOverloads
        public final Intent d(Context context, x facility, String facilityName) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, facility);
            if (facilityName != null) {
                intent.putExtra("facilityName", facilityName);
            }
            intent.putExtra(UXProxyConstants.FlowControl.TYPE_KEY, "map");
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "MOBILE_ORDER", "NON_STD_FASTPASS", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        DEFAULT,
        MOBILE_ORDER,
        NON_STD_FASTPASS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final Intent S1(Context context, x xVar) {
        return INSTANCE.a(context, xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(FinderDetailsActivity finderDetailsActivity) {
        if (finderDetailsActivity.getSupportFragmentManager().o0(v0.TAG) == null) {
            finderDetailsActivity.V0().c("finder", false);
        }
    }

    public Map<String, Boolean> E0() {
        return MapsKt.mapOf(TuplesKt.to("finder", Boolean.valueOf(this.showGradient)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T1(Intent intent, Bundle savedInstanceState) {
        k kVarX2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        boolean z = true;
        this.showGradient = !Intrinsics.areEqual(intent.getStringExtra(UXProxyConstants.FlowControl.TYPE_KEY), "map");
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setVisibility(8);
        }
        Serializable serializableExtra = intent.getSerializableExtra(FACILITY_PARAM);
        x xVar = serializableExtra instanceof x ? (x) serializableExtra : null;
        this.facilityName = intent.getStringExtra("facilityName");
        if (Intrinsics.areEqual(intent.getStringExtra(UXProxyConstants.FlowControl.TYPE_KEY), "map")) {
            p.p(xVar != null, "DetailMapFragment was called with no Facility", new Object[0]);
            if (savedInstanceState == null) {
                this.navigator.v(v0.newInstance(xVar, true, this.facilityName)).m().p(v0.TAG).navigate();
            }
            V0().c("finder", false);
            return;
        }
        this.backNavigationIdentifiers = intent.getStringArrayListExtra(BACK_NAVIGATION_PARAM);
        String stringExtra = intent.getStringExtra("deeplinkContext");
        String stringExtra2 = intent.getStringExtra("entitlementId");
        String stringExtra3 = intent.getStringExtra("facility_id");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("hideCTA");
        if (xVar == null && TextUtils.isEmpty(stringExtra3)) {
            z = false;
        }
        p.p(z, "FinderDetailsActivity was called with no Facility or facility id!", new Object[0]);
        String stringExtra4 = intent.getStringExtra(RESORT_HEADER_PARAM);
        boolean booleanExtra = intent.getBooleanExtra("hideRelatedLocationArea", false);
        Serializable serializableExtra2 = intent.getSerializableExtra(DETAILS_CONTEXT_PARAM);
        b bVar = serializableExtra2 instanceof b ? (b) serializableExtra2 : null;
        if (bVar == null) {
            bVar = b.DEFAULT;
        }
        b bVar2 = bVar;
        if (savedInstanceState != null) {
            Object serializable = savedInstanceState.getSerializable("facility_filter");
            if (serializable != null) {
                this.facilityFilter = (q) serializable;
            }
            this.locationSource = savedInstanceState.getInt("locationSource");
            return;
        }
        Object serializableExtra3 = intent.getSerializableExtra("facility_filter");
        if (serializableExtra3 != null) {
            this.facilityFilter = (q) serializableExtra3;
        }
        int intExtra = intent.getIntExtra("locationSource", 3);
        this.locationSource = intExtra;
        if (xVar == null) {
            kVarX2 = k.Y2(stringExtra3, stringExtra4, bVar2, booleanExtra, intExtra, this.facilityName, this.backNavigationIdentifiers, stringExtra, stringExtra2, stringArrayListExtra);
            Intrinsics.checkNotNull(kVarX2);
        } else {
            kVarX2 = k.X2(xVar, stringExtra4, bVar2, booleanExtra, intExtra, this.facilityName, this.backNavigationIdentifiers, stringExtra, stringExtra2, stringArrayListExtra);
            Intrinsics.checkNotNull(kVarX2);
        }
        this.navigator.v(kVarX2).p(k.TAG).m().navigate();
    }

    public x80.b V0() {
        x80.b bVar = this.gradientVisibilityState;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gradientVisibilityState");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c1(NavigationEntry<?> navigationEntry, g recyclerViewType) {
        this.navigator.o(navigationEntry);
    }

    public SnowballHeader getHeader() {
        if (getType() == d.STACK) {
            return getStackComponent().getToolbar();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002 && resultCode == 1003) {
            setResult(1003);
            finish();
        }
    }

    public void onBackPressed() {
        List<vo.a> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (vo.a aVar : listE0) {
            if (aVar != null && aVar.isVisible() && (aVar instanceof vo.a) && aVar.onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - creationTime;
        creationTime = jElapsedRealtime;
        this.crashHelper.trackTimedActionStart(TRACKING_PAGE_LOAD_TIME, MapsKt.mapOf(TuplesKt.to(INTENT_CREATION_TIME, Long.valueOf(jElapsedRealtime))));
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        T1(intent, savedInstanceState);
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: ms.d
            public final void onBackStackChanged() {
                FinderDetailsActivity.U1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFindOnMapEvent(dt.c.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        V0().c("finder", false);
        this.navigator.v(v0.newInstance(event.a(), true, this.facilityName)).withAnimations(new e()).p(v0.TAG).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        T1(intent, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        bundle.putSerializable("facility_filter", this.facilityFilter);
        bundle.putInt("locationSource", this.locationSource);
    }

    public boolean overlapToolbar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q0(j callToAction) {
        if (callToAction instanceof com.disney.wdpro.facilityui.model.finderfilter.a) {
            this.navigator.o(((com.disney.wdpro.facilityui.model.finderfilter.a) callToAction).q(this.facilityFilter));
            return;
        }
        ArrayList<String> arrayList = this.backNavigationIdentifiers;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (CollectionsKt.contains(arrayList, callToAction != null ? callToAction.f() : null)) {
                this.navigator.o(new DeepLinkNavigationEntry.b(w.BACK.getLink()).build2());
                return;
            }
        }
        this.navigator.o(callToAction != null ? callToAction.g() : null);
    }
}
