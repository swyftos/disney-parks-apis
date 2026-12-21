package com.amplitude.android.plugins;

import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amplitude.android.utilities.AndroidNetworkConnectivityChecker;
import com.amplitude.android.utilities.AndroidNetworkListener;
import com.amplitude.core.Amplitude;
import com.amplitude.core.Configuration;
import com.amplitude.core.platform.Plugin;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/amplitude/android/plugins/AndroidNetworkConnectivityCheckerPlugin;", "Lcom/amplitude/core/platform/Plugin;", "()V", "amplitude", "Lcom/amplitude/core/Amplitude;", "getAmplitude", "()Lcom/amplitude/core/Amplitude;", "setAmplitude", "(Lcom/amplitude/core/Amplitude;)V", "networkConnectivityChecker", "Lcom/amplitude/android/utilities/AndroidNetworkConnectivityChecker;", "getNetworkConnectivityChecker$android_release", "()Lcom/amplitude/android/utilities/AndroidNetworkConnectivityChecker;", "setNetworkConnectivityChecker$android_release", "(Lcom/amplitude/android/utilities/AndroidNetworkConnectivityChecker;)V", "networkListener", "Lcom/amplitude/android/utilities/AndroidNetworkListener;", "getNetworkListener$android_release", "()Lcom/amplitude/android/utilities/AndroidNetworkListener;", "setNetworkListener$android_release", "(Lcom/amplitude/android/utilities/AndroidNetworkListener;)V", LiveUpdateRequest.TYPE, "Lcom/amplitude/core/platform/Plugin$Type;", "getType", "()Lcom/amplitude/core/platform/Plugin$Type;", "setup", "", "teardown", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidNetworkConnectivityCheckerPlugin implements Plugin {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Void Disabled = null;
    public Amplitude amplitude;
    public AndroidNetworkConnectivityChecker networkConnectivityChecker;
    public AndroidNetworkListener networkListener;
    private final Plugin.Type type = Plugin.Type.Before;

    @Override // com.amplitude.core.platform.Plugin
    @NotNull
    public Plugin.Type getType() {
        return this.type;
    }

    @Override // com.amplitude.core.platform.Plugin
    @NotNull
    public Amplitude getAmplitude() {
        Amplitude amplitude = this.amplitude;
        if (amplitude != null) {
            return amplitude;
        }
        Intrinsics.throwUninitializedPropertyAccessException("amplitude");
        return null;
    }

    @Override // com.amplitude.core.platform.Plugin
    public void setAmplitude(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "<set-?>");
        this.amplitude = amplitude;
    }

    @NotNull
    public final AndroidNetworkConnectivityChecker getNetworkConnectivityChecker$android_release() {
        AndroidNetworkConnectivityChecker androidNetworkConnectivityChecker = this.networkConnectivityChecker;
        if (androidNetworkConnectivityChecker != null) {
            return androidNetworkConnectivityChecker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityChecker");
        return null;
    }

    public final void setNetworkConnectivityChecker$android_release(@NotNull AndroidNetworkConnectivityChecker androidNetworkConnectivityChecker) {
        Intrinsics.checkNotNullParameter(androidNetworkConnectivityChecker, "<set-?>");
        this.networkConnectivityChecker = androidNetworkConnectivityChecker;
    }

    @NotNull
    public final AndroidNetworkListener getNetworkListener$android_release() {
        AndroidNetworkListener androidNetworkListener = this.networkListener;
        if (androidNetworkListener != null) {
            return androidNetworkListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkListener");
        return null;
    }

    public final void setNetworkListener$android_release(@NotNull AndroidNetworkListener androidNetworkListener) {
        Intrinsics.checkNotNullParameter(androidNetworkListener, "<set-?>");
        this.networkListener = androidNetworkListener;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amplitude/android/plugins/AndroidNetworkConnectivityCheckerPlugin$Companion;", "", "()V", BucketLifecycleConfiguration.DISABLED, "", "getDisabled", "()Ljava/lang/Void;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final Void getDisabled() {
            return AndroidNetworkConnectivityCheckerPlugin.Disabled;
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public void setup(@NotNull final Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        super.setup(amplitude);
        amplitude.getLogger().debug("Installing AndroidNetworkConnectivityPlugin, offline feature should be supported.");
        Configuration configuration = amplitude.getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        setNetworkConnectivityChecker$android_release(new AndroidNetworkConnectivityChecker(((com.amplitude.android.Configuration) configuration).getContext(), amplitude.getLogger()));
        BuildersKt.launch$default(amplitude.getAmplitudeScope(), amplitude.getStorageIODispatcher(), (CoroutineStart) null, new AnonymousClass1(amplitude, this, null), 2, (Object) null);
        AndroidNetworkListener.NetworkChangeCallback networkChangeCallback = new AndroidNetworkListener.NetworkChangeCallback() { // from class: com.amplitude.android.plugins.AndroidNetworkConnectivityCheckerPlugin$setup$networkChangeHandler$1
            @Override // com.amplitude.android.utilities.AndroidNetworkListener.NetworkChangeCallback
            public void onNetworkAvailable() {
                amplitude.getLogger().debug("AndroidNetworkListener, onNetworkAvailable.");
                amplitude.getConfiguration().setOffline(Boolean.FALSE);
                amplitude.flush();
            }

            @Override // com.amplitude.android.utilities.AndroidNetworkListener.NetworkChangeCallback
            public void onNetworkUnavailable() {
                amplitude.getLogger().debug("AndroidNetworkListener, onNetworkUnavailable.");
                amplitude.getConfiguration().setOffline(Boolean.TRUE);
            }
        };
        Configuration configuration2 = amplitude.getConfiguration();
        Intrinsics.checkNotNull(configuration2, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        setNetworkListener$android_release(new AndroidNetworkListener(((com.amplitude.android.Configuration) configuration2).getContext(), amplitude.getLogger()));
        getNetworkListener$android_release().setNetworkChangeCallback(networkChangeCallback);
        getNetworkListener$android_release().startListening();
    }

    /* JADX INFO: renamed from: com.amplitude.android.plugins.AndroidNetworkConnectivityCheckerPlugin$setup$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Amplitude $amplitude;
        int label;
        final /* synthetic */ AndroidNetworkConnectivityCheckerPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Amplitude amplitude, AndroidNetworkConnectivityCheckerPlugin androidNetworkConnectivityCheckerPlugin, Continuation continuation) {
            super(2, continuation);
            this.$amplitude = amplitude;
            this.this$0 = androidNetworkConnectivityCheckerPlugin;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$amplitude, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$amplitude.getConfiguration().setOffline(Boxing.boxBoolean(!this.this$0.getNetworkConnectivityChecker$android_release().isConnected()));
            return Unit.INSTANCE;
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public void teardown() {
        getNetworkListener$android_release().stopListening();
    }
}
