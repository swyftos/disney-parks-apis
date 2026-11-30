package com.disney.cruise.disneycruise.activities;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.di.ContactCrewMemberModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.viewmodels.ContactCrewMemberViewModel;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$anim;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.halfstack.adapter.items.IconHalfStackItem;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCrewMemberActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/ContactCrewMemberActivity;", "Lcom/disney/cruise/disneycruise/activities/BaseActivity;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "<init>", "()V", "", "buildHalfStackDialog", "Landroid/app/Activity;", "context", "setOrientation", "(Landroid/app/Activity;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDismissHalfStack", "onSaveInstanceStateHalfStack", "onResume", "finish", "", "item", "onItemClicked", "(Ljava/lang/Object;)V", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/viewmodels/ContactCrewMemberViewModel;", "viewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "halfStackDialog", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;", "vgsSettings", "Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;", "Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;", "bookableSettings", "Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "contactCrewMemberViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ContactCrewMemberViewModel;", "", "isPreviousHalfStackVisibleState", "Z", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactCrewMemberActivity extends BaseActivity implements HalfStackListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private OnBoardBookableSettings bookableSettings;
    private ContactCrewMemberViewModel contactCrewMemberViewModel;
    private HalfStackDialogFragment halfStackDialog;
    private boolean isPreviousHalfStackVisibleState;
    private OnBoardDclRouter onBoardDclRouter;
    private VirtualGuestServicesChatSettings vgsSettings;

    @Inject
    public DclViewModelFactory<ContactCrewMemberViewModel> viewModelFactory;

    public final DclViewModelFactory<ContactCrewMemberViewModel> getViewModelFactory() {
        DclViewModelFactory<ContactCrewMemberViewModel> dclViewModelFactory = this.viewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.cruise.disneycruise.activities.BaseActivity, com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(R$anim.half_stack_fade_in, com.disney.wdpro.R$anim.do_nothing);
        setOrientation(this);
        getWindow().setFlags(512, 512);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_contact_crew_member);
        this.vgsSettings = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideVirtualGuestServicesManager().getSettings();
        this.bookableSettings = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideOnBoardBookableSettings();
        this.onBoardDclRouter = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideOnBoardDclRouter();
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = ((DclApplication) application).getDclOnBoardAuthenticationComponent();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.go.disney.disneycruise.app.navigation.DclBaseActivity");
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        ContactCrewMemberViewModel contactCrewMemberViewModel = null;
        if (onBoardDclRouter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardDclRouter");
            onBoardDclRouter = null;
        }
        dclOnBoardAuthenticationComponent.plus(new ContactCrewMemberModule(this, onBoardDclRouter)).inject(this);
        ContactCrewMemberViewModel contactCrewMemberViewModel2 = (ContactCrewMemberViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(ContactCrewMemberViewModel.class);
        this.contactCrewMemberViewModel = contactCrewMemberViewModel2;
        if (contactCrewMemberViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactCrewMemberViewModel");
        } else {
            contactCrewMemberViewModel = contactCrewMemberViewModel2;
        }
        contactCrewMemberViewModel.getDismissHalfStackDialog().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.activities.ContactCrewMemberActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContactCrewMemberActivity.onCreate$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        buildHalfStackDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(ContactCrewMemberActivity contactCrewMemberActivity, Boolean bool) {
        HalfStackDialogFragment halfStackDialogFragment = contactCrewMemberActivity.halfStackDialog;
        if (halfStackDialogFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialog");
            halfStackDialogFragment = null;
        }
        halfStackDialogFragment.dismiss();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onDismissHalfStack() {
        if (!this.isPreviousHalfStackVisibleState) {
            finish();
        }
        this.isPreviousHalfStackVisibleState = false;
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onSaveInstanceStateHalfStack() {
        this.isPreviousHalfStackVisibleState = true;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.isPreviousHalfStackVisibleState = false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(com.disney.wdpro.R$anim.pull_up_from_bottom, R$anim.half_stack_fade_out);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onItemClicked(Object item) {
        ContactCrewMemberViewModel contactCrewMemberViewModel = this.contactCrewMemberViewModel;
        if (contactCrewMemberViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactCrewMemberViewModel");
            contactCrewMemberViewModel = null;
        }
        contactCrewMemberViewModel.onItemClicked(item);
    }

    private final void buildHalfStackDialog() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
        String string = getString(R$string.crew_header_half_stack);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        HalfStackDialogFragment halfStackDialogFragment = null;
        arrayListNewArrayList.add(new HeaderHalfStackItem(string, null, 2, null));
        ArrayList arrayListNewArrayList2 = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList2, "newArrayList(...)");
        VirtualGuestServicesChatSettings virtualGuestServicesChatSettings = this.vgsSettings;
        if (virtualGuestServicesChatSettings == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vgsSettings");
            virtualGuestServicesChatSettings = null;
        }
        if (virtualGuestServicesChatSettings.isFeatureEnabled() && getGuestData().canChatWithCrewMember()) {
            String string2 = getString(R$string.crew_chat_now_font_icon);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(R$string.crew_chat_now_item_half_stack);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Integer numValueOf = Integer.valueOf(R$color.polaris_active_teal);
            VirtualGuestServicesChatSettings virtualGuestServicesChatSettings2 = this.vgsSettings;
            if (virtualGuestServicesChatSettings2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vgsSettings");
                virtualGuestServicesChatSettings2 = null;
            }
            arrayListNewArrayList2.add(new IconHalfStackItem(string2, string3, "CHAT_NOW", numValueOf, virtualGuestServicesChatSettings2.getRemoteConfig().getDeepLinkGuestServicesContactsScreen()));
        }
        OnBoardBookableSettings onBoardBookableSettings = this.bookableSettings;
        if (onBoardBookableSettings == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookableSettings");
            onBoardBookableSettings = null;
        }
        if (onBoardBookableSettings.isBookableEnabled()) {
            String string4 = getString(R$string.crew_book_appointment_font_icon);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = getString(R$string.crew_book_appointment_item_half_stack);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            Integer numValueOf2 = Integer.valueOf(R$color.polaris_active_teal);
            OnBoardBookableSettings onBoardBookableSettings2 = this.bookableSettings;
            if (onBoardBookableSettings2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookableSettings");
                onBoardBookableSettings2 = null;
            }
            arrayListNewArrayList2.add(new IconHalfStackItem(string4, string5, "BOOK_APPOINTMENT", numValueOf2, onBoardBookableSettings2.getRemoteConfig().getDeepLinkAppointmentsHub()));
        }
        HalfStackDialogFragment halfStackDialogFragmentNewInstance$default = HalfStackDialogFragment.Companion.newInstance$default(HalfStackDialogFragment.INSTANCE, new HalfStackDto(arrayListNewArrayList, arrayListNewArrayList2, CollectionsKt.emptyList()), R$style.TransparentHalfStackDialogTheme, true, false, null, 24, null);
        this.halfStackDialog = halfStackDialogFragmentNewInstance$default;
        if (halfStackDialogFragmentNewInstance$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialog");
        } else {
            halfStackDialogFragment = halfStackDialogFragmentNewInstance$default;
        }
        halfStackDialogFragment.show(getSupportFragmentManager(), "CrewHalfStack");
    }

    private final void setOrientation(Activity context) {
        context.setRequestedOrientation(1);
    }

    /* JADX INFO: compiled from: ContactCrewMemberActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/ContactCrewMemberActivity$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry<?> getNavigationEntry(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NavigationEntry<Intent> navigationEntryBuild2 = new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) ContactCrewMemberActivity.class)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
