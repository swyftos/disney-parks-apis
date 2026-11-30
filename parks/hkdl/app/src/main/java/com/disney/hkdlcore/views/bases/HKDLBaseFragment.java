package com.disney.hkdlcore.views.bases;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.interfaces.ViewBindingOwner;
import com.disney.hkdlcore.views.maintenance.IMaintenance;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.wdpro.support.widget.Loader;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.r0;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u0000 I*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005:\u0001IB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\b*\u00028\u0000H&¢\u0006\u0004\b!\u0010\"J-\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010)J!\u0010!\u001a\u00020\b2\u0006\u0010*\u001a\u00020'2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b!\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0007J\r\u00102\u001a\u00020\b¢\u0006\u0004\b2\u0010\u0007J\r\u00103\u001a\u00020\b¢\u0006\u0004\b3\u0010\u0007R\"\u00106\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00170\u0017048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0017048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00107R\u0018\u00109\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R=\u0010>\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\b0;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001a\u00028\u00008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\"¨\u0006J"}, d2 = {"Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Ls9/a;", "Binding", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/hkdlcore/views/interfaces/ViewBindingOwner;", "Lcom/disney/hkdlcore/views/maintenance/IMaintenance;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "observeMaintenance", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomain", "handleMaintenance", "(Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "domain", "openMaintenance", "(Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", C4Constants.LogDomain.DEFAULT, "requestCode", "launchForResult", "(Landroid/content/Intent;I)V", "Landroidx/activity/result/ActivityResult;", "result", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "onViewCreated", "(Ls9/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "(Landroid/view/View;Landroid/os/Bundle;)V", "maintenanceDomainIfRequired", "()Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT, "maintenanceTitle", "()Ljava/lang/String;", "observeViewModel", "showLoading", "hideLoading", "Lg/b;", "kotlin.jvm.PlatformType", "maintenanceLauncher", "Lg/b;", "intentLauncher", "intentLauncherRequestCode", "Ljava/lang/Integer;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "loginCallback", "Lkotlin/jvm/functions/Function1;", "getLoginCallback", "()Lkotlin/jvm/functions/Function1;", "setLoginCallback", "(Lkotlin/jvm/functions/Function1;)V", "binding", "Ls9/a;", "getBinding", "()Ls9/a;", "setBinding", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class HKDLBaseFragment<Binding extends s9.a> extends com.disney.wdpro.commons.f implements ViewBindingOwner<Binding>, IMaintenance {
    public static final int REQUEST_CODE_LOGIN = 100001;
    public Binding binding;
    private g.b<Intent> intentLauncher;
    private Integer intentLauncherRequestCode;
    private Function1<? super Integer, Unit> loginCallback;
    private final g.b<Intent> maintenanceLauncher;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MaintenanceDomain.values().length];
            try {
                iArr[MaintenanceDomain.COMMERCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MaintenanceDomain.FULFILLMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.bases.HKDLBaseFragment$handleMaintenance$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.views.bases.HKDLBaseFragment$handleMaintenance$2", f = "HKDLBaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ MaintenanceDomain $maintenanceDomain;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ HKDLBaseFragment<Binding> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HKDLBaseFragment<Binding> hKDLBaseFragment, MaintenanceDomain maintenanceDomain, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = hKDLBaseFragment;
            this.$maintenanceDomain = maintenanceDomain;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$maintenanceDomain, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            boolean z = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HKDLBaseFragment<Binding> hKDLBaseFragment = this.this$0;
            MaintenanceDomain maintenanceDomain = this.$maintenanceDomain;
            try {
                Result.Companion companion = Result.Companion;
                if (z) {
                    hKDLBaseFragment.openMaintenance(maintenanceDomain);
                }
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                th2.getLocalizedMessage();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HKDLBaseFragment() {
        g.b<Intent> bVarRegisterForActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlcore.views.bases.k
            public final void a(Object obj) {
                HKDLBaseFragment.maintenanceLauncher$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.maintenanceLauncher = bVarRegisterForActivityResult;
        this.loginCallback = new Function1() { // from class: com.disney.hkdlcore.views.bases.l
            public final Object invoke(Object obj) {
                return HKDLBaseFragment.loginCallback$lambda$0(((Integer) obj).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleMaintenance(MaintenanceUseCase maintenanceUseCase, MaintenanceDomain maintenanceDomain, Continuation<? super Unit> continuation) {
        ln0.i iVarIsCommerceMaintenance;
        Object objL;
        int i = WhenMappings.$EnumSwitchMapping$0[maintenanceDomain.ordinal()];
        if (i != 1) {
            iVarIsCommerceMaintenance = i != 2 ? null : maintenanceUseCase.isFulfillmentMaintenance();
        } else {
            iVarIsCommerceMaintenance = maintenanceUseCase.isCommerceMaintenance();
        }
        return (iVarIsCommerceMaintenance != null && (objL = ln0.k.l(iVarIsCommerceMaintenance, new AnonymousClass2(this, maintenanceDomain, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objL : Unit.INSTANCE;
    }

    public static /* synthetic */ void launchForResult$default(HKDLBaseFragment hKDLBaseFragment, Intent intent, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchForResult");
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        hKDLBaseFragment.launchForResult(intent, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loginCallback$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maintenanceLauncher$lambda$0(HKDLBaseFragment hKDLBaseFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        r activity = hKDLBaseFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void observeMaintenance() {
        Object obj;
        MaintenanceDomain maintenanceDomainMaintenanceDomainIfRequired = maintenanceDomainIfRequired();
        if (maintenanceDomainMaintenanceDomainIfRequired != null) {
            try {
                Result.Companion companion = Result.Companion;
                Object applicationContext = requireActivity().getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
                MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager().getMaintenanceUseCase();
                e0 viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                obj = Result.constructor-impl(kotlinx.coroutines.i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new HKDLBaseFragment$observeMaintenance$1$1$1(this, maintenanceUseCase, maintenanceDomainMaintenanceDomainIfRequired, null), 3, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.getLocalizedMessage();
            }
            Result.box-impl(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(HKDLBaseFragment hKDLBaseFragment, ActivityResult activityResult) {
        r activity;
        r activity2;
        Intrinsics.checkNotNullParameter(activityResult, "it");
        Integer num = hKDLBaseFragment.intentLauncherRequestCode;
        MaintenanceDomain maintenanceDomain = null;
        hKDLBaseFragment.intentLauncherRequestCode = null;
        if (num == null) {
            return;
        }
        Object applicationContext = hKDLBaseFragment.requireActivity().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager().getMaintenanceUseCase();
        if (Build.VERSION.SDK_INT >= 33) {
            Intent intentA = activityResult.a();
            if (intentA != null) {
                maintenanceDomain = (MaintenanceDomain) intentA.getSerializableExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.class);
            }
        } else {
            Intent intentA2 = activityResult.a();
            Serializable serializableExtra = intentA2 != null ? intentA2.getSerializableExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN) : null;
            if (serializableExtra instanceof MaintenanceDomain) {
                maintenanceDomain = (MaintenanceDomain) serializableExtra;
            }
        }
        if (num.intValue() == 100001 && maintenanceDomain != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[maintenanceDomain.ordinal()];
            if (i != 1) {
                if (i == 2 && ((Boolean) maintenanceUseCase.isFulfillmentMaintenance().getValue()).booleanValue() && (activity2 = hKDLBaseFragment.getActivity()) != null) {
                    activity2.finish();
                }
            } else if (((Boolean) maintenanceUseCase.isCommerceMaintenance().getValue()).booleanValue() && (activity = hKDLBaseFragment.getActivity()) != null) {
                activity.finish();
            }
        }
        hKDLBaseFragment.onIntentLauncherResult(activityResult, num.intValue());
        hKDLBaseFragment.loginCallback.invoke(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openMaintenance(MaintenanceDomain domain) {
        Object obj;
        String strMaintenanceTitle;
        String strMaintenanceTitle2 = maintenanceTitle();
        if (strMaintenanceTitle2 == null || StringsKt.isBlank(strMaintenanceTitle2)) {
            try {
                Result.Companion companion = Result.Companion;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                obj = Result.constructor-impl(ViewKt.localize(contextRequireContext, "page_title.title.maintenance.text"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            strMaintenanceTitle = (String) obj;
        } else {
            strMaintenanceTitle = maintenanceTitle();
        }
        Intent intent = new Intent(requireContext(), (Class<?>) MaintenanceActivity.class);
        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, domain);
        intent.putExtra(MaintenanceActivity.KEY_TITLE, strMaintenanceTitle);
        this.maintenanceLauncher.a(intent);
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public Binding getBinding() {
        Binding binding = this.binding;
        if (binding != null) {
            return binding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final Function1<Integer, Unit> getLoginCallback() {
        return this.loginCallback;
    }

    public final void hideLoading() {
        r activity = getActivity();
        final Loader loader = activity != null ? (Loader) activity.findViewById(R.id.loader) : null;
        if (loader != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.hkdlcore.views.bases.m
                @Override // java.lang.Runnable
                public final void run() {
                    loader.setVisibility(8);
                }
            }, 125L);
        }
    }

    public final void launchForResult(Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.intentLauncherRequestCode = Integer.valueOf(requestCode);
        g.b<Intent> bVar = this.intentLauncher;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intentLauncher");
            bVar = null;
        }
        bVar.a(intent);
    }

    public MaintenanceDomain maintenanceDomainIfRequired() {
        return null;
    }

    public String maintenanceTitle() {
        return null;
    }

    public void observeViewModel() {
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        g.b<Intent> bVarRegisterForActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlcore.views.bases.n
            public final void a(Object obj) {
                HKDLBaseFragment.onCreate$lambda$0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.intentLauncher = bVarRegisterForActivityResult;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(createViewBinding(inflater));
        return getBinding().getRoot();
    }

    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        onViewCreated(getBinding());
        observeViewModel();
        observeMaintenance();
    }

    public abstract void onViewCreated(Binding binding);

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public void setBinding(Binding binding) {
        Intrinsics.checkNotNullParameter(binding, "<set-?>");
        this.binding = binding;
    }

    public final void setLoginCallback(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.loginCallback = function1;
    }

    public final void showLoading() {
        r activity = getActivity();
        final Loader loader = activity != null ? (Loader) activity.findViewById(R.id.loader) : null;
        if (loader != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.hkdlcore.views.bases.j
                @Override // java.lang.Runnable
                public final void run() {
                    loader.setVisibility(0);
                }
            }, 125L);
        }
    }
}
