package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.b0;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.looksery.sdk.touch.Gestures;
import com.squareup.otto.Subscribe;
import gp.x;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002NOB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J'\u0010+\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0007J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u001b\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020104H\u0016¢\u0006\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R*\u0010?\u001a\u0016\u0012\u0004\u0012\u000205\u0018\u00010=j\n\u0012\u0004\u0012\u000205\u0018\u0001`>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bH\u0010I\u0012\u0004\bJ\u0010\u0007R\u0016\u0010K\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/views/CTASection$c;", "", "Lcom/disney/wdpro/support/recyclerview/e;", "Lcom/disney/wdpro/support/util/gradient/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "handleIntent", "(Landroid/content/Intent;Landroid/os/Bundle;)V", "bundle", "onSaveInstanceState", "onNewIntent", "(Landroid/content/Intent;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "Lwo/d$a;", MMEConstants.CUSTOM_INFO_LOG, "onFindOnMapEvent", "(Lwo/d$a;)V", "Lcom/disney/wdpro/analytics/m;", "analyticsModel", "onAnalyticsModelFired", "(Lcom/disney/wdpro/analytics/m;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "onItemClicked", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "onBackPressed", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "overlapToolbar", "()Z", "", "", "tabGradientDefaults", "()Ljava/util/Map;", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "Lgp/q;", FinderDetailsActivity.FACILITY_NAME_PARAM, "Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "backNavigationIdentifiers", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/support/util/gradient/b;", "gradientVisibilityState", "Lcom/disney/wdpro/support/util/gradient/b;", "getGradientVisibilityState", "()Lcom/disney/wdpro/support/util/gradient/b;", "setGradientVisibilityState", "(Lcom/disney/wdpro/support/util/gradient/b;)V", FinderDetailsActivity.LOCATION_SOURCE, "I", "getLocationSource$annotations", "showGradient", "Z", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,361:1\n257#2,2:362\n*S KotlinDebug\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity\n*L\n165#1:362,2\n*E\n"})
public class FinderDetailsActivity extends com.disney.wdpro.support.activities.f implements CTASection.c, com.disney.wdpro.support.recyclerview.e, com.disney.wdpro.support.util.gradient.a {

    @NotNull
    private static final String ENTITLEMENT_ID_PARAM = "entitlementId";

    @NotNull
    private static final String FACILITY_FILTER_PARAM = "facility_filter";

    @NotNull
    private static final String FACILITY_ID_PARAM = "facility_id";

    @NotNull
    private static final String FACILITY_NAME_PARAM = "facilityName";

    @NotNull
    private static final String HIDE_RELATED_LOCATION_AREA_PARAM = "hideRelatedLocationArea";

    @NotNull
    private static final String LOCATION_SOURCE = "locationSource";

    @NotNull
    private static final String MAP = "map";
    public static final int MA_DETAIL_REFRESH_RESULT_CODE = 1003;
    public static final int MA_DETAIL_REQUEST_CODE = 1002;

    @NotNull
    private static final String TYPE = "type";

    @JvmField
    public static long creationTime;

    @Nullable
    private ArrayList<String> backNavigationIdentifiers;

    @Nullable
    private gp.q facilityFilter;

    @Nullable
    private String facilityName;

    @Inject
    public com.disney.wdpro.support.util.gradient.b gradientVisibilityState;
    private int locationSource = 3;
    private boolean showGradient = true;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final String FACILITY_PARAM = com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM;

    @JvmField
    @NotNull
    public static final String RESORT_HEADER_PARAM = "header";

    @JvmField
    @NotNull
    public static final String BACK_NAVIGATION_PARAM = "back_navigation_identifiers";

    @JvmField
    @NotNull
    public static final String DETAILS_CONTEXT_PARAM = com.disney.wdpro.facilityui.fragments.detail.n.DETAILS_CONTEXT_PARAM;

    @JvmField
    @NotNull
    public static final String TRACKING_FACILITY_ID = "facilityID";

    @JvmField
    @NotNull
    public static final String TRACKING_FACILITY_NAME = "name";

    @JvmField
    @NotNull
    public static final String TRACKING_PAGE_LOAD_TIME = "FinderDetailLoadTime";

