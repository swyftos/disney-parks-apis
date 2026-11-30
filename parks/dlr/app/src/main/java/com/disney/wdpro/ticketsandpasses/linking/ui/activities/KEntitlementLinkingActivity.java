package com.disney.wdpro.ticketsandpasses.linking.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.EntitlementLinkingDownFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment;
import com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.linking.utils.AdjustFontScaleUtils;
import com.disney.wdpro.ticketsandpasses.service.model.ModelConstants;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001gB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J!\u0010\u001c\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J%\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R$\u00107\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b7\u0010*R\u001c\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001c\u0010_\u001a\b\u0012\u0002\b\u0003\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010dR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0011\u0010f\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\be\u0010/¨\u0006h"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/activities/KEntitlementLinkingActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/listeners/OnTicketsAndPassesLinkingListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentAddGuestListener;", "<init>", "()V", "", "initConfiguration", "showAppropriateLinkMethod", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "onResume", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "entitlement", "", EntitlementLinkingConstants.KEY_LINKING_IS_FROM_SCANNER_FLOW, "showLinkingConfirmation", "(Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;Z)V", "showWillCallOrderErrorScreen", "dismissKeyboard", "Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;", ModelConstants.ENTITLEMENT_RESPONSE, "isSuccess", "onLinkComplete", "(Lcom/disney/wdpro/ticketsandpasses/service/model/tms/EntitlementResponse;Z)V", "Landroid/content/Intent;", "intent", "startActivity", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "assignTicketFragment", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "friends", "onAddGuestItemClick", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;Ljava/util/List;)V", "useThirdLevelAnimation", "()Z", "", TicketsAndPassesConstants.KEY_ENTITLEMENT_ID, "Ljava/lang/String;", "getEntitlementId", "()Ljava/lang/String;", "setEntitlementId", "(Ljava/lang/String;)V", "isRoomWithTicketsLinkingAvailable", "Z", "isAlphaNumericKeyboard", EntitlementLinkingConstants.KEY_IS_FRIENDS_AND_FAMILY_ASSIGN_AVAILABLE, "value", "isFastPassEnabled", "Ljava/lang/Class;", "startingClass", "Ljava/lang/Class;", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "entitlementLinkingConfiguration", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "getEntitlementLinkingConfiguration", "()Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "setEntitlementLinkingConfiguration", "(Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "linkResourceManager", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "getLinkResourceManager", "()Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "setLinkResourceManager", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", EntitlementLinkingConstants.KEY_EXIT_NAVIGATION, "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "getAccessibilityScreenName", "accessibilityScreenName", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public class KEntitlementLinkingActivity extends f implements OnTicketsAndPassesLinkingListener, AssignTicketFragment.AssignTicketFragmentAddGuestListener {

    @NotNull
    public static final String PENDING_NAVIGATION_KEY = "pendingNavigation";

    @NotNull
    public static final String PREFIX_PHONE_NUMBER = "tel:";

    @NotNull
    private static final String SCANNER_FRAGMENT_TAG = "scannerFragment";

    @NotNull
    public static final String SUCCESS = "success";

    @Inject
    public a appVersionUtils;

    @Inject
    public com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @Nullable
    private LinkingEntitlement entitlement;

    @Nullable
    private String entitlementId;

    @Inject
    public EntitlementLinkingConfiguration entitlementLinkingConfiguration;

    @Nullable
    private NavigationEntry<?> exitNavigation;
    private boolean isAlphaNumericKeyboard;
    private boolean isFastPassEnabled;
    private boolean isFriendsAndFamilyAssignAvailable;
    private boolean isFromScannerFlow;
    private boolean isRoomWithTicketsLinkingAvailable;

    @Inject
    public LinkResourceManager linkResourceManager;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private SnowballHeader snowballHeader;

    @Nullable
    private Class<?> startingClass;

    /* JADX WARN: Multi-variable type inference failed */
    private final void initConfiguration() {
        this.isRoomWithTicketsLinkingAvailable = getIntent().getBooleanExtra(EntitlementLinkingConstants.KEY_IS_ROOM_TICKETS_LINKING_AVAILABLE, false);
        this.isAlphaNumericKeyboard = getIntent().getBooleanExtra(EntitlementLinkingConstants.KEY_IS_ALPHANUMERIC_KEYBOARD_AVAILABLE, false);
        this.isFriendsAndFamilyAssignAvailable = getIntent().getBooleanExtra(EntitlementLinkingConstants.KEY_IS_FRIENDS_AND_FAMILY_ASSIGN_AVAILABLE, false);
        this.isFastPassEnabled = getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForFastPass"), false);
        this.startingClass = (Class) getIntent().getSerializableExtra(EntitlementLinkingConstants.KEY_LINKING_STARTING_CLASS);
        this.entitlement = (LinkingEntitlement) getIntent().getParcelableExtra("entitlement");
        this.isFromScannerFlow = getIntent().getBooleanExtra(EntitlementLinkingConstants.KEY_LINKING_IS_FROM_SCANNER_FLOW, false);
    }

    private final void showAppropriateLinkMethod() {
        if (Intrinsics.areEqual(this.startingClass, EntitlementLinkingDownFragment.class)) {
            showWillCallOrderErrorScreen();
            return;
        }
        LinkingEntitlement linkingEntitlement = this.entitlement;
        if (linkingEntitlement != null) {
            showLinkingConfirmation(linkingEntitlement, this.isFromScannerFlow);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener
    public void dismissKeyboard() {
        if (getCurrentFocus() != null) {
            Object systemService = getApplicationContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            View currentFocus = getCurrentFocus();
            Intrinsics.checkNotNull(currentFocus);
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String getAccessibilityScreenName() {
        return getLinkResourceManager().getCodeCaptureText("navigationTitle") + TicketsAndPassesConstants.SINGLE_SPACE + getString(R.string.accessibility_screen);
    }

    @NotNull
    public final a getAppVersionUtils() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.httpclient.authentication.f getAuthenticationManager() {
        com.disney.wdpro.httpclient.authentication.f fVar = this.authenticationManager;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final EntitlementLinkingConfiguration getEntitlementLinkingConfiguration() {
        EntitlementLinkingConfiguration entitlementLinkingConfiguration = this.entitlementLinkingConfiguration;
        if (entitlementLinkingConfiguration != null) {
            return entitlementLinkingConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfiguration");
        return null;
    }

    public int getLayoutResourceId() {
        return R.layout.activity_tickets_and_passes_link_pass;
    }

    @NotNull
    public final LinkResourceManager getLinkResourceManager() {
        LinkResourceManager linkResourceManager = this.linkResourceManager;
        if (linkResourceManager != null) {
            return linkResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkResourceManager");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    /* JADX INFO: renamed from: isFastPassEnabled, reason: from getter */
    public final boolean getIsFastPassEnabled() {
        return this.isFastPassEnabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAddGuestItemClick(@NotNull AssignTicketFragment assignTicketFragment, @NotNull List<? extends UIPerson> friends) {
        Intrinsics.checkNotNullParameter(assignTicketFragment, "assignTicketFragment");
        Intrinsics.checkNotNullParameter(friends, "friends");
        FragmentNavigationEntry fragmentNavigationEntryK = ((d) this).navigator.v(AddGuestFragment.Companion.newInstance(friends)).k();
        c cVar = ((d) this).navigator;
        AddGuestActivity.Companion companion = AddGuestActivity.Companion;
        Intrinsics.checkNotNull(fragmentNavigationEntryK);
        cVar.w(companion.createIntent(this, fragmentNavigationEntryK)).withAnimations(new com.disney.wdpro.support.anim.d()).v(EntitlementLinkingActivity.CODE_RESERVATION_REQUEST).navigate();
        Map mapR = ((d) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("TktsandPass", "TktsandPass");
        ((d) this).analyticsHelper.b("AddGuest", mapR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getStackComponent().showDismissNavigation();
        AdjustFontScaleUtils.adjustFontScale(this, getResources().getConfiguration());
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider");
        ((EntitlementLinkingComponentProvider) application).getTicketsAndPassesLinkingComponent().inject(this);
        initConfiguration();
        SnowballHeader toolbar = getStackComponent().getToolbar();
        this.snowballHeader = toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
            toolbar = null;
        }
        toolbar.getDividerView().setVisibility(0);
        if (savedInstanceState == null || !getIntent().hasExtra(PENDING_NAVIGATION_KEY)) {
            showAppropriateLinkMethod();
        } else {
            FragmentNavigationEntry parcelableExtra = getIntent().getParcelableExtra(PENDING_NAVIGATION_KEY);
            Intrinsics.checkNotNull(parcelableExtra);
            ((d) this).navigator.o(parcelableExtra);
        }
        this.exitNavigation = getIntent().getParcelableExtra(EntitlementLinkingConstants.KEY_EXIT_NAVIGATION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener
    public void onLinkComplete(@Nullable EntitlementResponse entitlementResponse, boolean isSuccess) {
        NavigationEntry<?> navigationEntry = this.exitNavigation;
        if (navigationEntry != null) {
            Intrinsics.checkNotNull(navigationEntry);
            Object target = navigationEntry.getTarget();
            Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
            Intent intent = (Intent) target;
            intent.putExtra(ModelConstants.ENTITLEMENT_RESPONSE, entitlementResponse);
            intent.putExtra("successMessage", getLinkResourceManager().getAssignmentText("successMessage"));
            intent.putExtra("success", isSuccess);
            ((d) this).navigator.o(this.exitNavigation);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra(ModelConstants.ENTITLEMENT_RESPONSE, entitlementResponse);
            intent2.putExtra("successMessage", getLinkResourceManager().getAssignmentText("successMessage"));
            intent2.putExtra("success", isSuccess);
            setResult(-1, intent2);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        String accessibilityScreenName = getAccessibilityScreenName();
        setTitle(accessibilityScreenName);
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
            snowballHeader = null;
        }
        snowballHeader.setTitleContentDescription(accessibilityScreenName);
    }

    public final void setAppVersionUtils(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setAuthenticationManager(@NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.authenticationManager = fVar;
    }

    public final void setEntitlementId(@Nullable String str) {
        this.entitlementId = str;
    }

    public final void setEntitlementLinkingConfiguration(@NotNull EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        Intrinsics.checkNotNullParameter(entitlementLinkingConfiguration, "<set-?>");
        this.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
    }

    public final void setLinkResourceManager(@NotNull LinkResourceManager linkResourceManager) {
        Intrinsics.checkNotNullParameter(linkResourceManager, "<set-?>");
        this.linkResourceManager = linkResourceManager;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener
    public void showLinkingConfirmation(@NotNull LinkingEntitlement entitlement, boolean isFromScannerFlow) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        FragmentNavigationEntry.b bVarL = this.isFriendsAndFamilyAssignAvailable ? ((d) this).navigator.v(KEntitlementLinkingConfirmFriendsAndFamilyFragment.INSTANCE.newInstance(entitlement, isFromScannerFlow)).l() : ((d) this).navigator.v(KEntitlementLinkingConfirmFragment.INSTANCE.newInstance(entitlement, isFromScannerFlow)).l();
        bVarL.m();
        bVarL.withAnimations(new com.disney.wdpro.support.anim.d());
        bVarL.navigate();
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener
    public void showWillCallOrderErrorScreen() {
        dismissKeyboard();
        FragmentNavigationEntry.b bVarL = ((d) this).navigator.v(EntitlementLinkingDownFragment.newInstance()).withAnimations(new e()).l();
        bVarL.m();
        bVarL.withAnimations(new com.disney.wdpro.support.anim.d());
        bVarL.navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivity(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            super/*android.content.Context*/.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }

    public boolean useThirdLevelAnimation() {
        return false;
    }
}
