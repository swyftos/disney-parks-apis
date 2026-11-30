package com.disney.wdpro.virtualqueue.core;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.b;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.fragments.DetailFragment;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wo.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0017\u001a\u00020\u00072\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\"\u0010\tJ)\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\r\u0010*J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J-\u00105\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u001e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n012\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0004R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bM\u0010 ¨\u0006P"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueFoundationActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "<init>", "()V", "Landroid/os/Bundle;", "data", "", "startFlow", "(Landroid/os/Bundle;)V", "", "title", "contentDescription", "setTitle", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/aligator/NavigationEntry$b;", "withAnims", "", "noPush", "clearHistory", "withLoginCheck", "navigateTo", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/aligator/NavigationEntry$b;ZZZ)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "navigationEntry", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateBack", "", "getLayoutResourceId", "()I", "savedInstanceState", "onCreate", "requestCode", "resultCode", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "addPtrHint", "(Ljava/lang/String;Z)V", "Landroid/view/View;", "view", "addHeaderRightView", "(Landroid/view/View;)V", "requestEnableBluetooth", "requestEnableLocation", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "requestEnablePushNotifications", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationRegionsMonitor", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "getLocationRegionsMonitor", "()Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "setLocationRegionsMonitor", "(Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "header", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "getContentContainerId", "contentContainerId", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@b
public final class VirtualQueueFoundationActivity extends f implements ActivityActions {
    public static final String APP_LOCATION_SETTINGS = "android.settings.LOCATION_SOURCE_SETTINGS";
    public static final String APP_NOTIFICATIONS_SETTINGS = "android.settings.APP_NOTIFICATION_SETTINGS";
    public static final String APP_PACKAGE = "app_package";
    public static final String APP_UID = "app_uid";
    public static final String EXTRA_APP_PACKAGE = "android.provider.extra.APP_PACKAGE";
    public static final int REQUEST_ENABLE_BLUETOOTH = 1001;
    public static final int REQUEST_ENABLE_LOCATION = 1002;
    private SnowballHeader header;

    @Inject
    public DisneyLocationRegionsMonitor locationRegionsMonitor;

    @Inject
    public VirtualQueueThemer vqThemer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueFoundationActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "APP_NOTIFICATIONS_SETTINGS", "", "APP_LOCATION_SETTINGS", "APP_PACKAGE", "APP_UID", "EXTRA_APP_PACKAGE", "REQUEST_ENABLE_BLUETOOTH", "", "REQUEST_ENABLE_LOCATION", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VirtualQueueFoundationActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            return intent;
        }

        private Companion() {
        }
    }

    private final void startFlow(Bundle data) {
        ((com.disney.wdpro.commons.d) this).navigator.v((data != null ? data.getInt(VirtualQueueConstants.FLOW_PARAM, -1) : -1) == 20007 ? DetailFragment.INSTANCE.newInstance(data) : MyQueuesFragment.INSTANCE.newInstance(data)).m().navigate();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void addHeaderRightView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SnowballHeader header = getHeader();
        if (header != null) {
            header.e(view);
        }
    }

    @Override // com.disney.wdpro.support.activities.f
    protected int getContentContainerId() {
        return R.id.container;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public SnowballHeader getHeader() {
        return this.header;
    }

    @Override // com.disney.wdpro.support.activities.f
    public int getLayoutResourceId() {
        return R.layout.vq_foundation_base;
    }

    public final DisneyLocationRegionsMonitor getLocationRegionsMonitor() {
        DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = this.locationRegionsMonitor;
        if (disneyLocationRegionsMonitor != null) {
            return disneyLocationRegionsMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationRegionsMonitor");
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

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateBack() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateTo(Fragment fragment, NavigationEntry.b withAnims, boolean noPush, boolean clearHistory, boolean withLoginCheck) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(resultCode, resultCode, data);
        if (requestCode == 1001 && resultCode == -1) {
            startFlow(null);
        }
        if (resultCode == -1) {
            if ((data != null ? data.getExtras() : null) != null) {
                List<MyQueuesFragment> listE0 = getSupportFragmentManager().E0();
                Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
                for (MyQueuesFragment myQueuesFragment : listE0) {
                    if (myQueuesFragment instanceof MyQueuesFragment) {
                        myQueuesFragment.refresh(data.getExtras());
                    }
                }
            }
        }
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
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.f
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super.onCreate(savedInstanceState);
        setHeader((SnowballHeader) findViewById(R.id.snowballHeader));
        SnowballHeader header = getHeader();
        if (header != null) {
            header.h();
        }
        startFlow(getIntent().getExtras());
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
        startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1001);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void requestEnableLocation() {
        wo.f fVar = wo.f.LOCATION;
        if (!g.b(this, fVar)) {
            g.g(this, 1002, new wo.f[]{fVar, wo.f.BACKGROUND_LOCATION});
            return;
        }
        Intent intent = new Intent(APP_LOCATION_SETTINGS);
        intent.putExtra(APP_PACKAGE, getPackageName());
        intent.putExtra(APP_UID, getApplicationInfo().uid);
        intent.putExtra(EXTRA_APP_PACKAGE, getPackageName());
        startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void requestEnablePushNotifications() {
        Intent intent = new Intent(APP_NOTIFICATIONS_SETTINGS);
        intent.putExtra(APP_PACKAGE, getPackageName());
        intent.putExtra(APP_UID, getApplicationInfo().uid);
        intent.putExtra(EXTRA_APP_PACKAGE, getPackageName());
        startActivity(intent);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void setHeader(SnowballHeader snowballHeader) {
        this.header = snowballHeader;
    }

    public final void setLocationRegionsMonitor(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "<set-?>");
        this.locationRegionsMonitor = disneyLocationRegionsMonitor;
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

    public final void setVqThemer(VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions
    public void navigateTo(NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTitle(String title, String contentDescription) {
        SnowballHeader header = getHeader();
        if (header != null) {
            header.setHeaderTitle(title);
            header.setScreenTitleContentDescriptionWithoutHeading(contentDescription);
            super/*android.app.Activity*/.setTitle(contentDescription);
            getWindow().getDecorView().sendAccessibilityEvent(32);
        }
    }
}
