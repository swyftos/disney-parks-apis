package com.disney.wdpro.eservices_ui.resort.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.HeaderExtensionKt;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.activities.n;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.j;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.squareup.otto.Subscribe;
import gp.x;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001#B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/activities/LearnMoreActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/views/CTASection$c;", "Landroidx/fragment/app/FragmentManager$o;", "<init>", "()V", "", "setupToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "overlapToolbar", "()Z", "onBackStackChanged", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "finderItemEvent", "onFinderItemRetrieved", "(Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;)V", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "Lwo/d$a;", MMEConstants.CUSTOM_INFO_LOG, "onFindOnMapFacilityEvent", "(Lwo/d$a;)V", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "commonManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "getCommonManager", "()Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "setCommonManager", "(Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;)V", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LearnMoreActivity extends f implements CTASection.c, FragmentManager.o {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_FACILITY_ID = "extra_facility_id";

    @NotNull
    public static final String FACILITY_ENTITY_TYPE = ";entityType=guest-service";

    @Inject
    public CommonsManager commonManager;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/activities/LearnMoreActivity$Companion;", "", "<init>", "()V", "EXTRA_FACILITY_ID", "", "FACILITY_ENTITY_TYPE", "createLearnMoreActivity", "Lcom/disney/wdpro/eservices_ui/resort/ui/activities/LearnMoreActivity;", "createIntentToOpenLearnMoreLink", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentToOpenLearnMoreLink(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) LearnMoreActivity.class);
            intent.putExtra(LearnMoreActivity.EXTRA_FACILITY_ID, DeepLinkUriParserUtils.getLearnMoreLFacilityId(uri));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final LearnMoreActivity createLearnMoreActivity() {
            return new LearnMoreActivity();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentToOpenLearnMoreLink(@NotNull Context context, @NotNull Uri uri) {
        return INSTANCE.createIntentToOpenLearnMoreLink(context, uri);
    }

    @JvmStatic
    @NotNull
    public static final LearnMoreActivity createLearnMoreActivity() {
        return INSTANCE.createLearnMoreActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupToolbar() {
        n stackComponent = getStackComponent();
        stackComponent.hideToolbarBackground();
        stackComponent.hideDismissNavigation();
        stackComponent.getToolbar().setNavigationIconColor(androidx.core.content.a.getColor(this, R.color.dk_transparent_white));
    }

    @NotNull
    public final CommonsManager getCommonManager() {
        CommonsManager commonsManager = this.commonManager;
        if (commonsManager != null) {
            return commonsManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonManager");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super.onBackStackChangeStarted(fragment, z);
    }

    public void onBackStackChanged() {
        getStackComponent().onBackStackChanged();
        getStackComponent().hideDismissNavigation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCallToActionClicked(@Nullable j callToAction) {
        NavigationEntry navigationEntry = callToAction != null ? callToAction.getNavigationEntry() : null;
        if (navigationEntry instanceof FragmentNavigationEntry) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b((FragmentNavigationEntry) navigationEntry).o(com.disney.wdpro.eservices_ui.R.id.resort_fragment_container).k());
            return;
        }
        if (!(navigationEntry instanceof DeepLinkNavigationEntry)) {
            if ((navigationEntry instanceof IntentNavigationEntry) || (navigationEntry instanceof DialogFragmentNavigationEntry)) {
                ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
                return;
            }
            return;
        }
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        String string = ((Uri) ((DeepLinkNavigationEntry) navigationEntry).getTarget()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        cVar.o(new IntentNavigationEntry.b(q0.c(q0.a(this, string))).m());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Intent intent;
        String stringExtra;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
        setContentView(com.disney.wdpro.eservices_ui.R.layout.activity_base);
        SnowballHeader header = HeaderExtensionKt.getHeader(this);
        header.hide();
        View dividerView = header.getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility(8);
        }
        if (savedInstanceState == null && (intent = getIntent()) != null && (stringExtra = intent.getStringExtra(EXTRA_FACILITY_ID)) != null) {
            if (StringsKt.contains$default(stringExtra, FACILITY_ENTITY_TYPE, false, 2, (Object) null)) {
                getCommonManager().getFinderItem(stringExtra);
            } else {
                getCommonManager().getFinderItem(stringExtra + FACILITY_ENTITY_TYPE);
            }
        }
        setupToolbar();
    }

    @Subscribe
    public final void onFindOnMapFacilityEvent(@NotNull wo.d.a event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(event.a(), true)).o(com.disney.wdpro.eservices_ui.R.id.fragment_container).withAnimations(new g()).navigate();
    }

    @Subscribe
    public final void onFinderItemRetrieved(@NotNull CommonsManager.FinderItemEvent finderItemEvent) {
        Intrinsics.checkNotNullParameter(finderItemEvent, "finderItemEvent");
        x xVar = (x) finderItemEvent.getPayload();
        if (xVar != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(com.disney.wdpro.facilityui.fragments.detail.n.Z0(xVar, null, FinderDetailsActivity.b.DEFAULT, false, 3)).p(com.disney.wdpro.facilityui.fragments.detail.n.TAG).o(com.disney.wdpro.eservices_ui.R.id.fragment_container).withAnimations(new g()).m().navigate();
        }
    }

    public boolean overlapToolbar() {
        return true;
    }

    public final void setCommonManager(@NotNull CommonsManager commonsManager) {
        Intrinsics.checkNotNullParameter(commonsManager, "<set-?>");
        this.commonManager = commonsManager;
    }
}
