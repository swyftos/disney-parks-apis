package com.urbanairship.iam.adapter;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import com.urbanairship.Predicate;
import com.urbanairship.android.layout.util.UrlInfo;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.automation.utils.NetworkMonitor;
import com.urbanairship.iam.InAppActivityMonitorKt;
import com.urbanairship.iam.InAppMessage;
import com.urbanairship.iam.InAppMessageKt;
import com.urbanairship.iam.analytics.InAppMessageAnalyticsInterface;
import com.urbanairship.iam.assets.AirshipCachedAssets;
import com.urbanairship.messagecenter.MessageCenter;
import com.urbanairship.util.DerivedStateFlow;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/urbanairship/iam/adapter/DelegatingDisplayAdapter;", "Lcom/urbanairship/iam/adapter/DisplayAdapter;", MessageCenter.MESSAGE_DATA_SCHEME, "Lcom/urbanairship/iam/InAppMessage;", "assets", "Lcom/urbanairship/iam/assets/AirshipCachedAssets;", "delegate", "Lcom/urbanairship/iam/adapter/DelegatingDisplayAdapter$Delegate;", "networkMonitor", "Lcom/urbanairship/automation/utils/NetworkMonitor;", "activityMonitor", "Lcom/urbanairship/app/ActivityMonitor;", "(Lcom/urbanairship/iam/InAppMessage;Lcom/urbanairship/iam/assets/AirshipCachedAssets;Lcom/urbanairship/iam/adapter/DelegatingDisplayAdapter$Delegate;Lcom/urbanairship/automation/utils/NetworkMonitor;Lcom/urbanairship/app/ActivityMonitor;)V", "getDelegate", "()Lcom/urbanairship/iam/adapter/DelegatingDisplayAdapter$Delegate;", "isReady", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "display", "Lcom/urbanairship/iam/adapter/DisplayResult;", "context", "Landroid/content/Context;", "analytics", "Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;", "(Landroid/content/Context;Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Delegate", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDelegatingDisplayAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingDisplayAdapter.kt\ncom/urbanairship/iam/adapter/DelegatingDisplayAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1747#2,3:64\n*S KotlinDebug\n*F\n+ 1 DelegatingDisplayAdapter.kt\ncom/urbanairship/iam/adapter/DelegatingDisplayAdapter\n*L\n39#1:64,3\n*E\n"})
public final class DelegatingDisplayAdapter implements DisplayAdapter {
    private final Delegate delegate;
    private final StateFlow isReady;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rR\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/urbanairship/iam/adapter/DelegatingDisplayAdapter$Delegate;", "", "activityPredicate", "Lcom/urbanairship/Predicate;", "Landroid/app/Activity;", "getActivityPredicate", "()Lcom/urbanairship/Predicate;", "display", "Lcom/urbanairship/iam/adapter/DisplayResult;", "context", "Landroid/content/Context;", "analytics", "Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;", "(Landroid/content/Context;Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Delegate {
        @MainThread
        @Nullable
        Object display(@NotNull Context context, @NotNull InAppMessageAnalyticsInterface inAppMessageAnalyticsInterface, @NotNull Continuation<? super DisplayResult> continuation);

        @Nullable
        Predicate<Activity> getActivityPredicate();
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UrlInfo.UrlType.values().length];
            try {
                iArr[UrlInfo.UrlType.WEB_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UrlInfo.UrlType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UrlInfo.UrlType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    public DelegatingDisplayAdapter(@NotNull InAppMessage message, @NotNull AirshipCachedAssets assets, @NotNull Delegate delegate, @NotNull final NetworkMonitor networkMonitor, @NotNull final ActivityMonitor activityMonitor) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(activityMonitor, "activityMonitor");
        this.delegate = delegate;
        List<UrlInfo> urlInfos = InAppMessageKt.getUrlInfos(message);
        final boolean z = false;
        if (urlInfos == null || !urlInfos.isEmpty()) {
            for (UrlInfo urlInfo : urlInfos) {
                int i = WhenMappings.$EnumSwitchMapping$0[urlInfo.getType().ordinal()];
                if (i == 1) {
                    Boolean requiresNetwork = urlInfo.getRequiresNetwork();
                    Intrinsics.checkNotNullExpressionValue(requiresNetwork, "getRequiresNetwork(...)");
                    zBooleanValue = requiresNetwork.booleanValue();
                } else if (i == 2) {
                    Boolean requiresNetwork2 = urlInfo.getRequiresNetwork();
                    Intrinsics.checkNotNullExpressionValue(requiresNetwork2, "getRequiresNetwork(...)");
                    if (requiresNetwork2.booleanValue()) {
                        String url = urlInfo.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                        if (assets.isCached(url)) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Boolean requiresNetwork3 = urlInfo.getRequiresNetwork();
                    Intrinsics.checkNotNullExpressionValue(requiresNetwork3, "getRequiresNetwork(...)");
                    zBooleanValue = requiresNetwork3.booleanValue();
                }
                if (zBooleanValue) {
                    z = true;
                    break;
                }
            }
        }
        this.isReady = new DerivedStateFlow(new Function0() { // from class: com.urbanairship.iam.adapter.DelegatingDisplayAdapter.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf((!z || ((Boolean) networkMonitor.isConnected().getValue()).booleanValue()) && !activityMonitor.getResumedActivities(this.getDelegate().getActivityPredicate()).isEmpty());
            }
        }, FlowKt.combine(networkMonitor.isConnected(), InAppActivityMonitorKt.resumedActivitiesUpdates(activityMonitor, this.delegate.getActivityPredicate()), new AnonymousClass2(z, null)));
    }

    @NotNull
    public final Delegate getDelegate() {
        return this.delegate;
    }

    @Override // com.urbanairship.iam.adapter.DisplayAdapter
    @NotNull
    public StateFlow<Boolean> isReady() {
        return this.isReady;
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.adapter.DelegatingDisplayAdapter$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $needsNetwork;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Continuation continuation) {
            super(3, continuation);
            this.$needsNetwork = z;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        public final Object invoke(boolean z, boolean z2, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$needsNetwork, continuation);
            anonymousClass2.Z$0 = z;
            anonymousClass2.Z$1 = z2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean((!this.$needsNetwork || this.Z$0) && this.Z$1);
        }
    }

    @Override // com.urbanairship.iam.adapter.DisplayAdapter
    @Nullable
    public Object display(@NotNull Context context, @NotNull InAppMessageAnalyticsInterface inAppMessageAnalyticsInterface, @NotNull Continuation<? super DisplayResult> continuation) {
        return this.delegate.display(context, inAppMessageAnalyticsInterface, continuation);
    }
}
