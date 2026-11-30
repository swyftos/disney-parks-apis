package com.disney.wdpro.dine.mvvm.modify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity;
import com.disney.wdpro.dine.mvvm.common.view.ext.ActivityExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.dfm.DineDownScreenFragment;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity;", "Lcom/disney/wdpro/dine/mvvm/common/view/DineStackActivity;", "<init>", "()V", "", "applyEnableDismissButtonFromExtras", "", "isEnterTransition", "applyPendingAnimationsFromExtras", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifyModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityViewModel;", "dineActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "modifyActivityViewModel$delegate", "Lkotlin/Lazy;", "getModifyActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityViewModel;", "modifyActivityViewModel", "Companion", "AnimationType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyReservationFlowActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationFlowActivity.kt\ncom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,123:1\n1401#2,2:124\n19#3,3:126\n22#3:130\n19#4:129\n*S KotlinDebug\n*F\n+ 1 ModifyReservationFlowActivity.kt\ncom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity\n*L\n78#1:124,2\n31#1:126,3\n31#1:130\n31#1:129\n*E\n"})
public final class ModifyReservationFlowActivity extends DineStackActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXTRA_ANIMATION_TYPE = "EXTRA_ANIMATION_TYPE";

    @NotNull
    private static final String EXTRA_ENABLE_DISMISS_BUTTON = "EXTRA_ENABLE_DISMISS_BUTTON";

    @NotNull
    private static final String EXTRA_MODIFY_SESSION = "EXTRA_MODIFY_SESSION";
    public static final int MODIFY_SUCCESS_REQUEST_CODE = 100;

    @Inject
    public k<ModifyReservationActivityViewModel> dineActivityViewModelFactory;

    /* JADX INFO: renamed from: modifyActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifyActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.b
        public final Object invoke() {
            return ModifyReservationFlowActivity.modifyActivityViewModel_delegate$lambda$0(this.a);
        }
    });
    private ModifySession modifyModel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity$AnimationType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FROM_BOTTOM", "FROM_RIGHT", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AnimationType {
        FROM_BOTTOM(0),
        FROM_RIGHT(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        AnimationType(int i) {
            this.value = i;
        }

        @NotNull
        public static EnumEntries<AnimationType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity$Companion;", "", "<init>", "()V", "MODIFY_SUCCESS_REQUEST_CODE", "", ModifyReservationFlowActivity.EXTRA_MODIFY_SESSION, "", ModifyReservationFlowActivity.EXTRA_ANIMATION_TYPE, ModifyReservationFlowActivity.EXTRA_ENABLE_DISMISS_BUTTON, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "modifySession", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "enableDismissButton", "", "animationType", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationFlowActivity$AnimationType;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, ModifySession modifySession, boolean z, AnimationType animationType, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                animationType = AnimationType.FROM_BOTTOM;
            }
            return companion.createIntent(context, modifySession, z, animationType);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull ModifySession modifySession, boolean enableDismissButton, @NotNull AnimationType animationType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(modifySession, "modifySession");
            Intrinsics.checkNotNullParameter(animationType, "animationType");
            Intent intent = new Intent(context, (Class<?>) ModifyReservationFlowActivity.class);
            intent.putExtra(ModifyReservationFlowActivity.EXTRA_MODIFY_SESSION, modifySession);
            intent.putExtra(ModifyReservationFlowActivity.EXTRA_ANIMATION_TYPE, animationType.getValue());
            intent.putExtra(ModifyReservationFlowActivity.EXTRA_ENABLE_DISMISS_BUTTON, enableDismissButton);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            try {
                iArr[AnimationType.FROM_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationType.FROM_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyEnableDismissButtonFromExtras() {
        Bundle extras = getIntent().getExtras();
        if (extras == null || extras.getBoolean(EXTRA_ENABLE_DISMISS_BUTTON, true)) {
            return;
        }
        hideDismissNavigation();
        disableAutoDismissNavigation();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void applyPendingAnimationsFromExtras(boolean isEnterTransition) throws NoWhenBranchMatchedException {
        AnimationType animationType;
        Bundle extras = getIntent().getExtras();
        int i = extras != null ? extras.getInt(EXTRA_ANIMATION_TYPE, AnimationType.FROM_BOTTOM.getValue()) : AnimationType.FROM_BOTTOM.getValue();
        AnimationType[] animationTypeArrValues = AnimationType.values();
        int length = animationTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                animationType = null;
                break;
            }
            animationType = animationTypeArrValues[i2];
            if (animationType.getValue() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (animationType == null) {
            animationType = AnimationType.FROM_BOTTOM;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[animationType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (isEnterTransition) {
            ActivityExtensionsKt.overridePendingTransitionEnterNextAnimation(this);
        } else {
            ActivityExtensionsKt.overridePendingTransitionExitNextAnimation(this);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull ModifySession modifySession, boolean z, @NotNull AnimationType animationType) {
        return INSTANCE.createIntent(context, modifySession, z, animationType);
    }

    private final ModifyReservationActivityViewModel getModifyActivityViewModel() {
        return (ModifyReservationActivityViewModel) this.modifyActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModifyReservationActivityViewModel modifyActivityViewModel_delegate$lambda$0(ModifyReservationFlowActivity modifyReservationFlowActivity) {
        return (ModifyReservationActivityViewModel) v1.f(modifyReservationFlowActivity, modifyReservationFlowActivity.getDineActivityViewModelFactory()).a(ModifyReservationActivityViewModel.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void finish() throws NoWhenBranchMatchedException {
        super.finish();
        applyPendingAnimationsFromExtras(false);
    }

    @NotNull
    public final k<ModifyReservationActivityViewModel> getDineActivityViewModelFactory() {
        k<ModifyReservationActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        ModifySession modifySession;
        if (savedInstanceState == null || !savedInstanceState.containsKey(EXTRA_MODIFY_SESSION)) {
            modifySession = (ModifySession) getIntent().getParcelableExtra(EXTRA_MODIFY_SESSION);
            if (modifySession == null) {
                throw new IllegalStateException("DiningItem can't be null. Make sure you call createIntent method.");
            }
        } else {
            Parcelable parcelable = savedInstanceState.getParcelable(EXTRA_MODIFY_SESSION);
            Intrinsics.checkNotNull(parcelable);
            modifySession = (ModifySession) parcelable;
        }
        this.modifyModel = modifySession;
        super.onCreate(savedInstanceState);
        applyPendingAnimationsFromExtras(true);
        applyEnableDismissButtonFromExtras();
        ModifyReservationActivityViewModel modifyActivityViewModel = getModifyActivityViewModel();
        ModifySession modifySession2 = this.modifyModel;
        ModifySession modifySession3 = null;
        if (modifySession2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modifyModel");
            modifySession2 = null;
        }
        modifyActivityViewModel.startFlow(modifySession2);
        if (savedInstanceState == null) {
            ModifySession modifySession4 = this.modifyModel;
            if (modifySession4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modifyModel");
            } else {
                modifySession3 = modifySession4;
            }
            String id = modifySession3.getFinderItem().getId();
            if (getModifyActivityViewModel().isDineEnabled() && getModifyActivityViewModel().isPrepaidDineTSREnabled(id) && getModifyActivityViewModel().isDinePackageEnabled(id) && getModifyActivityViewModel().isDineShowEnabled(id)) {
                ((d) this).navigator.o(ModifyReservationFragment.INSTANCE.createNavigationEntry());
            } else {
                ((d) this).navigator.v(DineDownScreenFragment.INSTANCE.newInstance()).m().navigate();
            }
        }
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        onLoginDataEvent(loginEvent);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.DineStackActivity
    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ModifySession modifySession = this.modifyModel;
        if (modifySession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modifyModel");
            modifySession = null;
        }
        outState.putParcelable(EXTRA_MODIFY_SESSION, modifySession);
    }

    public final void setDineActivityViewModelFactory(@NotNull k<ModifyReservationActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }
}
