package io.branch.coroutines;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerDetails;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import io.branch.data.InstallReferrerResult;
import io.branch.referral.BranchLogger;
import io.branch.referral.Defines;
import io.branch.referral.PrefHelper;
import io.branch.referral.util.DependencyUtilsKt;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstallReferrers.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r\u001a\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\"\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\r2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002\u001a\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"actualTimestamp", "", "installReferrer", "isCt", "fetchLatestInstallReferrer", "Lio/branch/data/InstallReferrerResult;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGooglePlayStoreReferrerDetails", "getHuaweiAppGalleryReferrerDetails", "getLatestInstallTimeStamp", "allReferrers", "", "getLatestValidReferrerStore", "getMetaInstallReferrerDetails", "getSamsungGalaxyStoreReferrerDetails", "getXiaomiGetAppsReferrerDetails", "handleMetaInstallReferrer", "latestReferrer", "queryMetaInstallReferrers", "fbAppId", "queryProvider", "provider", "Branch-SDK_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class InstallReferrersKt {
    private static final String actualTimestamp = "actual_timestamp";
    private static final String installReferrer = "install_referrer";
    private static final String isCt = "is_ct";

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$getGooglePlayStoreReferrerDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getGooglePlayStoreReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class C00312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00312(Context context, Continuation<? super C00312> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00312(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                    final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.$context.getApplicationContext()).build();
                    installReferrerClientBuild.startConnection(new InstallReferrerStateListener() { // from class: io.branch.coroutines.InstallReferrersKt.getGooglePlayStoreReferrerDetails.2.1
                        public void onInstallReferrerSetupFinished(int responseInt) {
                            BranchLogger.v("getGooglePlayStoreReferrerDetails onInstallReferrerSetupFinished response code: " + responseInt);
                            InstallReferrerResult installReferrerResult = null;
                            if (responseInt == 0) {
                                CompletableDeferred<InstallReferrerResult> completableDeferred = completableDeferredCompletableDeferred$default;
                                try {
                                    ReferrerDetails installReferrer = installReferrerClientBuild.getInstallReferrer();
                                    installReferrerResult = new InstallReferrerResult(Defines.Jsonkey.Google_Play_Store.getKey(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()), Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()), false, 64, null);
                                } catch (Exception e) {
                                    BranchLogger.w("Caught getGooglePlayStoreReferrerDetails installReferrer exception: " + e);
                                }
                                completableDeferred.complete(installReferrerResult);
                            } else {
                                completableDeferredCompletableDeferred$default.complete((Object) null);
                            }
                            installReferrerClientBuild.endConnection();
                        }

                        public void onInstallReferrerServiceDisconnected() {
                            if (completableDeferredCompletableDeferred$default.isCompleted()) {
                                return;
                            }
                            completableDeferredCompletableDeferred$default.complete((Object) null);
                        }
                    });
                    this.label = 1;
                    obj = completableDeferredCompletableDeferred$default.await((Continuation) this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e) {
                BranchLogger.w("Caught getGooglePlayStoreReferrerDetails exception: " + e);
                return null;
            }
        }
    }

    public static final Object getGooglePlayStoreReferrerDetails(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C00312(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$getHuaweiAppGalleryReferrerDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getHuaweiAppGalleryReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    static final class C00322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00322(Context context, Continuation<? super C00322> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00322(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (DependencyUtilsKt.classExists(DependencyUtilsKt.huaweiInstallReferrerClass)) {
                        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        final com.huawei.hms.ads.installreferrer.api.InstallReferrerClient installReferrerClientBuild = com.huawei.hms.ads.installreferrer.api.InstallReferrerClient.newBuilder(this.$context).build();
                        installReferrerClientBuild.startConnection(new com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener() { // from class: io.branch.coroutines.InstallReferrersKt.getHuaweiAppGalleryReferrerDetails.2.1
                            public void onInstallReferrerSetupFinished(int responseInt) {
                                BranchLogger.v("getHuaweiAppGalleryReferrerDetails onInstallReferrerSetupFinished response code: " + responseInt);
                                InstallReferrerResult installReferrerResult = null;
                                if (responseInt == 0) {
                                    CompletableDeferred<InstallReferrerResult> completableDeferred = completableDeferredCompletableDeferred$default;
                                    try {
                                        com.huawei.hms.ads.installreferrer.api.ReferrerDetails installReferrer = installReferrerClientBuild.getInstallReferrer();
                                        installReferrerResult = new InstallReferrerResult(Defines.Jsonkey.Huawei_App_Gallery.getKey(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), null, null, false, 64, null);
                                    } catch (Exception e) {
                                        BranchLogger.w("Caught getHuaweiAppGalleryReferrerDetails exception: " + e);
                                    }
                                    completableDeferred.complete(installReferrerResult);
                                } else {
                                    BranchLogger.w("Caught getHuaweiAppGalleryReferrerDetails response code: " + responseInt);
                                    completableDeferredCompletableDeferred$default.complete((Object) null);
                                }
                                installReferrerClientBuild.endConnection();
                            }

                            public void onInstallReferrerServiceDisconnected() {
                                if (completableDeferredCompletableDeferred$default.isCompleted()) {
                                    return;
                                }
                                completableDeferredCompletableDeferred$default.complete((Object) null);
                            }
                        });
                        this.label = 1;
                        obj = completableDeferredCompletableDeferred$default.await((Continuation) this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e) {
                BranchLogger.w("Caught getHuaweiAppGalleryReferrerDetails exception: " + e);
                return null;
            }
        }
    }

    public static final Object getHuaweiAppGalleryReferrerDetails(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C00322(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$getSamsungGalaxyStoreReferrerDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getSamsungGalaxyStoreReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    static final class C00342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00342(Context context, Continuation<? super C00342> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00342(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (DependencyUtilsKt.classExists(DependencyUtilsKt.samsungInstallReferrerClass)) {
                        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        final com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClientBuild = com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient.newBuilder(this.$context).build();
                        installReferrerClientBuild.startConnection(new com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener() { // from class: io.branch.coroutines.InstallReferrersKt.getSamsungGalaxyStoreReferrerDetails.2.1
                            @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener
                            public void onInstallReferrerSetupFinished(int p0) {
                                BranchLogger.v("getSamsungGalaxyStoreReferrerDetails onInstallReferrerSetupFinished response code: " + p0);
                                InstallReferrerResult installReferrerResult = null;
                                if (p0 == 0) {
                                    CompletableDeferred<InstallReferrerResult> completableDeferred = completableDeferredCompletableDeferred$default;
                                    try {
                                        com.samsung.android.sdk.sinstallreferrer.api.ReferrerDetails installReferrer = installReferrerClientBuild.getInstallReferrer();
                                        installReferrerResult = new InstallReferrerResult(Defines.Jsonkey.Samsung_Galaxy_Store.getKey(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), null, null, false, 64, null);
                                    } catch (Exception e) {
                                        BranchLogger.e("Caught getSamsungGalaxyStoreReferrerDetails exception: " + e);
                                    }
                                    completableDeferred.complete(installReferrerResult);
                                } else {
                                    BranchLogger.w("Caught getSamsungGalaxyStoreReferrerDetails response code: " + p0);
                                    completableDeferredCompletableDeferred$default.complete((Object) null);
                                }
                                installReferrerClientBuild.endConnection();
                            }

                            @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener
                            public void onInstallReferrerServiceDisconnected() {
                                if (completableDeferredCompletableDeferred$default.isCompleted()) {
                                    return;
                                }
                                completableDeferredCompletableDeferred$default.complete((Object) null);
                            }
                        });
                        this.label = 1;
                        obj = completableDeferredCompletableDeferred$default.await((Continuation) this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e) {
                BranchLogger.w("Caught getSamsungGalaxyStoreReferrerDetails exception: " + e);
                return null;
            }
        }
    }

    public static final Object getSamsungGalaxyStoreReferrerDetails(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C00342(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$getXiaomiGetAppsReferrerDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getXiaomiGetAppsReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    static final class C00352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00352(Context context, Continuation<? super C00352> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00352(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (DependencyUtilsKt.classExists(DependencyUtilsKt.xiaomiInstallReferrerClass)) {
                        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        final GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(this.$context).build();
                        getAppsReferrerClientBuild.startConnection(new GetAppsReferrerStateListener() { // from class: io.branch.coroutines.InstallReferrersKt.getXiaomiGetAppsReferrerDetails.2.1
                            public void onGetAppsReferrerSetupFinished(int state) {
                                BranchLogger.v("getXiaomiGetAppsReferrerDetails onInstallReferrerSetupFinished response code: " + state);
                                InstallReferrerResult installReferrerResult = null;
                                if (state == 0) {
                                    CompletableDeferred<InstallReferrerResult> completableDeferred = completableDeferredCompletableDeferred$default;
                                    try {
                                        GetAppsReferrerDetails installReferrer = getAppsReferrerClientBuild.getInstallReferrer();
                                        installReferrerResult = new InstallReferrerResult(Defines.Jsonkey.Xiaomi_Get_Apps.getKey(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), Long.valueOf(installReferrer.getInstallBeginTimestampServerSeconds()), Long.valueOf(installReferrer.getReferrerClickTimestampServerSeconds()), false, 64, null);
                                    } catch (Exception e) {
                                        BranchLogger.e("Caught getXiaomiGetAppsReferrerDetails exception: " + e);
                                    }
                                    completableDeferred.complete(installReferrerResult);
                                } else {
                                    BranchLogger.w("Caught getXiaomiGetAppsReferrerDetails response code: " + state);
                                    completableDeferredCompletableDeferred$default.complete((Object) null);
                                }
                                getAppsReferrerClientBuild.endConnection();
                            }

                            public void onGetAppsServiceDisconnected() {
                                if (completableDeferredCompletableDeferred$default.isCompleted()) {
                                    return;
                                }
                                completableDeferredCompletableDeferred$default.complete((Object) null);
                            }
                        });
                        this.label = 1;
                        obj = completableDeferredCompletableDeferred$default.await((Continuation) this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (InstallReferrerResult) obj;
            } catch (Exception e) {
                BranchLogger.w("Caught getXiaomiGetAppsReferrerDetails exception: " + e);
                return null;
            }
        }
    }

    public static final Object getXiaomiGetAppsReferrerDetails(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C00352(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$getMetaInstallReferrerDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getMetaInstallReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00332(Context context, Continuation<? super C00332> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00332(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String str = PrefHelper.fbAppId_;
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    BranchLogger.v("Begin getMetaInstallReferrerDetails");
                    Context context = this.$context;
                    Intrinsics.checkNotNullExpressionValue(str, "fbAppID");
                    return InstallReferrersKt.queryMetaInstallReferrers(context, str);
                }
                BranchLogger.d("No Facebook App ID provided. Can't check for Meta Install Referrer");
                return null;
            } catch (Exception e) {
                BranchLogger.e("Exception in getMetaInstallReferrerDetails: " + e);
                return null;
            }
        }
    }

    public static final Object getMetaInstallReferrerDetails(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C00332(context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstallReferrerResult queryMetaInstallReferrers(Context context, String str) {
        return getLatestInstallTimeStamp(CollectionsKt.mutableListOf(new InstallReferrerResult[]{queryProvider(context, "content://com.facebook.katana.provider.InstallReferrerProvider/" + str), queryProvider(context, "content://com.instagram.contentprovider.InstallReferrerProvider/" + str), queryProvider(context, "content://com.facebook.lite.provider.InstallReferrerProvider/" + str)}));
    }

    private static final InstallReferrerResult queryProvider(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{installReferrer, isCt, actualTimestamp}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            if (!cursor2.moveToFirst()) {
                BranchLogger.d("getMetaInstallReferrerDetails - cursor is empty or null for provider " + str);
                CloseableKt.closeFinally(cursor, (Throwable) null);
                return null;
            }
            int columnIndex = cursor2.getColumnIndex(actualTimestamp);
            int columnIndex2 = cursor2.getColumnIndex(isCt);
            int columnIndex3 = cursor2.getColumnIndex(installReferrer);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                long j = cursor2.getLong(columnIndex);
                boolean z = cursor2.getInt(columnIndex2) == 1;
                String string = cursor2.getString(columnIndex3);
                try {
                    String strDecode = URLDecoder.decode(string, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(installReferrerString, \"UTF-8\")");
                    String strSubstringAfter = StringsKt.substringAfter(strDecode, "utm_content=", "");
                    if (strSubstringAfter.length() == 0) {
                        BranchLogger.w("getMetaInstallReferrerDetails - utm_content is empty for provider " + str);
                        CloseableKt.closeFinally(cursor, (Throwable) null);
                        return null;
                    }
                    BranchLogger.i("getMetaInstallReferrerDetails - Got Meta Install Referrer as " + (z ? "click-through" : "view-through") + " from provider " + str + ": " + string);
                    try {
                        InstallReferrerResult installReferrerResult = new InstallReferrerResult(Defines.Jsonkey.Meta_Install_Referrer.getKey(), new JSONObject(strSubstringAfter).getLong("t"), string, j, null, null, z);
                        CloseableKt.closeFinally(cursor, (Throwable) null);
                        return installReferrerResult;
                    } catch (JSONException e) {
                        BranchLogger.w("getMetaInstallReferrerDetails - JSONException in queryProvider: " + e);
                        CloseableKt.closeFinally(cursor, (Throwable) null);
                        return null;
                    }
                } catch (IllegalArgumentException e2) {
                    BranchLogger.w("getMetaInstallReferrerDetails - Error decoding URL: " + e2);
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                    return null;
                }
            }
            BranchLogger.w("getMetaInstallReferrerDetails - Required column not found in cursor for provider " + str);
            CloseableKt.closeFinally(cursor, (Throwable) null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    public static final Object fetchLatestInstallReferrer(Context context, Continuation<? super InstallReferrerResult> continuation) {
        int installReferrerTimeout = PrefHelper.getInstance(context).getInstallReferrerTimeout();
        BranchLogger.v("InstallReferrer fetch timeout in milliseconds: " + installReferrerTimeout);
        if (installReferrerTimeout > 0) {
            return TimeoutKt.withTimeoutOrNull(installReferrerTimeout, new AnonymousClass2(context, null), continuation);
        }
        return fetchLatestInstallReferrer$fetchAll(context, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object fetchLatestInstallReferrer$fetchAll(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return SupervisorKt.supervisorScope(new InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2(context, null), continuation);
    }

    /* JADX INFO: renamed from: io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2, reason: invalid class name */
    /* JADX INFO: compiled from: InstallReferrers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/branch/data/InstallReferrerResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2", f = "InstallReferrers.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InstallReferrerResult>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InstallReferrerResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objFetchLatestInstallReferrer$fetchAll = InstallReferrersKt.fetchLatestInstallReferrer$fetchAll(this.$context, (Continuation) this);
            return objFetchLatestInstallReferrer$fetchAll == coroutine_suspended ? coroutine_suspended : objFetchLatestInstallReferrer$fetchAll;
        }
    }

    public static final InstallReferrerResult getLatestValidReferrerStore(List<InstallReferrerResult> list) {
        Intrinsics.checkNotNullParameter(list, "allReferrers");
        InstallReferrerResult latestInstallTimeStamp = getLatestInstallTimeStamp(list);
        List listFilterNotNull = CollectionsKt.filterNotNull(list);
        if ((listFilterNotNull instanceof Collection) && listFilterNotNull.isEmpty()) {
            return latestInstallTimeStamp;
        }
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((InstallReferrerResult) it.next()).getAppStore(), Defines.Jsonkey.Meta_Install_Referrer.getKey())) {
                Intrinsics.checkNotNull(latestInstallTimeStamp);
                return handleMetaInstallReferrer(list, latestInstallTimeStamp);
            }
        }
        return latestInstallTimeStamp;
    }

    public static final InstallReferrerResult getLatestInstallTimeStamp(List<InstallReferrerResult> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "allReferrers");
        Iterator it = CollectionsKt.filterNotNull(list).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long installBeginTimestampSeconds = ((InstallReferrerResult) next).getInstallBeginTimestampSeconds();
                do {
                    Object next2 = it.next();
                    long installBeginTimestampSeconds2 = ((InstallReferrerResult) next2).getInstallBeginTimestampSeconds();
                    if (installBeginTimestampSeconds < installBeginTimestampSeconds2) {
                        next = next2;
                        installBeginTimestampSeconds = installBeginTimestampSeconds2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (InstallReferrerResult) obj;
    }

    private static final InstallReferrerResult handleMetaInstallReferrer(List<InstallReferrerResult> list, InstallReferrerResult installReferrerResult) {
        Object next;
        Object next2;
        Object next3;
        List<InstallReferrerResult> list2 = list;
        Iterator it = CollectionsKt.filterNotNull(list2).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it.next();
        } while (!Intrinsics.areEqual(((InstallReferrerResult) next2).getAppStore(), Defines.Jsonkey.Meta_Install_Referrer.getKey()));
        InstallReferrerResult installReferrerResult2 = (InstallReferrerResult) next2;
        Intrinsics.checkNotNull(installReferrerResult2);
        if (installReferrerResult2.isClickThrough()) {
            return (Intrinsics.areEqual(installReferrerResult.getAppStore(), Defines.Jsonkey.Google_Play_Store.getKey()) && installReferrerResult.getReferrerClickTimestampSeconds() == installReferrerResult2.getReferrerClickTimestampSeconds()) ? installReferrerResult2 : installReferrerResult;
        }
        Iterator it2 = CollectionsKt.filterNotNull(list2).iterator();
        do {
            if (!it2.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it2.next();
        } while (!Intrinsics.areEqual(((InstallReferrerResult) next3).getAppStore(), Defines.Jsonkey.Google_Play_Store.getKey()));
        InstallReferrerResult installReferrerResult3 = (InstallReferrerResult) next3;
        if (installReferrerResult3 != null && installReferrerResult3.getReferrerClickTimestampSeconds() == 0) {
            return installReferrerResult2;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(list2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!Intrinsics.areEqual(((InstallReferrerResult) obj).getAppStore(), Defines.Jsonkey.Meta_Install_Referrer.getKey())) {
                arrayList.add(obj);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long installBeginTimestampSeconds = ((InstallReferrerResult) next).getInstallBeginTimestampSeconds();
                do {
                    Object next4 = it3.next();
                    long installBeginTimestampSeconds2 = ((InstallReferrerResult) next4).getInstallBeginTimestampSeconds();
                    if (installBeginTimestampSeconds < installBeginTimestampSeconds2) {
                        next = next4;
                        installBeginTimestampSeconds = installBeginTimestampSeconds2;
                    }
                } while (it3.hasNext());
            }
        }
        return (InstallReferrerResult) next;
    }
}
