package el0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerClient;
import com.huawei.hms.ads.installreferrer.api.InstallReferrerStateListener;
import com.miui.referrer.api.GetAppsReferrerClient;
import com.miui.referrer.api.GetAppsReferrerStateListener;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import fl0.InstallReferrerResult;
import hl0.j;
import hl0.t;
import hl0.y;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013\u001a)\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Landroid/content/Context;", "context", "Lfl0/a;", "e", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "j", "k", "i", Utils.Str.EMPTY_STRING, "fbAppId", "m", "(Landroid/content/Context;Ljava/lang/String;)Lfl0/a;", "provider", "n", "c", Utils.Str.EMPTY_STRING, "allReferrers", "h", "(Ljava/util/List;)Lfl0/a;", "g", "latestReferrer", "l", "(Ljava/util/List;Lfl0/a;)Lfl0/a;", "Branch-SDK_release"}, k = 2, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$2", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_CAPTURE_ERROR_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.p;
            this.o = 1;
            Object objD = c.d(context, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2", f = "InstallReferrers.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 3}, l = {n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER, n36.CHEERIOS_FLIGHT_PATH_END_FIELD_NUMBER, n36.CHEERIOS_STABILIZE_START_FIELD_NUMBER, n36.CHEERIOS_FLIGHT_START_FIELD_NUMBER, n36.CHEERIOS_FLIGHT_RETURN_FIELD_NUMBER}, m = "invokeSuspend", n = {"huaweiReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "samsungReferrer", "xiaomiReferrer", "metaReferrer", "xiaomiReferrer", "metaReferrer", "metaReferrer"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        int t;
        int u;
        private /* synthetic */ Object v;
        final /* synthetic */ Context w;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$googleReferrer$1", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_STABILIZE_FAILURE_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
            int o;
            final /* synthetic */ Context p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.p, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                Object objE = c.e(context, this);
                return objE == coroutine_suspended ? coroutine_suspended : objE;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
                return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: el0.c$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$huaweiReferrer$1", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_FLIGHT_PATH_START_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        static final class C0016b extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
            int o;
            final /* synthetic */ Context p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0016b(Context context, Continuation<? super C0016b> continuation) {
                super(2, continuation);
                this.p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C0016b(this.p, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                Object objF = c.f(context, this);
                return objF == coroutine_suspended ? coroutine_suspended : objF;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
                return ((C0016b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: el0.c$b$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$metaReferrer$1", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_FLIGHT_COLLISION_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        static final class C0017c extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
            int o;
            final /* synthetic */ Context p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0017c(Context context, Continuation<? super C0017c> continuation) {
                super(2, continuation);
                this.p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C0017c(this.p, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                Object objI = c.i(context, this);
                return objI == coroutine_suspended ? coroutine_suspended : objI;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
                return ((C0017c) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$samsungReferrer$1", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_FW_UPDATE_SUCCESS_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        static final class d extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
            int o;
            final /* synthetic */ Context p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Context context, Continuation<? super d> continuation) {
                super(2, continuation);
                this.p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new d(this.p, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                Object objJ = c.j(context, this);
                return objJ == coroutine_suspended ? coroutine_suspended : objJ;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
                return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
        @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$fetchLatestInstallReferrer$fetchAll$2$xiaomiReferrer$1", f = "InstallReferrers.kt", i = {}, l = {n36.CHEERIOS_FW_CRASH_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
        static final class e extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
            int o;
            final /* synthetic */ Context p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Context context, Continuation<? super e> continuation) {
                super(2, continuation);
                this.p = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new e(this.p, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                this.o = 1;
                Object objK = c.k(context, this);
                return objK == coroutine_suspended ? coroutine_suspended : objK;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
                return ((e) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.w = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.w, continuation);
            bVar.v = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x015a  */
        /* JADX WARN: Code duplicated, block: B:31:0x0175  */
        /* JADX WARN: Code duplicated, block: B:35:0x018d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            w0 w0VarB;
            InstallReferrerResult[] aVarArr;
            int i;
            Object objAwait;
            w0 w0Var;
            w0 w0Var2;
            InstallReferrerResult[] aVarArr2;
            w0 w0Var3;
            Object objAwait2;
            InstallReferrerResult[] aVarArr3;
            int i2;
            Object objAwait3;
            w0 w0Var4;
            w0 w0Var5;
            InstallReferrerResult[] aVarArr4;
            int i3;
            Object objAwait4;
            w0 w0Var6;
            int i4;
            InstallReferrerResult[] aVarArr5;
            Object objAwait5;
            InstallReferrerResult[] aVarArr6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = this.u;
            int i6 = 2;
            int i7 = 1;
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.v;
                w0 w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new a(this.w, null), 3, (Object) null);
                w0 w0VarB3 = i.b(p0Var, (CoroutineContext) null, (r0) null, new C0016b(this.w, null), 3, (Object) null);
                w0 w0VarB4 = i.b(p0Var, (CoroutineContext) null, (r0) null, new d(this.w, null), 3, (Object) null);
                w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new e(this.w, null), 3, (Object) null);
                w0 w0VarB5 = i.b(p0Var, (CoroutineContext) null, (r0) null, new C0017c(this.w, null), 3, (Object) null);
                aVarArr = new InstallReferrerResult[5];
                this.v = w0VarB3;
                this.o = w0VarB4;
                this.p = w0VarB;
                this.q = w0VarB5;
                this.r = aVarArr;
                this.s = aVarArr;
                i = 0;
                this.t = 0;
                this.u = 1;
                objAwait = w0VarB2.await(this);
                if (objAwait != coroutine_suspended) {
                    w0Var = w0VarB4;
                    w0Var2 = w0VarB5;
                    aVarArr2 = aVarArr;
                    w0Var3 = w0VarB3;
                }
                return coroutine_suspended;
            }
            if (i5 == 1) {
                int i8 = this.t;
                aVarArr2 = (InstallReferrerResult[]) this.s;
                aVarArr = (InstallReferrerResult[]) this.r;
                w0 w0Var7 = (w0) this.q;
                w0 w0Var8 = (w0) this.p;
                w0 w0Var9 = (w0) this.o;
                w0Var3 = (w0) this.v;
                ResultKt.throwOnFailure(obj);
                w0Var2 = w0Var7;
                w0VarB = w0Var8;
                w0Var = w0Var9;
                i = i8;
                objAwait = obj;
            } else {
                if (i5 == 2) {
                    i7 = this.t;
                    InstallReferrerResult[] aVarArr7 = (InstallReferrerResult[]) this.r;
                    aVarArr3 = (InstallReferrerResult[]) this.q;
                    w0 w0Var10 = (w0) this.p;
                    w0 w0Var11 = (w0) this.o;
                    w0Var = (w0) this.v;
                    ResultKt.throwOnFailure(obj);
                    w0Var2 = w0Var10;
                    w0VarB = w0Var11;
                    aVarArr = aVarArr7;
                    objAwait2 = obj;
                    aVarArr[i7] = (InstallReferrerResult) objAwait2;
                    this.v = w0VarB;
                    this.o = w0Var2;
                    this.p = aVarArr3;
                    this.q = aVarArr3;
                    this.r = null;
                    this.t = 2;
                    i2 = 3;
                    this.u = 3;
                    objAwait3 = w0Var.await(this);
                    if (objAwait3 != coroutine_suspended) {
                        w0Var4 = w0VarB;
                        w0Var5 = w0Var2;
                        aVarArr4 = aVarArr3;
                        aVarArr3[i6] = (InstallReferrerResult) objAwait3;
                        this.v = w0Var5;
                        this.o = aVarArr4;
                        this.p = aVarArr4;
                        this.q = null;
                        this.t = i2;
                        i3 = 4;
                        this.u = 4;
                        objAwait4 = w0Var4.await(this);
                        if (objAwait4 != coroutine_suspended) {
                            w0Var6 = w0Var5;
                            i4 = i2;
                            aVarArr5 = aVarArr4;
                            aVarArr5[i4] = (InstallReferrerResult) objAwait4;
                            this.v = aVarArr4;
                            this.o = aVarArr4;
                            this.p = null;
                            this.t = i3;
                            this.u = 5;
                            objAwait5 = w0Var6.await(this);
                            if (objAwait5 != coroutine_suspended) {
                                aVarArr6 = aVarArr4;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i5 == 3) {
                    i6 = this.t;
                    InstallReferrerResult[] aVarArr8 = (InstallReferrerResult[]) this.q;
                    InstallReferrerResult[] aVarArr9 = (InstallReferrerResult[]) this.p;
                    w0 w0Var12 = (w0) this.o;
                    w0Var4 = (w0) this.v;
                    ResultKt.throwOnFailure(obj);
                    aVarArr3 = aVarArr8;
                    i2 = 3;
                    w0Var5 = w0Var12;
                    aVarArr4 = aVarArr9;
                    objAwait3 = obj;
                    aVarArr3[i6] = (InstallReferrerResult) objAwait3;
                    this.v = w0Var5;
                    this.o = aVarArr4;
                    this.p = aVarArr4;
                    this.q = null;
                    this.t = i2;
                    i3 = 4;
                    this.u = 4;
                    objAwait4 = w0Var4.await(this);
                    if (objAwait4 != coroutine_suspended) {
                        w0Var6 = w0Var5;
                        i4 = i2;
                        aVarArr5 = aVarArr4;
                        aVarArr5[i4] = (InstallReferrerResult) objAwait4;
                        this.v = aVarArr4;
                        this.o = aVarArr4;
                        this.p = null;
                        this.t = i3;
                        this.u = 5;
                        objAwait5 = w0Var6.await(this);
                        if (objAwait5 != coroutine_suspended) {
                            aVarArr6 = aVarArr4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i5 == 4) {
                    i4 = this.t;
                    aVarArr5 = (InstallReferrerResult[]) this.p;
                    InstallReferrerResult[] aVarArr10 = (InstallReferrerResult[]) this.o;
                    w0 w0Var13 = (w0) this.v;
                    ResultKt.throwOnFailure(obj);
                    i3 = 4;
                    aVarArr4 = aVarArr10;
                    w0Var6 = w0Var13;
                    objAwait4 = obj;
                    aVarArr5[i4] = (InstallReferrerResult) objAwait4;
                    this.v = aVarArr4;
                    this.o = aVarArr4;
                    this.p = null;
                    this.t = i3;
                    this.u = 5;
                    objAwait5 = w0Var6.await(this);
                    if (objAwait5 != coroutine_suspended) {
                        aVarArr6 = aVarArr4;
                    }
                    return coroutine_suspended;
                }
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i9 = this.t;
                aVarArr6 = (InstallReferrerResult[]) this.o;
                InstallReferrerResult[] aVarArr11 = (InstallReferrerResult[]) this.v;
                ResultKt.throwOnFailure(obj);
                i3 = i9;
                aVarArr4 = aVarArr11;
                objAwait5 = obj;
            }
            aVarArr6[i3] = (InstallReferrerResult) objAwait5;
            return c.h(CollectionsKt.listOf((Object[]) aVarArr4));
            aVarArr2[i] = (InstallReferrerResult) objAwait;
            this.v = w0Var;
            this.o = w0VarB;
            this.p = w0Var2;
            this.q = aVarArr;
            this.r = aVarArr;
            this.s = null;
            this.t = 1;
            this.u = 2;
            objAwait2 = w0Var3.await(this);
            if (objAwait2 != coroutine_suspended) {
                aVarArr3 = aVarArr;
                aVarArr[i7] = (InstallReferrerResult) objAwait2;
                this.v = w0VarB;
                this.o = w0Var2;
                this.p = aVarArr3;
                this.q = aVarArr3;
                this.r = null;
                this.t = 2;
                i2 = 3;
                this.u = 3;
                objAwait3 = w0Var.await(this);
                if (objAwait3 != coroutine_suspended) {
                    w0Var4 = w0VarB;
                    w0Var5 = w0Var2;
                    aVarArr4 = aVarArr3;
                    aVarArr3[i6] = (InstallReferrerResult) objAwait3;
                    this.v = w0Var5;
                    this.o = aVarArr4;
                    this.p = aVarArr4;
                    this.q = null;
                    this.t = i2;
                    i3 = 4;
                    this.u = 4;
                    objAwait4 = w0Var4.await(this);
                    if (objAwait4 != coroutine_suspended) {
                        w0Var6 = w0Var5;
                        i4 = i2;
                        aVarArr5 = aVarArr4;
                        aVarArr5[i4] = (InstallReferrerResult) objAwait4;
                        this.v = aVarArr4;
                        this.o = aVarArr4;
                        this.p = null;
                        this.t = i3;
                        this.u = 5;
                        objAwait5 = w0Var6.await(this);
                        if (objAwait5 != coroutine_suspended) {
                            aVarArr6 = aVarArr4;
                            aVarArr6[i3] = (InstallReferrerResult) objAwait5;
                            return c.h(CollectionsKt.listOf((Object[]) aVarArr4));
                        }
                    }
                }
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((b) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: el0.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getGooglePlayStoreReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class C0018c extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        /* JADX INFO: renamed from: el0.c$c$a */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"el0/c$c$a", "Lse/c;", Utils.Str.EMPTY_STRING, "responseInt", Utils.Str.EMPTY_STRING, "a", "(I)V", "b", "()V", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class a implements se.c {
            final /* synthetic */ x<InstallReferrerResult> a;
            final /* synthetic */ se.a b;

            a(x<InstallReferrerResult> xVar, se.a aVar) {
                this.a = xVar;
                this.b = aVar;
            }

            public void a(int responseInt) {
                j.l("getGooglePlayStoreReferrerDetails onInstallReferrerSetupFinished response code: " + responseInt);
                InstallReferrerResult aVar = null;
                if (responseInt == 0) {
                    x<InstallReferrerResult> xVar = this.a;
                    try {
                        se.d dVarB = this.b.b();
                        aVar = new InstallReferrerResult(t.Google_Play_Store.getKey(), dVarB.b(), dVarB.d(), dVarB.e(), Long.valueOf(dVarB.c()), Long.valueOf(dVarB.f()), false, 64, null);
                    } catch (Exception e) {
                        j.m("Caught getGooglePlayStoreReferrerDetails installReferrer exception: " + e);
                    }
                    xVar.D(aVar);
                } else {
                    this.a.D((Object) null);
                }
                this.b.a();
            }

            public void b() {
                if (this.a.isCompleted()) {
                    return;
                }
                this.a.D((Object) null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0018c(Context context, Continuation<? super C0018c> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C0018c(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    x xVarC = z.c((f2) null, 1, (Object) null);
                    se.a aVarA = se.a.c(this.p.getApplicationContext()).a();
                    aVarA.d(new a(xVarC, aVarA));
                    this.o = 1;
                    obj = xVarC.await(this);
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
                j.m("Caught getGooglePlayStoreReferrerDetails exception: " + e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((C0018c) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getHuaweiAppGalleryReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"el0/c$d$a", "Lcom/huawei/hms/ads/installreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class a implements InstallReferrerStateListener {
            final /* synthetic */ x<InstallReferrerResult> a;
            final /* synthetic */ InstallReferrerClient b;

            a(x<InstallReferrerResult> xVar, InstallReferrerClient installReferrerClient) {
                this.a = xVar;
                this.b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!jl0.a.a("com.huawei.hms.ads.installreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    x xVarC = z.c((f2) null, 1, (Object) null);
                    InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.p).build();
                    installReferrerClientBuild.startConnection(new a(xVarC, installReferrerClientBuild));
                    this.o = 1;
                    obj = xVarC.await(this);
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
                j.m("Caught getHuaweiAppGalleryReferrerDetails exception: " + e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getMetaInstallReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, Continuation<? super e> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String fbAppID = y.k;
                if (fbAppID != null && fbAppID.length() != 0) {
                    j.l("Begin getMetaInstallReferrerDetails");
                    Context context = this.p;
                    Intrinsics.checkNotNullExpressionValue(fbAppID, "fbAppID");
                    return c.m(context, fbAppID);
                }
                j.a("No Facebook App ID provided. Can't check for Meta Install Referrer");
                return null;
            } catch (Exception e) {
                j.b("Exception in getMetaInstallReferrerDetails: " + e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((e) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getSamsungGalaxyStoreReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {n36.PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"el0/c$f$a", "Lcom/samsung/android/sdk/sinstallreferrer/api/InstallReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class a implements com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerStateListener {
            final /* synthetic */ x<InstallReferrerResult> a;
            final /* synthetic */ com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient b;

            a(x<InstallReferrerResult> xVar, com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClient) {
                this.a = xVar;
                this.b = installReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!jl0.a.a("com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient")) {
                        return null;
                    }
                    x xVarC = z.c((f2) null, 1, (Object) null);
                    com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient installReferrerClientBuild = com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient.newBuilder(this.p).build();
                    installReferrerClientBuild.startConnection(new a(xVarC, installReferrerClientBuild));
                    this.o = 1;
                    obj = xVarC.await(this);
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
                j.m("Caught getSamsungGalaxyStoreReferrerDetails exception: " + e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((f) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lfl0/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lfl0/a;"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "io.branch.coroutines.InstallReferrersKt$getXiaomiGetAppsReferrerDetails$2", f = "InstallReferrers.kt", i = {}, l = {n36.CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super InstallReferrerResult>, Object> {
        int o;
        final /* synthetic */ Context p;

        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"el0/c$g$a", "Lcom/miui/referrer/api/GetAppsReferrerStateListener;", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
        public static final class a implements GetAppsReferrerStateListener {
            final /* synthetic */ x<InstallReferrerResult> a;
            final /* synthetic */ GetAppsReferrerClient b;

            a(x<InstallReferrerResult> xVar, GetAppsReferrerClient getAppsReferrerClient) {
                this.a = xVar;
                this.b = getAppsReferrerClient;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.p = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!jl0.a.a("com.miui.referrer.api.GetAppsReferrerClient")) {
                        return null;
                    }
                    x xVarC = z.c((f2) null, 1, (Object) null);
                    GetAppsReferrerClient getAppsReferrerClientBuild = GetAppsReferrerClient.Companion.newBuilder(this.p).build();
                    getAppsReferrerClientBuild.startConnection(new a(xVarC, getAppsReferrerClientBuild));
                    this.o = 1;
                    obj = xVarC.await(this);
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
                j.m("Caught getXiaomiGetAppsReferrerDetails exception: " + e);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super InstallReferrerResult> continuation) {
            return ((g) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final Object c(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        int iC = y.D(context).C();
        j.l("InstallReferrer fetch timeout in milliseconds: " + iC);
        return iC > 0 ? m3.e(iC, new a(context, null), continuation) : d(context, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Context context, Continuation<? super InstallReferrerResult> continuation) {
        return b3.c(new b(context, null), continuation);
    }

    @Nullable
    public static final Object e(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return i.g(g1.a(), new C0018c(context, null), continuation);
    }

    @Nullable
    public static final Object f(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return i.g(g1.a(), new d(context, null), continuation);
    }

    @Nullable
    public static final InstallReferrerResult g(@NotNull List<InstallReferrerResult> allReferrers) {
        Object obj;
        Intrinsics.checkNotNullParameter(allReferrers, "allReferrers");
        Iterator it = CollectionsKt.filterNotNull(allReferrers).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long jB = ((InstallReferrerResult) next).getInstallBeginTimestampSeconds();
                do {
                    Object next2 = it.next();
                    long jB2 = ((InstallReferrerResult) next2).getInstallBeginTimestampSeconds();
                    if (jB < jB2) {
                        next = next2;
                        jB = jB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (InstallReferrerResult) obj;
    }

    @Nullable
    public static final InstallReferrerResult h(@NotNull List<InstallReferrerResult> allReferrers) {
        Intrinsics.checkNotNullParameter(allReferrers, "allReferrers");
        InstallReferrerResult aVarG = g(allReferrers);
        List listFilterNotNull = CollectionsKt.filterNotNull(allReferrers);
        if ((listFilterNotNull instanceof Collection) && listFilterNotNull.isEmpty()) {
            return aVarG;
        }
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((InstallReferrerResult) it.next()).getAppStore(), t.Meta_Install_Referrer.getKey())) {
                Intrinsics.checkNotNull(aVarG);
                return l(allReferrers, aVarG);
            }
        }
        return aVarG;
    }

    @Nullable
    public static final Object i(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return i.g(g1.a(), new e(context, null), continuation);
    }

    @Nullable
    public static final Object j(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return i.g(g1.a(), new f(context, null), continuation);
    }

    @Nullable
    public static final Object k(@NotNull Context context, @NotNull Continuation<? super InstallReferrerResult> continuation) {
        return i.g(g1.a(), new g(context, null), continuation);
    }

    private static final InstallReferrerResult l(List<InstallReferrerResult> list, InstallReferrerResult aVar) {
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
        } while (!Intrinsics.areEqual(((InstallReferrerResult) next2).getAppStore(), t.Meta_Install_Referrer.getKey()));
        InstallReferrerResult aVar2 = (InstallReferrerResult) next2;
        Intrinsics.checkNotNull(aVar2);
        if (aVar2.getIsClickThrough()) {
            return (Intrinsics.areEqual(aVar.getAppStore(), t.Google_Play_Store.getKey()) && aVar.getReferrerClickTimestampSeconds() == aVar2.getReferrerClickTimestampSeconds()) ? aVar2 : aVar;
        }
        Iterator it2 = CollectionsKt.filterNotNull(list2).iterator();
        do {
            if (!it2.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it2.next();
        } while (!Intrinsics.areEqual(((InstallReferrerResult) next3).getAppStore(), t.Google_Play_Store.getKey()));
        InstallReferrerResult aVar3 = (InstallReferrerResult) next3;
        if (aVar3 != null && aVar3.getReferrerClickTimestampSeconds() == 0) {
            return aVar2;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(list2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!Intrinsics.areEqual(((InstallReferrerResult) obj).getAppStore(), t.Meta_Install_Referrer.getKey())) {
                arrayList.add(obj);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long jB = ((InstallReferrerResult) next).getInstallBeginTimestampSeconds();
                do {
                    Object next4 = it3.next();
                    long jB2 = ((InstallReferrerResult) next4).getInstallBeginTimestampSeconds();
                    if (jB < jB2) {
                        next = next4;
                        jB = jB2;
                    }
                } while (it3.hasNext());
            }
        }
        return (InstallReferrerResult) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstallReferrerResult m(Context context, String str) {
        return g(CollectionsKt.mutableListOf(n(context, "content://com.facebook.katana.provider.InstallReferrerProvider/" + str), n(context, "content://com.instagram.contentprovider.InstallReferrerProvider/" + str), n(context, "content://com.facebook.lite.provider.InstallReferrerProvider/" + str)));
    }

    private static final InstallReferrerResult n(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"install_referrer", "is_ct", "actual_timestamp"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                j.a("getMetaInstallReferrerDetails - cursor is empty or null for provider " + str);
                CloseableKt.closeFinally(cursorQuery, null);
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("actual_timestamp");
            int columnIndex2 = cursorQuery.getColumnIndex("is_ct");
            int columnIndex3 = cursorQuery.getColumnIndex("install_referrer");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                long j = cursorQuery.getLong(columnIndex);
                boolean z = cursorQuery.getInt(columnIndex2) == 1;
                String string = cursorQuery.getString(columnIndex3);
                try {
                    String strDecode = URLDecoder.decode(string, Constants.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(installReferrerString, \"UTF-8\")");
                    String strSubstringAfter = StringsKt.substringAfter(strDecode, "utm_content=", Utils.Str.EMPTY_STRING);
                    if (strSubstringAfter.length() == 0) {
                        j.m("getMetaInstallReferrerDetails - utm_content is empty for provider " + str);
                        CloseableKt.closeFinally(cursorQuery, null);
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("getMetaInstallReferrerDetails - Got Meta Install Referrer as ");
                    sb.append(z ? "click-through" : "view-through");
                    sb.append(" from provider ");
                    sb.append(str);
                    sb.append(": ");
                    sb.append(string);
                    j.d(sb.toString());
                    try {
                        InstallReferrerResult aVar = new InstallReferrerResult(t.Meta_Install_Referrer.getKey(), new JSONObject(strSubstringAfter).getLong("t"), string, j, null, null, z);
                        CloseableKt.closeFinally(cursorQuery, null);
                        return aVar;
                    } catch (JSONException e2) {
                        j.m("getMetaInstallReferrerDetails - JSONException in queryProvider: " + e2);
                        CloseableKt.closeFinally(cursorQuery, null);
                        return null;
                    }
                } catch (IllegalArgumentException e3) {
                    j.m("getMetaInstallReferrerDetails - Error decoding URL: " + e3);
                    CloseableKt.closeFinally(cursorQuery, null);
                    return null;
                }
            }
            j.m("getMetaInstallReferrerDetails - Required column not found in cursor for provider " + str);
            CloseableKt.closeFinally(cursorQuery, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }
}
