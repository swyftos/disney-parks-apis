package com.disney.wdpro.virtualqueue.core;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.b;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.fragments.HowToVisitFragment;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;
import com.disney.wdpro.virtualqueue.core.fragments.LeaveQueueFragment;
import com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment;
import com.disney.wdpro.virtualqueue.core.fragments.ReviewDetailsFragment;
import com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment;
import com.disney.wdpro.virtualqueue.core.fragments.VirtualQueueConfirmationFragment;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import j70.l;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import wo.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J9\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001a\u001a\u00020\u00072\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\r\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0004J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J-\u00101\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0016¢\u0006\u0004\b3\u0010\u0004R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR(\u0010]\u001a\u0004\u0018\u00010W2\b\u0010X\u001a\u0004\u0018\u00010W8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueStackActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "<init>", "()V", "Landroid/os/Bundle;", "data", "", "startFlow", "(Landroid/os/Bundle;)V", "", "title", "contentDescription", "setTitle", "(Ljava/lang/String;Ljava/lang/String;)V", "savedInstanceState", "onCreate", "onBackPressed", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "withAnims", "", "noPush", "clearHistory", "withLoginCheck", "navigateTo", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/NavigationEntry$b;ZZZ)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "navigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateBack", "addPtrHint", "(Ljava/lang/String;Z)V", "showDismissNavigation", "hideDismissNavigation", "Landroid/view/View;", "view", "addHeaderRightView", "(Landroid/view/View;)V", "requestEnableBluetooth", "requestEnableLocation", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "requestEnablePushNotifications", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "getVqRegions", "()Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "setVqRegions", "(Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;)V", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationRegionsMonitor", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "getLocationRegionsMonitor", "()Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "setLocationRegionsMonitor", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "createPartyRouter", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "getCreatePartyRouter", "()Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "setCreatePartyRouter", "(Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "_", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "header", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@b
public final class VirtualQueueStackActivity extends f implements ActivityActions {

    @Inject
    public CreatePartyFragmentRouter createPartyRouter;

    @Inject
    public DisneyLocationRegionsMonitor locationRegionsMonitor;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public VirtualQueueRegions vqRegions;

