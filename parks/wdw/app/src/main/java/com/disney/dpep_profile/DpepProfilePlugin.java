package com.disney.dpep_profile;

import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.squareup.otto.StickyEventBus;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003STUB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010\u0006J+\u0010)\u001a\u00020\u001b2\u001a\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b)\u0010*J+\u0010+\u001a\u00020\u001b2\u001a\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b+\u0010*J)\u0010,\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160'\u0012\u0004\u0012\u00020\u001b0&H\u0017¢\u0006\u0004\b,\u0010*J+\u0010-\u001a\u00020\u001b2\u001a\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b-\u0010*J+\u0010.\u001a\u00020\u001b2\u001a\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b.\u0010*J+\u0010/\u001a\u00020\u001b2\u001a\u0010(\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b/\u0010*J)\u00101\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b1\u0010*J)\u00102\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b2\u0010*J)\u00103\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b3\u0010*J)\u00104\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0017¢\u0006\u0004\b4\u0010*J)\u00105\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0016¢\u0006\u0004\b5\u0010*J)\u00106\u001a\u00020\u001b2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002000'\u0012\u0004\u0012\u00020\u001b0&H\u0017¢\u0006\u0004\b6\u0010*R\u0014\u00107\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/disney/dpep_profile/DpepProfilePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lcom/disney/dpep_profile/DpepProfileHostApi;", "Lcom/disney/dpep_profile/DxProfileHostApi;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Landroid/app/Application;", "application", "Lcom/disney/wdpro/aligator/c;", "resolveNavigator", "(Landroid/app/Application;)Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/dpep_profile/GuestMessage;", "createGuestMessage", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/dpep_profile/GuestMessage;", C4Constants.LogDomain.DEFAULT, "avatarUrl", "profileXID", C4Constants.LogDomain.DEFAULT, "affiliations", "Lcom/disney/dpep_profile/ProfileMessage;", "createProfileMessage", "(Lcom/disney/wdpro/service/model/Profile;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/dpep_profile/ProfileMessage;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", C4Constants.LogDomain.DEFAULT, "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "binding", "onDetachedFromEngine", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Lkotlin/Function1;", "Lkotlin/Result;", "callback", "getAvatarUrl", "(Lkotlin/jvm/functions/Function1;)V", "getGuest", "getProfile", "getSwid", "getToken", "getTrustLevel", C4Constants.LogDomain.DEFAULT, "isLoggedIn", "launchIdentityFlow", "launchReauth", BridgeResult.LOGIN, WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "isAuthenticated", "TAG", "Ljava/lang/String;", "Lyn0/a;", "compositeDisposable", "Lyn0/a;", "Lkotlinx/coroutines/p0;", "pluginScope", "Lkotlinx/coroutines/p0;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "navigator", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/dpep_profile/AuthStateStreamHandler;", "authStateStreamHandler", "Lcom/disney/dpep_profile/AuthStateStreamHandler;", "Lcom/disney/dpep_profile/AuthStateIsAuthenticatedStreamHandler;", "authStateIsAuthenticatedStreamHandler", "Lcom/disney/dpep_profile/AuthStateIsAuthenticatedStreamHandler;", "ProfileException", "AggregatedProfileException", "AffiliationsException", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepProfilePlugin implements FlutterPlugin, DpepProfileHostApi, DxProfileHostApi, ActivityAware {

    @Nullable
    private AuthStateIsAuthenticatedStreamHandler authStateIsAuthenticatedStreamHandler;

    @Nullable
    private AuthStateStreamHandler authStateStreamHandler;

    @Nullable
    private AuthenticationManager authenticationManager;

    @Nullable
    private Handler mainHandler;

    @Nullable
    private com.disney.wdpro.aligator.c navigator;
    private ProfileConfiguration profileConfiguration;
    private ProfileManager profileManager;

    @NotNull
    private final String TAG = "DpepProfilePlugin";

    @NotNull
    private final yn0.a compositeDisposable = new yn0.a();

    @NotNull
    private p0 pluginScope = q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/dpep_profile/DpepProfilePlugin$AffiliationsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AffiliationsException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AffiliationsException(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/dpep_profile/DpepProfilePlugin$AggregatedProfileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AggregatedProfileException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AggregatedProfileException(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/dpep_profile/DpepProfilePlugin$ProfileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ProfileException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileException(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1", f = "DpepProfilePlugin.kt", i = {0, 1}, l = {134, 138}, m = "invokeSuspend", n = {"avatarUrl", "error"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Result<String>, Unit> $callback;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1$2", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $avatarUrl;
            final /* synthetic */ Function1<Result<String>, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function1<? super Result<String>, Unit> function1, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$avatarUrl = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, this.$avatarUrl, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<String>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(this.$avatarUrl)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getAvatarUrl$1$3", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<String>, Unit> $callback;
            final /* synthetic */ Exception $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Function1<? super Result<String>, Unit> function1, Exception exc, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$error = exc;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$callback, this.$error, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<String>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new DxProfileError("PROFILE_ERROR", "Error getting avatar url: " + this.$error.getMessage(), null, 4, null)))));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1<? super Result<String>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepProfilePlugin.this.new AnonymousClass1(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r3, r7) == r0) goto L38;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Avatar avatar;
            UiAvatar uiAvatar;
            String imageAvatar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ProfileManager profileManager = DpepProfilePlugin.this.profileManager;
                        if (profileManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profileManager");
                            profileManager = null;
                        }
                        Profile aggregatedProfile = profileManager.getAggregatedProfile();
                        String string = (aggregatedProfile == null || (avatar = aggregatedProfile.getAvatar()) == null || (uiAvatar = (UiAvatar) AvatarUtils.uiAvatarFromAvatar().apply(avatar)) == null || (imageAvatar = uiAvatar.getImageAvatar()) == null) ? null : imageAvatar.toString();
                        p2 p2VarC = g1.c();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, string, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(string);
                        this.label = 1;
                        if (kotlinx.coroutines.i.g(p2VarC, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        throw new AggregatedProfileException("Error getting aggregated profile: " + e.getMessage());
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e2) {
                p2 p2VarC2 = g1.c();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$callback, e2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(e2);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getGuest$1", f = "DpepProfilePlugin.kt", i = {0, 1, 1, 2}, l = {155, 161, 166}, m = "invokeSuspend", n = {"profile", "profile", "message", "error"}, s = {"L$0", "L$0", "L$1", "L$0"}, v = 1)
    static final class C00531 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Result<GuestMessage>, Unit> $callback;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$1", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00141 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<GuestMessage>, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00141(Function1<? super Result<GuestMessage>, Unit> function1, Continuation<? super C00141> continuation) {
                super(2, continuation);
                this.$callback = function1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00141(this.$callback, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(Result.box-impl(Result.constructor-impl((Object) null)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$2", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<GuestMessage>, Unit> $callback;
            final /* synthetic */ GuestMessage $message;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Function1<? super Result<GuestMessage>, Unit> function1, GuestMessage guestMessage, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$message = guestMessage;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, this.$message, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<GuestMessage>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(this.$message)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getGuest$1$3", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<GuestMessage>, Unit> $callback;
            final /* synthetic */ Exception $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Function1<? super Result<GuestMessage>, Unit> function1, Exception exc, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$error = exc;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$callback, this.$error, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<GuestMessage>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new DxProfileError("PROFILE_ERROR", "Error getting guest: " + this.$error.getMessage(), null, 4, null)))));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00531(Function1<? super Result<GuestMessage>, Unit> function1, Continuation<? super C00531> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepProfilePlugin.this.new C00531(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c2, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r3, r8) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ProfileManager profileManager = DpepProfilePlugin.this.profileManager;
                        if (profileManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profileManager");
                            profileManager = null;
                        }
                        Profile profile = profileManager.getProfile();
                        if (profile == null) {
                            p2 p2VarC = g1.c();
                            C00141 c00141 = new C00141(this.$callback, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
                            this.label = 1;
                            if (kotlinx.coroutines.i.g(p2VarC, c00141, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            GuestMessage guestMessageCreateGuestMessage = DpepProfilePlugin.this.createGuestMessage(profile);
                            p2 p2VarC2 = g1.c();
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, guestMessageCreateGuestMessage, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(guestMessageCreateGuestMessage);
                            this.label = 2;
                            if (kotlinx.coroutines.i.g(p2VarC2, anonymousClass2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } catch (Exception e) {
                        throw new ProfileException("Error getting profile: " + e.getMessage());
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e2) {
                p2 p2VarC3 = g1.c();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$callback, e2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(e2);
                this.L$1 = null;
                this.label = 3;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getProfile$1", f = "DpepProfilePlugin.kt", i = {0, 0, 0, 0, 0, 1}, l = {213, 217}, m = "invokeSuspend", n = {"profile", "avatarUrl", "profileXID", "affiliationsData", "message", "error"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDpepProfilePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpepProfilePlugin.kt\ncom/disney/dpep_profile/DpepProfilePlugin$getProfile$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,418:1\n1563#2:419\n1634#2,3:420\n*S KotlinDebug\n*F\n+ 1 DpepProfilePlugin.kt\ncom/disney/dpep_profile/DpepProfilePlugin$getProfile$1\n*L\n199#1:419\n199#1:420,3\n*E\n"})
    static final class C00541 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Result<ProfileMessage>, Unit> $callback;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getProfile$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getProfile$1$3", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<ProfileMessage>, Unit> $callback;
            final /* synthetic */ ProfileMessage $message;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Function1<? super Result<ProfileMessage>, Unit> function1, ProfileMessage profileMessage, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$message = profileMessage;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$callback, this.$message, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<ProfileMessage>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(this.$message)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.dpep_profile.DpepProfilePlugin$getProfile$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.dpep_profile.DpepProfilePlugin$getProfile$1$4", f = "DpepProfilePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Result<ProfileMessage>, Unit> $callback;
            final /* synthetic */ Exception $error;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Function1<? super Result<ProfileMessage>, Unit> function1, Exception exc, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$error = exc;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$callback, this.$error, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Function1<Result<ProfileMessage>, Unit> function1 = this.$callback;
                Result.Companion companion = Result.Companion;
                function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new DpepProfileError("PROFILE_ERROR", "Error getting profile data: " + this.$error.getMessage(), null, 4, null)))));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00541(Function1<? super Result<ProfileMessage>, Unit> function1, Continuation<? super C00541> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepProfilePlugin.this.new C00541(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:79:0x01a5, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r3, r11) == r0) goto L80;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Avatar avatar;
            UiAvatar uiAvatar;
            String imageAvatar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        ProfileManager profileManager = DpepProfilePlugin.this.profileManager;
                        if (profileManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("profileManager");
                            profileManager = null;
                        }
                        Profile profile = profileManager.getProfile();
                        if (profile == null) {
                            throw new ProfileException("Profile not available");
                        }
                        try {
                            ProfileManager profileManager2 = DpepProfilePlugin.this.profileManager;
                            if (profileManager2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("profileManager");
                                profileManager2 = null;
                            }
                            Profile aggregatedProfile = profileManager2.getAggregatedProfile();
                            String string = (aggregatedProfile == null || (avatar = aggregatedProfile.getAvatar()) == null || (uiAvatar = (UiAvatar) AvatarUtils.uiAvatarFromAvatar().apply(avatar)) == null || (imageAvatar = uiAvatar.getImageAvatar()) == null) ? null : imageAvatar.toString();
                            String xid = aggregatedProfile != null ? aggregatedProfile.getXid() : null;
                            List listEmptyList = CollectionsKt.emptyList();
                            try {
                                try {
                                    try {
                                        AuthenticationManager authenticationManager = DpepProfilePlugin.this.authenticationManager;
                                        String userSwid = authenticationManager != null ? authenticationManager.getUserSwid() : null;
                                        if (userSwid == null || userSwid.length() == 0) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        } else {
                                            ProfileManager profileManager3 = DpepProfilePlugin.this.profileManager;
                                            if (profileManager3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("profileManager");
                                                profileManager3 = null;
                                            }
                                            EnumSet affiliations = profileManager3.getAffiliations(userSwid);
                                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(affiliations, 10));
                                            Iterator it = affiliations.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).getValue());
                                            }
                                            listEmptyList = arrayList;
                                        }
                                    } catch (CancellationException e) {
                                        throw e;
                                    }
                                } catch (Exception e2) {
                                    throw new AffiliationsException("Error getting affiliations: " + e2.getMessage());
                                }
                            } catch (UnsupportedOperationException unused) {
                                String unused2 = DpepProfilePlugin.this.TAG;
                            }
                            ProfileMessage profileMessageCreateProfileMessage = DpepProfilePlugin.this.createProfileMessage(profile, string, xid, listEmptyList);
                            p2 p2VarC = g1.c();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$callback, profileMessageCreateProfileMessage, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(profile);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(string);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(xid);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(profileMessageCreateProfileMessage);
                            this.label = 1;
                            if (kotlinx.coroutines.i.g(p2VarC, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e3) {
                            throw new AggregatedProfileException("Error getting aggregated profile: " + e3.getMessage());
                        }
                    } catch (Exception e4) {
                        throw new ProfileException("Error getting profile: " + e4.getMessage());
                    }
                    p2 p2VarC2 = g1.c();
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$callback, e, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e5) {
                p2 p2VarC3 = g1.c();
                AnonymousClass4 anonymousClass5 = new AnonymousClass4(this.$callback, e5, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(e5);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GuestMessage createGuestMessage(Profile profile) {
        String str;
        String str2;
        String str3;
        com.google.common.base.p suffix;
        com.google.common.base.p suffix2;
        com.google.common.base.p lastName;
        com.google.common.base.p lastName2;
        com.google.common.base.p firstName;
        com.google.common.base.p firstName2;
        PersonName name = profile.getName();
        if (name == null || (firstName = name.getFirstName()) == null || !firstName.d()) {
            str = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name2 = profile.getName();
            str = (name2 == null || (firstName2 = name2.getFirstName()) == null) ? null : (String) firstName2.c();
        }
        PersonName name3 = profile.getName();
        if (name3 == null || (lastName = name3.getLastName()) == null || !lastName.d()) {
            str2 = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name4 = profile.getName();
            str2 = (name4 == null || (lastName2 = name4.getLastName()) == null) ? null : (String) lastName2.c();
        }
        PersonName name5 = profile.getName();
        if (name5 == null || (suffix = name5.getSuffix()) == null || !suffix.d()) {
            str3 = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name6 = profile.getName();
            str3 = (name6 == null || (suffix2 = name6.getSuffix()) == null) ? null : (String) suffix2.c();
        }
        String str4 = str + " " + str2;
        String fullName = profile.getFullName();
        String email = profile.getEmail();
        String str5 = email == null ? C4Constants.LogDomain.DEFAULT : email;
        AgeBand ageBand = profile.getAgeBand();
        return new GuestMessage(fullName, str4, str, str2, str3, str5, ageBand != null ? ageBand.getKey() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProfileMessage createProfileMessage(Profile profile, String avatarUrl, String profileXID, List<String> affiliations) {
        String str;
        String str2;
        String str3;
        String authZJwtToken;
        com.google.common.base.p suffix;
        com.google.common.base.p suffix2;
        com.google.common.base.p lastName;
        com.google.common.base.p lastName2;
        com.google.common.base.p firstName;
        com.google.common.base.p firstName2;
        String userSwid;
        AuthenticationManager authenticationManager = this.authenticationManager;
        String str4 = (authenticationManager == null || (userSwid = authenticationManager.getUserSwid()) == null) ? C4Constants.LogDomain.DEFAULT : userSwid;
        String str5 = profileXID == null ? C4Constants.LogDomain.DEFAULT : profileXID;
        PersonName name = profile.getName();
        if (name == null || (firstName = name.getFirstName()) == null || !firstName.d()) {
            str = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name2 = profile.getName();
            str = (name2 == null || (firstName2 = name2.getFirstName()) == null) ? null : (String) firstName2.c();
        }
        PersonName name3 = profile.getName();
        if (name3 == null || (lastName = name3.getLastName()) == null || !lastName.d()) {
            str2 = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name4 = profile.getName();
            str2 = (name4 == null || (lastName2 = name4.getLastName()) == null) ? null : (String) lastName2.c();
        }
        PersonName name5 = profile.getName();
        if (name5 == null || (suffix = name5.getSuffix()) == null || !suffix.d()) {
            str3 = C4Constants.LogDomain.DEFAULT;
        } else {
            PersonName name6 = profile.getName();
            str3 = (name6 == null || (suffix2 = name6.getSuffix()) == null) ? null : (String) suffix2.c();
        }
        String str6 = str + " " + str2;
        String fullName = profile.getFullName();
        String email = profile.getEmail();
        String str7 = email == null ? C4Constants.LogDomain.DEFAULT : email;
        String str8 = avatarUrl == null ? C4Constants.LogDomain.DEFAULT : avatarUrl;
        AuthenticationManager authenticationManager2 = this.authenticationManager;
        String str9 = (authenticationManager2 == null || (authZJwtToken = authenticationManager2.getAuthZJwtToken()) == null) ? C4Constants.LogDomain.DEFAULT : authZJwtToken;
        AuthenticationManager authenticationManager3 = this.authenticationManager;
        boolean zIsUserAuthenticated = authenticationManager3 != null ? authenticationManager3.isUserAuthenticated() : false;
        AgeBand ageBand = profile.getAgeBand();
        return new ProfileMessage(fullName, str6, str, str2, str3, str7, str8, zIsUserAuthenticated, str4, str5, str9, ageBand != null ? ageBand.getKey() : null, affiliations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchIdentityFlow$lambda$0(DpepProfilePlugin dpepProfilePlugin, LightBoxNavigationEntry lightBoxNavigationEntry, AtomicBoolean atomicBoolean, Function1 function1) {
        com.disney.wdpro.aligator.c cVar = dpepProfilePlugin.navigator;
        if (cVar != null) {
            cVar.o(lightBoxNavigationEntry);
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchReauth$lambda$0(DpepProfilePlugin dpepProfilePlugin, LightBoxNavigationEntry lightBoxNavigationEntry, AtomicBoolean atomicBoolean, Function1 function1) {
        com.disney.wdpro.aligator.c cVar = dpepProfilePlugin.navigator;
        if (cVar != null) {
            cVar.o(lightBoxNavigationEntry);
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void login$lambda$0(DpepProfilePlugin dpepProfilePlugin, LightBoxNavigationEntry lightBoxNavigationEntry, AtomicBoolean atomicBoolean, Function1 function1) {
        com.disney.wdpro.aligator.c cVar = dpepProfilePlugin.navigator;
        if (cVar != null) {
            cVar.o(lightBoxNavigationEntry);
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    private final com.disney.wdpro.aligator.c resolveNavigator(Application application) {
        com.disney.wdpro.aligator.a aVar = application instanceof com.disney.wdpro.aligator.a ? (com.disney.wdpro.aligator.a) application : null;
        if (aVar != null) {
            return aVar.getNavigator();
        }
        return null;
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void getAvatarUrl(@NotNull Function1<? super Result<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.i.d(this.pluginScope, (CoroutineContext) null, (r0) null, new AnonymousClass1(callback, null), 3, (Object) null);
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void getGuest(@NotNull Function1<? super Result<GuestMessage>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.i.d(this.pluginScope, (CoroutineContext) null, (r0) null, new C00531(callback, null), 3, (Object) null);
    }

    @Override // com.disney.dpep_profile.DpepProfileHostApi
    @Deprecated(message = "Use getGuest instead", replaceWith = @ReplaceWith(expression = "getGuest", imports = {}))
    public void getProfile(@NotNull Function1<? super Result<ProfileMessage>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        kotlinx.coroutines.i.d(this.pluginScope, (CoroutineContext) null, (r0) null, new C00541(callback, null), 3, (Object) null);
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void getSwid(@NotNull Function1<? super Result<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.Companion companion = Result.Companion;
        AuthenticationManager authenticationManager = this.authenticationManager;
        callback.invoke(Result.box-impl(Result.constructor-impl(authenticationManager != null ? authenticationManager.getUserSwid() : null)));
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void getToken(@NotNull Function1<? super Result<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.Companion companion = Result.Companion;
        AuthenticationManager authenticationManager = this.authenticationManager;
        callback.invoke(Result.box-impl(Result.constructor-impl(authenticationManager != null ? authenticationManager.getAuthZJwtToken() : null)));
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void getTrustLevel(@NotNull Function1<? super Result<String>, Unit> callback) {
        TrustLevel trustLevel;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.Companion companion = Result.Companion;
        AuthenticationManager authenticationManager = this.authenticationManager;
        callback.invoke(Result.box-impl(Result.constructor-impl((authenticationManager == null || (trustLevel = authenticationManager.getTrustLevel()) == null) ? null : trustLevel.name())));
    }

    @Override // com.disney.dpep_profile.DpepProfileHostApi
    @Deprecated(message = "Use isLoggedIn instead", replaceWith = @ReplaceWith(expression = "isLoggedIn", imports = {}))
    public void isAuthenticated(@NotNull Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.Companion companion = Result.Companion;
        AuthenticationManager authenticationManager = this.authenticationManager;
        callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.valueOf(authenticationManager != null ? authenticationManager.isUserAuthenticated() : false))));
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void isLoggedIn(@NotNull Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.Companion companion = Result.Companion;
        AuthenticationManager authenticationManager = this.authenticationManager;
        callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.valueOf(authenticationManager != null ? authenticationManager.isUserAuthenticated() : false))));
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void launchIdentityFlow(@NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.dpep_profile.DpepProfilePlugin.launchIdentityFlow.1
            public boolean onCancel() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onError() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onSuccess() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.TRUE)));
                }
                return true;
            }
        });
        final LightBoxNavigationEntry lightBoxNavigationEntryBuild = LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).build();
        lightBoxNavigationEntryBuild.applyBundle(bundle);
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.disney.dpep_profile.o
                @Override // java.lang.Runnable
                public final void run() {
                    DpepProfilePlugin.launchIdentityFlow$lambda$0(this.a, lightBoxNavigationEntryBuild, atomicBoolean, callback);
                }
            });
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    @Override // com.disney.dpep_profile.DxProfileHostApi
    public void launchReauth(@NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.dpep_profile.DpepProfilePlugin.launchReauth.1
            public boolean onCancel() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onError() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onSuccess() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.TRUE)));
                }
                return true;
            }
        });
        final LightBoxNavigationEntry lightBoxNavigationEntryBuild = LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).build();
        lightBoxNavigationEntryBuild.applyBundle(bundle);
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.disney.dpep_profile.n
                @Override // java.lang.Runnable
                public final void run() {
                    DpepProfilePlugin.launchReauth$lambda$0(this.a, lightBoxNavigationEntryBuild, atomicBoolean, callback);
                }
            });
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    @Override // com.disney.dpep_profile.DpepProfileHostApi
    @Deprecated(message = "Use launchIdentityFlow instead", replaceWith = @ReplaceWith(expression = "launchIdentityFlow", imports = {}))
    public void login(@NotNull final Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.dpep_profile.DpepProfilePlugin.login.1
            public boolean onCancel() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onError() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
                }
                return true;
            }

            public boolean onSuccess() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function1<Result<Boolean>, Unit> function1 = callback;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(Boolean.TRUE)));
                }
                return true;
            }
        });
        final LightBoxNavigationEntry lightBoxNavigationEntryBuild = LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).build();
        lightBoxNavigationEntryBuild.applyBundle(bundle);
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.disney.dpep_profile.p
                @Override // java.lang.Runnable
                public final void run() {
                    DpepProfilePlugin.login$lambda$0(this.a, lightBoxNavigationEntryBuild, atomicBoolean, callback);
                }
            });
        } else if (atomicBoolean.compareAndSet(false, true)) {
            Result.Companion companion = Result.Companion;
            callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.FALSE)));
        }
    }

    @Override // com.disney.dpep_profile.DpepProfileHostApi, com.disney.dpep_profile.DxProfileHostApi
    public void logout(@NotNull Function1<? super Result<Boolean>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ProfileManager profileManager = this.profileManager;
        if (profileManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileManager");
            profileManager = null;
        }
        profileManager.logoutUser();
        Result.Companion companion = Result.Companion;
        callback.invoke(Result.box-impl(Result.constructor-impl(Boolean.TRUE)));
    }

    public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Application application = binding.getActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        com.disney.wdpro.aligator.c cVarResolveNavigator = resolveNavigator(application);
        if (cVarResolveNavigator == null) {
            cVarResolveNavigator = null;
        }
        this.navigator = cVarResolveNavigator;
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) throws Exception {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        this.pluginScope = q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)));
        this.mainHandler = new Handler(Looper.getMainLooper());
        DpepProfileHostApi.Companion companion = DpepProfileHostApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        DpepProfileHostApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        DxProfileHostApi.Companion companion2 = DxProfileHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        DxProfileHostApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        ProfileUIComponentProvider applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ProfileUIComponentProvider profileUIComponentProvider = (Application) applicationContext;
        try {
            ProfileComponent profileUiComponent = profileUIComponentProvider.getProfileUiComponent();
            this.profileConfiguration = profileUiComponent.getProfileConfiguration();
            this.profileManager = profileUiComponent.getProfileManager();
            AuthenticationManager authenticationManager = profileUiComponent.getAuthenticationManager();
            if (authenticationManager == null) {
                throw new IllegalStateException("ProfileUIComponent.authenticationManager must not be null");
            }
            this.authenticationManager = authenticationManager;
            try {
                StickyEventBus stickyEventBus = ((StickyEventBusProvider) profileUIComponentProvider).getStickyEventBus();
                this.authStateStreamHandler = new AuthStateStreamHandler(stickyEventBus, this.authenticationManager);
                IsLoggedInStreamHandler.Companion companion3 = IsLoggedInStreamHandler.INSTANCE;
                BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
                Intrinsics.checkNotNullExpressionValue(binaryMessenger3, "getBinaryMessenger(...)");
                AuthStateStreamHandler authStateStreamHandler = this.authStateStreamHandler;
                Intrinsics.checkNotNull(authStateStreamHandler);
                IsLoggedInStreamHandler.Companion.register$default(companion3, binaryMessenger3, authStateStreamHandler, null, 4, null);
                this.authStateIsAuthenticatedStreamHandler = new AuthStateIsAuthenticatedStreamHandler(stickyEventBus, this.authenticationManager);
                IsAuthenticatedStreamHandler.Companion companion4 = IsAuthenticatedStreamHandler.INSTANCE;
                BinaryMessenger binaryMessenger4 = flutterPluginBinding.getBinaryMessenger();
                Intrinsics.checkNotNullExpressionValue(binaryMessenger4, "getBinaryMessenger(...)");
                AuthStateIsAuthenticatedStreamHandler authStateIsAuthenticatedStreamHandler = this.authStateIsAuthenticatedStreamHandler;
                Intrinsics.checkNotNull(authStateIsAuthenticatedStreamHandler);
                IsAuthenticatedStreamHandler.Companion.register$default(companion4, binaryMessenger4, authStateIsAuthenticatedStreamHandler, null, 4, null);
            } catch (Exception e) {
                e.getMessage();
                IsLoggedInStreamHandler isLoggedInStreamHandler = new IsLoggedInStreamHandler() { // from class: com.disney.dpep_profile.DpepProfilePlugin$onAttachedToEngine$noOpHandler$1
                };
                IsLoggedInStreamHandler.Companion companion5 = IsLoggedInStreamHandler.INSTANCE;
                BinaryMessenger binaryMessenger5 = flutterPluginBinding.getBinaryMessenger();
                Intrinsics.checkNotNullExpressionValue(binaryMessenger5, "getBinaryMessenger(...)");
                IsLoggedInStreamHandler.Companion.register$default(companion5, binaryMessenger5, isLoggedInStreamHandler, null, 4, null);
                IsAuthenticatedStreamHandler isAuthenticatedStreamHandler = new IsAuthenticatedStreamHandler() { // from class: com.disney.dpep_profile.DpepProfilePlugin$onAttachedToEngine$dxProfileNoOpHandler$1
                };
                IsAuthenticatedStreamHandler.Companion companion6 = IsAuthenticatedStreamHandler.INSTANCE;
                BinaryMessenger binaryMessenger6 = flutterPluginBinding.getBinaryMessenger();
                Intrinsics.checkNotNullExpressionValue(binaryMessenger6, "getBinaryMessenger(...)");
                IsAuthenticatedStreamHandler.Companion.register$default(companion6, binaryMessenger6, isAuthenticatedStreamHandler, null, 4, null);
            }
        } catch (Exception e2) {
            e2.getMessage();
            throw e2;
        }
    }

    public void onDetachedFromActivity() {
        this.compositeDisposable.dispose();
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Handler handler = this.mainHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mainHandler = null;
        AuthStateStreamHandler authStateStreamHandler = this.authStateStreamHandler;
        if (authStateStreamHandler != null) {
            authStateStreamHandler.onCancel(null);
        }
        this.authStateStreamHandler = null;
        AuthStateIsAuthenticatedStreamHandler authStateIsAuthenticatedStreamHandler = this.authStateIsAuthenticatedStreamHandler;
        if (authStateIsAuthenticatedStreamHandler != null) {
            authStateIsAuthenticatedStreamHandler.onCancel(null);
        }
        this.authStateIsAuthenticatedStreamHandler = null;
        DpepProfileHostApi.Companion companion = DpepProfileHostApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        DpepProfileHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        DxProfileHostApi.Companion companion2 = DxProfileHostApi.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        DxProfileHostApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
        q0.f(this.pluginScope, (CancellationException) null, 1, (Object) null);
    }

    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Application application = binding.getActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        this.navigator = resolveNavigator(application);
    }
}
