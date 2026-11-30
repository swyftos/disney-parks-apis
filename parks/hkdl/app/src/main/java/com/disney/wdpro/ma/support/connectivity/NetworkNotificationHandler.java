package com.disney.wdpro.ma.support.connectivity;

import android.net.Network;
import android.os.Handler;
import android.os.Message;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler;", "Landroid/os/Handler;", "networkStatusListener", "Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler$NetworkStatusListener;", "<init>", "(Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler$NetworkStatusListener;)V", "weakStatusListener", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "handleMessage", MMEConstants.EMPTY, "msg", "Landroid/os/Message;", "NetworkStatusListener", "ma-connectivity_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class NetworkNotificationHandler extends Handler {
    private final WeakReference<NetworkStatusListener> weakStatusListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/connectivity/NetworkNotificationHandler$NetworkStatusListener;", MMEConstants.EMPTY, "connected", MMEConstants.EMPTY, "network", "Landroid/net/Network;", "(Landroid/net/Network;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnected", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-connectivity_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public interface NetworkStatusListener {
        Object connected(Network network, Continuation<? super Unit> continuation);

        Object disconnected(Continuation<? super Unit> continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.connectivity.NetworkNotificationHandler$handleMessage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MMEConstants.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.connectivity.NetworkNotificationHandler$handleMessage$1", f = "ConnectivityServiceStatusNotifier.kt", i = {}, l = {134, 137}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Message $msg;
        int label;
        final /* synthetic */ NetworkNotificationHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Message message, NetworkNotificationHandler networkNotificationHandler, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$msg = message;
            this.this$0 = networkNotificationHandler;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$msg, this.this$0, continuation);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
        
            if (r5.connected((android.net.Network) r1, r4) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
        
            if (r5.disconnected(r4) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                switch (this.$msg.what) {
                    case ConnectivityServiceStatusNotifier.NO_INTERNET_CONNECTION_MSG /* 347639 */:
                        NetworkStatusListener networkStatusListener = (NetworkStatusListener) this.this$0.weakStatusListener.get();
                        if (networkStatusListener != null) {
                            this.label = 2;
                        }
                        break;
                    case ConnectivityServiceStatusNotifier.CONNECTED_TO_INTERNET_MSG /* 347640 */:
                        NetworkStatusListener networkStatusListener2 = (NetworkStatusListener) this.this$0.weakStatusListener.get();
                        if (networkStatusListener2 != null) {
                            Object obj2 = this.$msg.obj;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Network");
                            this.label = 1;
                        }
                        break;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NetworkNotificationHandler(NetworkStatusListener networkStatusListener) {
        Intrinsics.checkNotNullParameter(networkStatusListener, "networkStatusListener");
        this.weakStatusListener = new WeakReference<>(networkStatusListener);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        i.f((CoroutineContext) null, new AnonymousClass1(msg, this, null), 1, (Object) null);
    }
}