    @JvmField
    @NotNull
    public static final String INTENT_CREATION_TIME = "intentCreationTime";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.FinderDetailsActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÇ\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010,\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b,\u0010 R\u0014\u0010-\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010 R\u0014\u0010/\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010 R\u0016\u00101\u001a\u0002008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "", FinderDetailsActivity.HIDE_RELATED_LOCATION_AREA_PARAM, "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", FinderDetailsActivity.LOCATION_SOURCE, "", "facilityId", FinderDetailsActivity.FACILITY_NAME_PARAM, "Lcom/disney/wdpro/aligator/d;", "screenType", "headerText", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "backNavigationIdentifiers", "deepLinkContext", FinderDetailsActivity.ENTITLEMENT_ID_PARAM, "hideCtas", "Landroid/content/Intent;", "m", "(Landroid/content/Context;Lgp/x;ZLgp/q;ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/d;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;", "q", "(Landroid/content/Context;Lgp/x;Ljava/lang/String;)Landroid/content/Intent;", "FACILITY_PARAM", "Ljava/lang/String;", "RESORT_HEADER_PARAM", "HIDE_RELATED_LOCATION_AREA_PARAM", "FACILITY_FILTER_PARAM", "FACILITY_ID_PARAM", "LOCATION_SOURCE", "FACILITY_NAME_PARAM", "BACK_NAVIGATION_PARAM", "DETAILS_CONTEXT_PARAM", "ENTITLEMENT_ID_PARAM", "TRACKING_FACILITY_ID", "TRACKING_FACILITY_NAME", "TRACKING_PAGE_LOAD_TIME", "INTENT_CREATION_TIME", "TYPE", "MAP", "", "creationTime", "J", "MA_DETAIL_REQUEST_CODE", "I", "MA_DETAIL_REFRESH_RESULT_CODE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFinderDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderDetailsActivity.kt\ncom/disney/wdpro/facilityui/activities/FinderDetailsActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,361:1\n1#2:362\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent n(Companion companion, Context context, x xVar, boolean z, gp.q qVar, int i, String str, String str2, com.disney.wdpro.aligator.d dVar, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                xVar = null;
            }
            return companion.m(context, xVar, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : qVar, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : str2, (i2 & Gestures.TYPE_LONG_PRESS) != 0 ? com.disney.wdpro.aligator.d.FOUNDATION : dVar, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? null : arrayList, (i2 & 1024) != 0 ? null : str4, (i2 & 2048) == 0 ? str5 : null, (i2 & 4096) != 0 ? new ArrayList() : arrayList2);
        }

        public static /* synthetic */ Intent r(Companion companion, Context context, x xVar, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                xVar = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.q(context, xVar, str);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, null, false, null, 0, null, null, null, null, null, null, null, null, 8190, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent b(@NotNull Context context, @Nullable x xVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, false, null, 0, null, null, null, null, null, null, null, null, 8188, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent c(@NotNull Context context, @Nullable x xVar, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, null, 0, null, null, null, null, null, null, null, null, 8184, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent d(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, 0, null, null, null, null, null, null, null, null, 8176, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent e(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, null, null, null, null, null, null, null, null, 8160, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent f(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, null, null, null, null, null, null, null, 8128, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent g(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, null, null, null, null, null, null, 8064, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent h(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, dVar, null, null, null, null, null, 7936, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent i(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, dVar, str3, null, null, null, null, 7680, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent j(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, null, null, null, 7168, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent k(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, str4, null, null, 6144, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent l(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4, @Nullable String str5) {
            Intrinsics.checkNotNullParameter(context, "context");
            return n(this, context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, str4, str5, null, 4096, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent m(@NotNull Context context, @Nullable x facility, boolean hideRelatedLocationArea, @Nullable gp.q facilityFilter, int locationSource, @Nullable String facilityId, @Nullable String facilityName, @Nullable com.disney.wdpro.aligator.d screenType, @Nullable String headerText, @Nullable ArrayList<String> backNavigationIdentifiers, @Nullable String deepLinkContext, @Nullable String entitlementId, @Nullable ArrayList<String> hideCtas) {
            Intrinsics.checkNotNullParameter(context, "context");
            FinderDetailsActivity.creationTime = SystemClock.elapsedRealtime();
            Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, facility);
            intent.putExtra(FinderDetailsActivity.HIDE_RELATED_LOCATION_AREA_PARAM, hideRelatedLocationArea);
            if (facilityFilter != 0) {
                intent.putExtra(FinderDetailsActivity.FACILITY_FILTER_PARAM, (Serializable) facilityFilter);
            }
            if (facilityId != null) {
                intent.putExtra("facility_id", facilityId);
            }
            if (facilityName != null) {
                intent.putExtra(FinderDetailsActivity.FACILITY_NAME_PARAM, facilityName);
            }
            if (headerText != null) {
                intent.putExtra(FinderDetailsActivity.RESORT_HEADER_PARAM, headerText);
            }
            if (locationSource != -1) {
                intent.putExtra(FinderDetailsActivity.LOCATION_SOURCE, locationSource);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) screenType);
            if (backNavigationIdentifiers != null && !backNavigationIdentifiers.isEmpty()) {
                intent.putStringArrayListExtra(FinderDetailsActivity.BACK_NAVIGATION_PARAM, backNavigationIdentifiers);
            }
            if (deepLinkContext != null) {
                intent.putExtra(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM, deepLinkContext);
            }
            if (entitlementId != null) {
                intent.putExtra(FinderDetailsActivity.ENTITLEMENT_ID_PARAM, entitlementId);
            }
            if (hideCtas != null) {
                intent.putStringArrayListExtra(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM, hideCtas);
            }
            return intent;
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent o(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return r(this, context, null, null, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent p(@NotNull Context context, @Nullable x xVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return r(this, context, xVar, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent q(@NotNull Context context, @Nullable x facility, @Nullable String facilityName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) FinderDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, facility);
            if (facilityName != null) {
                intent.putExtra(FinderDetailsActivity.FACILITY_NAME_PARAM, facilityName);
            }
            intent.putExtra(FinderDetailsActivity.TYPE, FinderDetailsActivity.MAP);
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

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context) {
        return INSTANCE.a(context);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacilityMap(@NotNull Context context) {
        return INSTANCE.o(context);
    }

    private static /* synthetic */ void getLocationSource$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(FinderDetailsActivity finderDetailsActivity) {
        if (finderDetailsActivity.getSupportFragmentManager().p0(v0.TAG) == null) {
            finderDetailsActivity.getGradientVisibilityState().c("finder", false);
        }
    }

    @NotNull
    public com.disney.wdpro.support.util.gradient.b getGradientVisibilityState() {
        com.disney.wdpro.support.util.gradient.b bVar = this.gradientVisibilityState;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gradientVisibilityState");
        return null;
    }

    @Nullable
    public SnowballHeader getHeader() {
        if (getType() == com.disney.wdpro.aligator.d.STACK) {
            return getStackComponent().getToolbar();
        }
        return null;
    }

    public final void handleIntent(@NotNull Intent intent, @Nullable Bundle savedInstanceState) {
        com.disney.wdpro.facilityui.fragments.detail.n nVarA1;
        Intrinsics.checkNotNullParameter(intent, "intent");
        boolean z = true;
        this.showGradient = !Intrinsics.areEqual(intent.getStringExtra(TYPE), MAP);
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setVisibility(8);
        }
        Serializable serializableExtra = intent.getSerializableExtra(FACILITY_PARAM);
        x xVar = serializableExtra instanceof x ? (x) serializableExtra : null;
        this.facilityName = intent.getStringExtra(FACILITY_NAME_PARAM);
        if (Intrinsics.areEqual(intent.getStringExtra(TYPE), MAP)) {
            com.google.common.base.s.p(xVar != null, "DetailMapFragment was called with no Facility", new Object[0]);
            if (savedInstanceState == null) {
                ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(xVar, true, this.facilityName)).m().p(v0.TAG).navigate();
            }
            getGradientVisibilityState().c("finder", false);
            return;
        }
        this.backNavigationIdentifiers = intent.getStringArrayListExtra(BACK_NAVIGATION_PARAM);
        String stringExtra = intent.getStringExtra(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM);
        String stringExtra2 = intent.getStringExtra(ENTITLEMENT_ID_PARAM);
        String stringExtra3 = intent.getStringExtra("facility_id");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM);
        if (xVar == null && TextUtils.isEmpty(stringExtra3)) {
            z = false;
        }
        com.google.common.base.s.p(z, "FinderDetailsActivity was called with no Facility or facility id!", new Object[0]);
        String stringExtra4 = intent.getStringExtra(RESORT_HEADER_PARAM);
        boolean booleanExtra = intent.getBooleanExtra(HIDE_RELATED_LOCATION_AREA_PARAM, false);
        Serializable serializableExtra2 = intent.getSerializableExtra(DETAILS_CONTEXT_PARAM);
        b bVar = serializableExtra2 instanceof b ? (b) serializableExtra2 : null;
        if (bVar == null) {
            bVar = b.DEFAULT;
        }
        b bVar2 = bVar;
        if (savedInstanceState != null) {
            Object serializable = savedInstanceState.getSerializable(FACILITY_FILTER_PARAM);
            if (serializable != null) {
                this.facilityFilter = (gp.q) serializable;
            }
            this.locationSource = savedInstanceState.getInt(LOCATION_SOURCE);
            return;
        }
        Object serializableExtra3 = intent.getSerializableExtra(FACILITY_FILTER_PARAM);
        if (serializableExtra3 != null) {
            this.facilityFilter = (gp.q) serializableExtra3;
        }
        int intExtra = intent.getIntExtra(LOCATION_SOURCE, 3);
        this.locationSource = intExtra;
        if (xVar == null) {
            nVarA1 = com.disney.wdpro.facilityui.fragments.detail.n.d1(stringExtra3, stringExtra4, bVar2, booleanExtra, intExtra, this.facilityName, this.backNavigationIdentifiers, stringExtra, stringExtra2, stringArrayListExtra);
            Intrinsics.checkNotNull(nVarA1);
        } else {
            nVarA1 = com.disney.wdpro.facilityui.fragments.detail.n.a1(xVar, stringExtra4, bVar2, booleanExtra, intExtra, this.facilityName, this.backNavigationIdentifiers, stringExtra, stringExtra2, stringArrayListExtra);
            Intrinsics.checkNotNull(nVarA1);
        }
        ((com.disney.wdpro.commons.d) this).navigator.v(nVarA1).p(com.disney.wdpro.facilityui.fragments.detail.n.TAG).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002 && resultCode == 1003) {
            setResult(MA_DETAIL_REFRESH_RESULT_CODE);
            finish();
        }
    }

    public void onAnalyticsModelFired(@Nullable com.disney.wdpro.analytics.m analyticsModel) {
    }

    public void onBackPressed() {
        List<bn.a> listF0 = getSupportFragmentManager().F0();
        Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
        for (bn.a aVar : listF0) {
            if (aVar != null && aVar.isVisible() && (aVar instanceof bn.a) && aVar.onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    public void onCallToActionClicked(@Nullable com.disney.wdpro.support.views.j callToAction) {
        if (callToAction instanceof com.disney.wdpro.facilityui.model.finderfilter.a) {
            ((com.disney.wdpro.commons.d) this).navigator.o(((com.disney.wdpro.facilityui.model.finderfilter.a) callToAction).e(this.facilityFilter));
            return;
        }
        ArrayList<String> arrayList = this.backNavigationIdentifiers;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (CollectionsKt.contains(arrayList, callToAction != null ? callToAction.getIdentifier() : null)) {
                ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(b0.BACK.getLink()).k());
                return;
            }
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(callToAction != null ? callToAction.getNavigationEntry() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - creationTime;
        creationTime = jElapsedRealtime;
        ((com.disney.wdpro.commons.d) this).crashHelper.trackTimedActionStart(TRACKING_PAGE_LOAD_TIME, MapsKt.mapOf(TuplesKt.to(INTENT_CREATION_TIME, Long.valueOf(jElapsedRealtime))));
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        handleIntent(intent, savedInstanceState);
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: com.disney.wdpro.facilityui.activities.d
            public final void onBackStackChanged() {
                FinderDetailsActivity.onCreate$lambda$0(this.a);
            }
        });
    }

    @Subscribe
    public final void onFindOnMapEvent(@NotNull wo.d.a event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        getGradientVisibilityState().c("finder", false);
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(event.a(), true, this.facilityName)).withAnimations(new com.disney.wdpro.support.anim.g()).p(v0.TAG).navigate();
    }

    public void onItemClicked(@Nullable NavigationEntry<?> navigationEntry, @Nullable com.disney.wdpro.commons.adapter.g recyclerViewType) {
        ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        handleIntent(intent, null);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        bundle.putSerializable(FACILITY_FILTER_PARAM, this.facilityFilter);
        bundle.putInt(LOCATION_SOURCE, this.locationSource);
    }

    public boolean overlapToolbar() {
        return true;
    }

    public void setGradientVisibilityState(@NotNull com.disney.wdpro.support.util.gradient.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.gradientVisibilityState = bVar;
    }

    @NotNull
    public Map<String, Boolean> tabGradientDefaults() {
        return MapsKt.mapOf(TuplesKt.to("finder", Boolean.valueOf(this.showGradient)));
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar) {
        return INSTANCE.b(context, xVar);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacilityMap(@NotNull Context context, @Nullable x xVar) {
        return INSTANCE.p(context, xVar);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z) {
        return INSTANCE.c(context, xVar, z);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacilityMap(@NotNull Context context, @Nullable x xVar, @Nullable String str) {
        return INSTANCE.q(context, xVar, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar) {
        return INSTANCE.d(context, xVar, z, qVar);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i) {
        return INSTANCE.e(context, xVar, z, qVar, i);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str) {
        return INSTANCE.f(context, xVar, z, qVar, i, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2) {
        return INSTANCE.g(context, xVar, z, qVar, i, str, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar) {
        return INSTANCE.h(context, xVar, z, qVar, i, str, str2, dVar);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3) {
        return INSTANCE.i(context, xVar, z, qVar, i, str, str2, dVar, str3);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList) {
        return INSTANCE.j(context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4) {
        return INSTANCE.k(context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, str4);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4, @Nullable String str5) {
        return INSTANCE.l(context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, str4, str5);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @Nullable x xVar, boolean z, @Nullable gp.q qVar, int i, @Nullable String str, @Nullable String str2, @Nullable com.disney.wdpro.aligator.d dVar, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4, @Nullable String str5, @Nullable ArrayList<String> arrayList2) {
        return INSTANCE.m(context, xVar, z, qVar, i, str, str2, dVar, str3, arrayList, str4, str5, arrayList2);
    }
}