    @Inject
    public VirtualQueueThemer vqThemer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueStackActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VirtualQueueStackActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    private final void startFlow(Bundle data) {
        String string;
        String lowerCase;
        String lowerCase2;
        Fragment fragmentNewInstance;
        String string2;
        String string3;
        int i = data != null ? data.getInt(VirtualQueueConstants.FLOW_PARAM, -1) : -1;
        if (data == null || (string = data.getString(VirtualQueueConstants.QUEUE_ID_PARAM)) == null) {
            string = "";
        }
        if (data == null || (string3 = data.getString(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM)) == null) {
            lowerCase = "no";
        } else {
            lowerCase = string3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "no";
            }
        }
        if (data == null || (string2 = data.getString("isAnonymous")) == null) {
            lowerCase2 = "no";
        } else {
            lowerCase2 = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 == null) {
                lowerCase2 = "no";
            }
        }
        boolean z = data != null ? data.getBoolean("isPlanningPartyPreselectionEnabled", false) : false;
        if (i == 20003) {
            ((com.disney.wdpro.commons.d) this).navigator.v(RedeemFragment.INSTANCE.newInstance(data)).m().navigate();
            return;
        }
        if (i == 20004) {
            ((com.disney.wdpro.commons.d) this).navigator.v(LeaveQueueFragment.INSTANCE.newInstance(data)).m().navigate();
            return;
        }
        if (i == 20008) {
            ((com.disney.wdpro.commons.d) this).navigator.v(VirtualQueueConfirmationFragment.INSTANCE.newInstance(data)).m().navigate();
            return;
        }
        if (i == 20009) {
            ((com.disney.wdpro.commons.d) this).navigator.v(HubLandingFragment.INSTANCE.newInstance(data)).m().navigate();
            return;
        }
        if (!getSharedPreferences().getBoolean(VirtualQueueConstants.HAS_SHOWN_OVERVIEW_PAGE, false) && Intrinsics.areEqual(lowerCase, "no")) {
            fragmentNewInstance = HowToVisitFragment.INSTANCE.newInstance(data);
        } else if (StringsKt.isBlank(string)) {
            fragmentNewInstance = SelectQueueFragment.INSTANCE.newInstance(data);
        } else {
            if (data != null) {
                data.putBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, true);
            }
            if (Intrinsics.areEqual(lowerCase2, "yes")) {
                fragmentNewInstance = CreatePartyFragmentRouter.getCreatePartyFragment$default(getCreatePartyRouter(), data, true, false, false, 8, null);
            } else {
                fragmentNewInstance = z ? ReviewDetailsFragment.INSTANCE.newInstance(data) : CreatePartyFragmentRouter.getCreatePartyFragment$default(getCreatePartyRouter(), data, false, false, false, 14, null);
            }
        }
        ((com.disney.wdpro.commons.d) this).navigator.v(fragmentNewInstance).m().navigate();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void addHeaderRightView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SnowballHeader header = getHeader();
        if (header != null) {
            header.e(view);
        }
    }

    public final CreatePartyFragmentRouter getCreatePartyRouter() {
        CreatePartyFragmentRouter createPartyFragmentRouter = this.createPartyRouter;
        if (createPartyFragmentRouter != null) {
            return createPartyFragmentRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyRouter");
        return null;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public SnowballHeader getHeader() {
        return (SnowballHeader) findViewById(R.id.toolbar);
    }

    public final DisneyLocationRegionsMonitor getLocationRegionsMonitor() {
        DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.locationRegionsMonitor;
        if (disneyLocationRegionsMonitor != null) {
            return disneyLocationRegionsMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationRegionsMonitor");
        return null;
    }

    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final VirtualQueueRegions getVqRegions() {
        VirtualQueueRegions virtualQueueRegions = this.vqRegions;
        if (virtualQueueRegions != null) {
            return virtualQueueRegions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqRegions");
        return null;
    }

    public final VirtualQueueThemer getVqThemer() {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if (virtualQueueThemer != null) {
            return virtualQueueThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqThemer");
        return null;
    }

    public final void hideDismissNavigation() {
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateBack() {
        ActivityActions.setTitle$default(this, "", false, 2, null);
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateTo(Fragment fragment, NavigationEntry.b withAnims, boolean noPush, boolean clearHistory, boolean withLoginCheck) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ActivityActions.setTitle$default(this, "", false, 2, null);
        FragmentNavigationEntry.b bVarV = ((com.disney.wdpro.commons.d) this).navigator.v(fragment);
        if (withAnims != null) {
            bVarV.withAnimations(withAnims);
        }
        if (noPush) {
            bVarV.m();
        }
        if (clearHistory) {
            bVarV.l();
        }
        if (withLoginCheck) {
            bVarV.withLoginCheck();
        }
        bVarV.navigate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.activities.f
    public void onBackPressed() throws NoWhenBranchMatchedException {
        List<vo.a> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (vo.a aVar : listE0) {
            if ((aVar instanceof vo.a) && aVar.onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Activity, com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @Override // com.disney.wdpro.support.activities.f
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        ?? r1;
        super.onCreate(savedInstanceState);
        SnowballHeader header = getHeader();
        if (header != null) {
            final ?? r2 = this;
            header.setNavigationIcon(new c80.a((Context) r2, R.font.peptasia, l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
            header.setNavigationIconColor(androidx.core.content.a.getColor((Context) r2, R.color.disney_blue));
            header.getToolbar().setNavigationContentDescription("Close");
            header.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.a
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoWhenBranchMatchedException {
                    this.a.onBackPressed();
                }
            });
            header.h();
            r1 = r2;
        } else {
            r1 = this;
        }
        r1.startFlow(r1.getIntent().getExtras());
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.r*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1002) {
            if ((grantResults.length == 0) || grantResults[0] != 0) {
                return;
            }
            getLocationRegionsMonitor().startTracking();
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void requestEnableBluetooth() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void requestEnableLocation() {
        if (!getVqRegions().isLocationPermissionDeniedPermanently(this) && getVqRegions().isLocationEnabled()) {
            g.g(this, 1002, new wo.f[]{wo.f.LOCATION, wo.f.BACKGROUND_LOCATION});
            return;
        }
        Intent intent = new Intent(VirtualQueueFoundationActivity.APP_LOCATION_SETTINGS);
        intent.putExtra(VirtualQueueFoundationActivity.APP_PACKAGE, getPackageName());
        intent.putExtra(VirtualQueueFoundationActivity.APP_UID, getApplicationInfo().uid);
        intent.putExtra(VirtualQueueFoundationActivity.EXTRA_APP_PACKAGE, getPackageName());
        startActivity(intent);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void requestEnablePushNotifications() {
    }

    public final void setCreatePartyRouter(CreatePartyFragmentRouter createPartyFragmentRouter) {
        Intrinsics.checkNotNullParameter(createPartyFragmentRouter, "<set-?>");
        this.createPartyRouter = createPartyFragmentRouter;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void setHeader(SnowballHeader snowballHeader) {
    }

    public final void setLocationRegionsMonitor(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "<set-?>");
        this.locationRegionsMonitor = disneyLocationRegionsMonitor;
    }

    public final void setSharedPreferences(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void setTitle(String title, boolean addPtrHint) {
        String str;
        Intrinsics.checkNotNullParameter(title, "title");
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CommonHeadingAccessibility, MapsKt.mapOf(TuplesKt.to(HubLandingFragment.HEADER_TITLE, title)), null, false, 12, null);
        String string$default2 = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CommonPTRTitleAccessibility, null, false, 6, null);
        if (addPtrHint) {
            str = string$default + ", " + string$default2;
        } else {
            str = "";
        }
        setTitle(title, str);
    }

    public final void setVqRegions(VirtualQueueRegions virtualQueueRegions) {
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "<set-?>");
        this.vqRegions = virtualQueueRegions;
    }

    public final void setVqThemer(VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showDismissNavigation() {
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setNavigationIcon(new c80.a((Context) this, R.font.peptasia, R.string.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTitle(String title, String contentDescription) {
        ViewTreeObserver viewTreeObserver;
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setHeaderTitle(title);
            header.setScreenTitleContentDescriptionWithoutHeading(contentDescription);
            super/*android.app.Activity*/.setTitle(contentDescription);
            getWindow().getDecorView().sendAccessibilityEvent(32);
            RelativeLayout rightViewContainer = header.getRightViewContainer();
            if (rightViewContainer != null) {
                rightViewContainer.removeAllViews();
            }
            RelativeLayout rightViewContainer2 = header.getRightViewContainer();
            if (rightViewContainer2 == null || (viewTreeObserver = rightViewContainer2.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(header);
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateTo(NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            ActivityActions.setTitle$default(this, "", false, 2, null);
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }
}
