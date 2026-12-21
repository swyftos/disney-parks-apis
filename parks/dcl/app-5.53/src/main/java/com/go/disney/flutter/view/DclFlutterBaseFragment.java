package com.go.disney.flutter.view;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.app.DclBaseHybridFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.flutter.di.DclFlutterComponent;
import com.go.disney.flutter.di.DclFlutterComponentProvider;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.FlutterEngineBase;
import com.go.disney.flutter.listeners.AuthTokenListener;
import com.go.disney.flutter.listeners.FlutterBaseListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DclFlutterBaseFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 \u009d\u00012\u00020\u0001:\u0004\u009d\u0001\u009e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0003J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0003J\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010i\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R%\u0010}\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R(\u0010\u0083\u0001\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b\u0083\u0001\u0010~\u001a\u0006\b\u0084\u0001\u0010\u0080\u0001\"\u0006\b\u0085\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R1\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R!\u0010\u009c\u0001\u001a\u00030\u0091\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "Lcom/go/disney/disneycruise/app/DclBaseHybridFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "isFromResume", "renderEngine", "(Z)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onPause", "onStop", "onDestroy", "onBackPressed", "hidden", "onHiddenChanged", "onNetworkConnectivityLost", "completeUI", "addObservers", "", "visibility", "setFlutterContainerVisibility", "(I)V", "Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "flutterEngineFactory", "Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "getFlutterEngineFactory", "()Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "setFlutterEngineFactory", "(Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;)V", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "flutterManager", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "getFlutterManager", "()Lcom/go/disney/flutter/engines/FlutterEngineBase;", "setFlutterManager", "(Lcom/go/disney/flutter/engines/FlutterEngineBase;)V", "Lcom/go/disney/flutter/listeners/FlutterBaseListener;", "flutterBaseListener", "Lcom/go/disney/flutter/listeners/FlutterBaseListener;", "getFlutterBaseListener", "()Lcom/go/disney/flutter/listeners/FlutterBaseListener;", "setFlutterBaseListener", "(Lcom/go/disney/flutter/listeners/FlutterBaseListener;)V", "Lcom/go/disney/disneycruise/flutter/EngineType;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "getFlutterEngineEnum", "()Lcom/go/disney/disneycruise/flutter/EngineType;", "setFlutterEngineEnum", "(Lcom/go/disney/disneycruise/flutter/EngineType;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", "getListener", "()Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", "setListener", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;)V", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "setNavigator", "(Lcom/disney/wdpro/aligator/Navigator;)V", "Lio/flutter/embedding/android/FlutterView;", "flutterView", "Lio/flutter/embedding/android/FlutterView;", "getFlutterView", "()Lio/flutter/embedding/android/FlutterView;", "setFlutterView", "(Lio/flutter/embedding/android/FlutterView;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "getFlutterEngine", "()Lio/flutter/embedding/engine/FlutterEngine;", "setFlutterEngine", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "", "engineId", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "setEngineId", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "commonComponent", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "getCommonComponent", "()Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "setCommonComponent", "(Lcom/go/disney/disneycruise/di/DclCommonsComponent;)V", "Lcom/go/disney/flutter/di/DclFlutterComponent;", "components", "Lcom/go/disney/flutter/di/DclFlutterComponent;", "getComponents", "()Lcom/go/disney/flutter/di/DclFlutterComponent;", "setComponents", "(Lcom/go/disney/flutter/di/DclFlutterComponent;)V", "customFlutterView", "Landroid/view/View;", "getCustomFlutterView", "()Landroid/view/View;", "setCustomFlutterView", "(Landroid/view/View;)V", "mickeyLoader", "getMickeyLoader", "setMickeyLoader", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "voyageStateManager", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "flutterProxyConfigurations", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "getFlutterProxyConfigurations", "()Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "setFlutterProxyConfigurations", "(Lcom/go/disney/disneycruise/network/ProxyConfigurations;)V", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "Companion", "DclFlutterFragmentListener", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclFlutterBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterBaseFragment.kt\ncom/go/disney/flutter/view/DclFlutterBaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,245:1\n1#2:246\n27#3:247\n11#3,3:248\n14#3:252\n11#4:251\n*S KotlinDebug\n*F\n+ 1 DclFlutterBaseFragment.kt\ncom/go/disney/flutter/view/DclFlutterBaseFragment\n*L\n233#1:247\n65#1:248,3\n65#1:252\n65#1:251\n*E\n"})
public class DclFlutterBaseFragment extends DclBaseHybridFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public AuthenticationManager authenticationManager;
    public DclCommonsComponent commonComponent;
    public DclFlutterComponent components;
    public View customFlutterView;
    private String engineId;
    private FlutterBaseListener flutterBaseListener;
    private FlutterEngine flutterEngine;
    public EngineType flutterEngineEnum;

    @Inject
    public FlutterEngineFactory flutterEngineFactory;
    public FlutterEngineBase flutterManager;
    public ProxyConfigurations flutterProxyConfigurations;
    public FlutterView flutterView;
    public DclFlutterFragmentListener listener;
    public View mickeyLoader;
    public Navigator navigator;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.flutter.view.DclFlutterBaseFragment$$ExternalSyntheticLambda3
        public final Object invoke() {
            return DclFlutterBaseFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public DclViewModelFactory<DclFlutterViewModel> viewModelFactory;
    private VoyageStateManager voyageStateManager;

    /* JADX INFO: compiled from: DclFlutterBaseFragment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H&J2\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H&J\u0016\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0015H&¨\u0006\u0017"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", "", "deeplinkWith", "", "url", "Landroid/net/Uri;", "isUserAuthenticated", "", "getAuthToken", "authTokenListener", "Lcom/go/disney/flutter/listeners/AuthTokenListener;", "onFlutterFragmentResume", "onFlutterFragmentHiddenChanged", "hidden", "showMyPlansFavoriteAlertDialog", "positiveAction", "Lkotlin/Function0;", "negativeAction", "uiAction", "getAnalyticsBaseContextData", "", "", "openInBrowser", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DclFlutterFragmentListener {
        void deeplinkWith(Uri url);

        Map<String, String> getAnalyticsBaseContextData();

        void getAuthToken(AuthTokenListener authTokenListener);

        boolean isUserAuthenticated();

        void onFlutterFragmentHiddenChanged(boolean hidden);

        void onFlutterFragmentResume();

        void openInBrowser(String url);

        void showMyPlansFavoriteAlertDialog(Function0<Unit> positiveAction, Function0<Unit> negativeAction, Function0<Unit> uiAction);
    }

    public final FlutterEngineFactory getFlutterEngineFactory() {
        FlutterEngineFactory flutterEngineFactory = this.flutterEngineFactory;
        if (flutterEngineFactory != null) {
            return flutterEngineFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterEngineFactory");
        return null;
    }

    public final FlutterEngineBase getFlutterManager() {
        FlutterEngineBase flutterEngineBase = this.flutterManager;
        if (flutterEngineBase != null) {
            return flutterEngineBase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterManager");
        return null;
    }

    public final void setFlutterManager(FlutterEngineBase flutterEngineBase) {
        Intrinsics.checkNotNullParameter(flutterEngineBase, "<set-?>");
        this.flutterManager = flutterEngineBase;
    }

    public final FlutterBaseListener getFlutterBaseListener() {
        return this.flutterBaseListener;
    }

    public final void setFlutterBaseListener(FlutterBaseListener flutterBaseListener) {
        this.flutterBaseListener = flutterBaseListener;
    }

    public final EngineType getFlutterEngineEnum() {
        EngineType engineType = this.flutterEngineEnum;
        if (engineType != null) {
            return engineType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterEngineEnum");
        return null;
    }

    public final void setFlutterEngineEnum(EngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "<set-?>");
        this.flutterEngineEnum = engineType;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final DclFlutterFragmentListener getListener() {
        DclFlutterFragmentListener dclFlutterFragmentListener = this.listener;
        if (dclFlutterFragmentListener != null) {
            return dclFlutterFragmentListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return null;
    }

    public final void setListener(DclFlutterFragmentListener dclFlutterFragmentListener) {
        Intrinsics.checkNotNullParameter(dclFlutterFragmentListener, "<set-?>");
        this.listener = dclFlutterFragmentListener;
    }

    public final Navigator getNavigator() {
        Navigator navigator = this.navigator;
        if (navigator != null) {
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ChildPermissionToggleViewModel.KEY_APP_NAME);
        return null;
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "<set-?>");
        this.navigator = navigator;
    }

    public final FlutterView getFlutterView() {
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            return flutterView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterView");
        return null;
    }

    public final void setFlutterView(FlutterView flutterView) {
        Intrinsics.checkNotNullParameter(flutterView, "<set-?>");
        this.flutterView = flutterView;
    }

    public final FlutterEngine getFlutterEngine() {
        return this.flutterEngine;
    }

    public final void setFlutterEngine(FlutterEngine flutterEngine) {
        this.flutterEngine = flutterEngine;
    }

    public final String getEngineId() {
        return this.engineId;
    }

    public final DclCommonsComponent getCommonComponent() {
        DclCommonsComponent dclCommonsComponent = this.commonComponent;
        if (dclCommonsComponent != null) {
            return dclCommonsComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonComponent");
        return null;
    }

    public final void setCommonComponent(DclCommonsComponent dclCommonsComponent) {
        Intrinsics.checkNotNullParameter(dclCommonsComponent, "<set-?>");
        this.commonComponent = dclCommonsComponent;
    }

    public final DclFlutterComponent getComponents() {
        DclFlutterComponent dclFlutterComponent = this.components;
        if (dclFlutterComponent != null) {
            return dclFlutterComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("components");
        return null;
    }

    public final void setComponents(DclFlutterComponent dclFlutterComponent) {
        Intrinsics.checkNotNullParameter(dclFlutterComponent, "<set-?>");
        this.components = dclFlutterComponent;
    }

    public final View getCustomFlutterView() {
        View view = this.customFlutterView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("customFlutterView");
        return null;
    }

    public final void setCustomFlutterView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.customFlutterView = view;
    }

    public final View getMickeyLoader() {
        View view = this.mickeyLoader;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mickeyLoader");
        return null;
    }

    public final void setMickeyLoader(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mickeyLoader = view;
    }

    public final ProxyConfigurations getFlutterProxyConfigurations() {
        ProxyConfigurations proxyConfigurations = this.flutterProxyConfigurations;
        if (proxyConfigurations != null) {
            return proxyConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterProxyConfigurations");
        return null;
    }

    public final void setFlutterProxyConfigurations(ProxyConfigurations proxyConfigurations) {
        Intrinsics.checkNotNullParameter(proxyConfigurations, "<set-?>");
        this.flutterProxyConfigurations = proxyConfigurations;
    }

    public final DclViewModelFactory<DclFlutterViewModel> getViewModelFactory() {
        DclViewModelFactory<DclFlutterViewModel> dclViewModelFactory = this.viewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final DclFlutterViewModel getViewModel() {
        return (DclFlutterViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DclFlutterViewModel viewModel_delegate$lambda$0(DclFlutterBaseFragment dclFlutterBaseFragment) {
        return (DclFlutterViewModel) ViewModelProviders.of(dclFlutterBaseFragment, dclFlutterBaseFragment.getViewModelFactory()).get(DclFlutterViewModel.class);
    }

    /* JADX INFO: compiled from: DclFlutterBaseFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterBaseFragment$Companion;", "", "<init>", "()V", "EXTRA_CACHED_ENGINE_ID", "", "EXTRA_ENGINE_TYPE", "TAG", "newInstance", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "cacheId", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclFlutterBaseFragment newInstance(EngineType flutterEngineEnum, String cacheId) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            DclFlutterBaseFragment dclFlutterBaseFragment = new DclFlutterBaseFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("engineType", flutterEngineEnum);
            bundle.putString("cached_engine_id", cacheId);
            dclFlutterBaseFragment.setArguments(bundle);
            return dclFlutterBaseFragment;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("engineType") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.go.disney.disneycruise.flutter.EngineType");
        setFlutterEngineEnum((EngineType) serializable);
        Bundle arguments2 = getArguments();
        this.engineId = arguments2 != null ? arguments2.getString("cached_engine_id") : null;
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        setCommonComponent(((DclCommonsComponentProvider) application).getDclCommonsComponent());
        ComponentCallbacks2 application2 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.flutter.di.DclFlutterComponentProvider");
        setComponents(((DclFlutterComponentProvider) application2).provideFlutterComponent());
        ComponentCallbacks2 application3 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application3).getDclOnBoardCommonsComponent();
        getComponents().inject(this);
        this.navigationListener = getCommonComponent().provideNavigationListener();
        setNavigator(new Navigator(this, savedInstanceState, R$id.container, this.navigationListener));
        this.voyageStateManager = dclOnBoardCommonsComponent.provideVoyageStateManager();
        CommonsComponentProvider application4 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        setAuthenticationManager(application4.getCommonsComponent().getAuthenticationManager());
        setFlutterProxyConfigurations(getCommonComponent().provideProxyConfigurations());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCustomFlutterView(inflater.inflate(R$layout.fragment_at_home_explore, container, false));
        setFlutterView((FlutterView) getCustomFlutterView().findViewById(R$id.flutter_view));
        setMickeyLoader(getCustomFlutterView().findViewById(R$id.mickey_loader));
        renderEngine$default(this, false, 1, null);
        return getCustomFlutterView();
    }

    public static /* synthetic */ void renderEngine$default(DclFlutterBaseFragment dclFlutterBaseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderEngine");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        dclFlutterBaseFragment.renderEngine(z);
    }

    public final void renderEngine(boolean isFromResume) {
        FlutterEngine flutterEngine;
        setFlutterManager(getFlutterEngineFactory().createEngine(getFlutterEngineEnum()));
        String str = this.engineId;
        if (str != null) {
            if (str.length() > 0) {
                flutterEngine = FlutterEngineCache.getInstance().get(str);
            } else {
                flutterEngine = FlutterEngineCache.getInstance().get("DclEngine");
            }
            this.flutterEngine = flutterEngine;
        }
        getFlutterManager().setProxyConfigurations(getFlutterProxyConfigurations());
        FlutterEngine flutterEngine2 = this.flutterEngine;
        if (flutterEngine2 != null) {
            getFlutterView().attachToFlutterEngine(flutterEngine2);
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(isFromResume, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterBaseFragment$renderEngine$4, reason: invalid class name */
    /* JADX INFO: compiled from: DclFlutterBaseFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterBaseFragment$renderEngine$4", f = "DclFlutterBaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFromResume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$isFromResume = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFlutterBaseFragment.this.new AnonymousClass4(this.$isFromResume, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            LifecycleChannel lifecycleChannel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DclFlutterBaseFragment.this.addObservers();
            DclFlutterBaseFragment.this.completeUI();
            if (DclFlutterBaseFragment.this.getFlutterManager() instanceof AtHomeExploreEngine) {
                DclFlutterBaseFragment dclFlutterBaseFragment = DclFlutterBaseFragment.this;
                Object flutterManager = dclFlutterBaseFragment.getFlutterManager();
                Intrinsics.checkNotNull(flutterManager, "null cannot be cast to non-null type com.go.disney.flutter.listeners.FlutterBaseListener");
                dclFlutterBaseFragment.setFlutterBaseListener((FlutterBaseListener) flutterManager);
                FlutterBaseListener flutterBaseListener = DclFlutterBaseFragment.this.getFlutterBaseListener();
                if (flutterBaseListener != null) {
                    flutterBaseListener.initComponents();
                }
            }
            if (this.$isFromResume) {
                DclFlutterBaseFragment.this.getListener().onFlutterFragmentResume();
                FlutterEngine flutterEngine = DclFlutterBaseFragment.this.getFlutterEngine();
                if (flutterEngine != null && (lifecycleChannel = flutterEngine.getLifecycleChannel()) != null) {
                    lifecycleChannel.appIsResumed();
                }
                DclFlutterBaseFragment.this.getFlutterManager().refreshInitialPage();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.go.disney.flutter.view.DclFlutterBaseFragment$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return DclFlutterBaseFragment.onViewCreated$lambda$5(this.f$0, view2, windowInsetsCompat);
            }
        });
        getViewModel().getShouldHandleBackPress().observe(getViewLifecycleOwner(), new DclFlutterBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.view.DclFlutterBaseFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return DclFlutterBaseFragment.onViewCreated$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
        getViewModel().getCloseView().observe(getViewLifecycleOwner(), new DclFlutterBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.view.DclFlutterBaseFragment$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return DclFlutterBaseFragment.onViewCreated$lambda$7(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onViewCreated$lambda$5(DclFlutterBaseFragment dclFlutterBaseFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        FlutterView flutterView = dclFlutterBaseFragment.getFlutterView();
        if (flutterView != null) {
            ViewCompat.dispatchApplyWindowInsets(flutterView, windowInsetsCompat);
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(DclFlutterBaseFragment dclFlutterBaseFragment, Boolean bool) {
        dclFlutterBaseFragment.setShouldHandleBackPress(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(DclFlutterBaseFragment dclFlutterBaseFragment, Boolean bool) {
        if (bool.booleanValue()) {
            dclFlutterBaseFragment.getFlutterManager().disableTransitionAnimation();
            dclFlutterBaseFragment.getParentFragmentManager().popBackStack();
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        LifecycleChannel lifecycleChannel;
        super.onResume();
        getListener().onFlutterFragmentResume();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsResumed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof DclFlutterFragmentListener) {
            setListener((DclFlutterFragmentListener) context);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        LifecycleChannel lifecycleChannel;
        super.onPause();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsInactive();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        LifecycleChannel lifecycleChannel;
        super.onStop();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsPaused();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        if (this.flutterView != null) {
            getFlutterView().detachFromFlutterEngine();
        }
        super.onDestroy();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        getFlutterManager().popCurrentPage();
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        getListener().onFlutterFragmentHiddenChanged(hidden);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
        VoyageStateManager voyageStateManager = this.voyageStateManager;
        if (voyageStateManager == null || !voyageStateManager.isStateInVoyage()) {
            return;
        }
        super.onNetworkConnectivityLost();
    }

    public final void completeUI() {
        getViewModel().setAnalyticsBaseContextData(getListener().getAnalyticsBaseContextData());
        getFlutterManager().setupMethodChannels(this.flutterEngine);
        FlutterEngineBase flutterManager = getFlutterManager();
        DclFlutterViewModel viewModel = getViewModel();
        DclFlutterFragmentListener listener = getListener();
        AuthenticationManager authenticationManager = getAuthenticationManager();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        flutterManager.setupMethodChannelsHandlers(viewModel, listener, authenticationManager, fragmentActivityRequireActivity);
    }

    public final void addObservers() {
        getViewModel().getNavigationListener().observe(this, new Observer() { // from class: com.go.disney.flutter.view.DclFlutterBaseFragment$addObservers$$inlined$observe$1
            public final void onChanged(T t) {
                NavigationEntry navigationEntry = (NavigationEntry) t;
                if (navigationEntry != null) {
                    this.this$0.getNavigator().navigateTo(navigationEntry);
                }
            }
        });
    }

    public final void setFlutterContainerVisibility(int visibility) {
        getFlutterView().setVisibility(visibility);
    }
}
