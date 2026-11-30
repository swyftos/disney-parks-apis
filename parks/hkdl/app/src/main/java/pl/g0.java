package pl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.m2;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.HKDLNavigationBarAccessibility;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.components.HKDLNavigationBarKt;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlfulfillment.view.order.OrderHistoryActivity;
import com.disney.hkdluilib.view.PopUpCardAccessibility;
import com.disney.hkdluilib.view.PopUpCardKt;
import com.disney.hkdluilib.view.alert.AlertMessageBarDisplayModel;
import com.disney.hkdluilib.view.alert.AlertMessageBarKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import g1.af;
import g3.z2;
import jl.FulfillmentLocationDisplayModel;
import jl.MyOrderSectionDisplayModel;
import jl.NotificationDisplayModel;
import jl.PickUpStatusDisplayModel;
import jl.PickupLocationDisplayModel;
import jl.PrepareFoodSectionDisplayModel;
import jl.RedemptionStatusDisplayModel;
import jl.ServeMethodDisplayModel;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.C0366w;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\t\u001a-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00112\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0018²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/navigation/n0;", "navController", C4Constants.LogDomain.DEFAULT, "transactionId", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, C4Constants.LogDomain.DEFAULT, "E", "(Landroidx/navigation/n0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "(Landroidx/compose/runtime/Composer;I)V", "f0", C4Constants.LogDomain.DEFAULT, "debounceTime", "Lkotlin/Function0;", "onClick", "j0", "(JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function0;", "Lkotlin/Function1;", "n0", "(JLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "isDescriptionShown", "Lkotlinx/coroutines/f2;", "debounceJob", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nMyExperienceDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,476:1\n75#2:477\n75#2:489\n68#3:478\n57#3,10:479\n1282#4,6:490\n1282#4,6:496\n1282#4,6:502\n1282#4,6:545\n1282#4,6:588\n1282#4,6:594\n1282#4,6:601\n1282#4,6:607\n1282#4,6:613\n1282#4,6:621\n1282#4,6:629\n1282#4,6:637\n1282#4,6:647\n1282#4,6:653\n1282#4,6:664\n1282#4,6:674\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n1282#4,6:698\n1282#4,6:704\n1282#4,6:710\n1282#4,6:716\n1282#4,6:722\n1282#4,6:728\n1282#4,6:737\n1282#4,6:743\n1282#4,6:749\n1282#4,6:755\n1282#4,6:807\n1282#4,6:813\n1282#4,6:819\n87#5:508\n84#5,9:509\n87#5:551\n84#5,9:552\n94#5:663\n94#5:673\n87#5:769\n83#5,10:770\n94#5:829\n80#6,6:518\n87#6,3:533\n90#6,2:542\n80#6,6:561\n87#6,3:576\n90#6,2:585\n94#6:662\n94#6:672\n80#6,6:780\n87#6,3:795\n90#6,2:804\n94#6:828\n391#7,9:524\n400#7:544\n391#7,9:567\n400#7:587\n401#7,2:660\n401#7,2:670\n391#7,9:786\n400#7:806\n401#7,2:826\n4360#8,6:536\n4360#8,6:579\n4360#8,6:798\n113#9:600\n113#9:619\n113#9:620\n113#9:627\n113#9:628\n113#9:635\n113#9:636\n113#9:643\n113#9:644\n113#9:645\n113#9:646\n113#9:659\n113#9:734\n113#9:735\n113#9:736\n113#9:825\n66#10,5:761\n85#11:766\n117#11,2:767\n85#11:830\n117#11,2:831\n85#11:833\n117#11,2:834\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailScreenKt\n*L\n68#1:477\n72#1:489\n69#1:478\n69#1:479,10\n77#1:490,6\n82#1:496,6\n116#1:502,6\n127#1:545,6\n140#1:588,6\n145#1:594,6\n157#1:601,6\n154#1:607,6\n160#1:613,6\n182#1:621,6\n207#1:629,6\n217#1:637,6\n251#1:647,6\n252#1:653,6\n263#1:664,6\n307#1:674,6\n308#1:680,6\n319#1:686,6\n329#1:692,6\n339#1:698,6\n356#1:704,6\n369#1:710,6\n385#1:716,6\n393#1:722,6\n407#1:728,6\n438#1:737,6\n439#1:743,6\n455#1:749,6\n456#1:755,6\n283#1:807,6\n297#1:813,6\n300#1:819,6\n112#1:508\n112#1:509,9\n136#1:551\n136#1:552,9\n136#1:663\n112#1:673\n278#1:769\n278#1:770,10\n278#1:829\n112#1:518,6\n112#1:533,3\n112#1:542,2\n136#1:561,6\n136#1:576,3\n136#1:585,2\n136#1:662\n112#1:672\n278#1:780,6\n278#1:795,3\n278#1:804,2\n278#1:828\n112#1:524,9\n112#1:544\n136#1:567,9\n136#1:587\n136#1:660,2\n112#1:670,2\n278#1:786,9\n278#1:806\n278#1:826,2\n112#1:536,6\n136#1:579,6\n278#1:798,6\n151#1:600\n170#1:619\n178#1:620\n201#1:627\n204#1:628\n210#1:635\n215#1:636\n227#1:643\n236#1:644\n242#1:645\n243#1:646\n256#1:659\n416#1:734\n427#1:735\n428#1:736\n304#1:825\n106#1:761,5\n140#1:766\n140#1:767,2\n438#1:830\n438#1:831,2\n455#1:833\n455#1:834,2\n*E\n"})
public final class g0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$10$1", f = "MyExperienceDetailScreen.kt", i = {0}, l = {370}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.appcompat.app.d m;

        /* JADX INFO: renamed from: pl.g0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class C0144a<T> implements ln0.j {
            final /* synthetic */ kotlinx.coroutines.p0 a;
            final /* synthetic */ androidx.appcompat.app.d b;

            C0144a(kotlinx.coroutines.p0 p0Var, androidx.appcompat.app.d dVar) {
                this.a = p0Var;
                this.b = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                Object obj;
                Unit unit;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                androidx.fragment.app.r rVar = this.b;
                try {
                    Result.Companion companion = Result.Companion;
                    if (rVar != null) {
                        HKDLCoreApiErrorHelper.INSTANCE.showErrorDialog(rVar, str, str2);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    System.out.println((Object) String.valueOf(th2.getMessage()));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Pair<String, String>> iVarK0 = this.l.K0();
                C0144a c0144a = new C0144a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarK0.collect(c0144a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$11$1", f = "MyExperienceDetailScreen.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ h0 k;
        final /* synthetic */ d.x<String, Boolean> l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class a<T> implements ln0.j {
            final /* synthetic */ d.x<String, Boolean> a;

            a(d.x<String, Boolean> xVar) {
                this.a = xVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                if (Build.VERSION.SDK_INT >= 33) {
                    this.a.a("android.permission.POST_NOTIFICATIONS");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h0 h0Var, d.x<String, Boolean> xVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = h0Var;
            this.l = xVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> iVarA1 = this.k.a1();
                a aVar = new a(this.l);
                this.j = 1;
                if (iVarA1.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$12$1", f = "MyExperienceDetailScreen.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ h0 k;
        final /* synthetic */ androidx.appcompat.app.d l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class a<T> implements ln0.j {
            final /* synthetic */ androidx.appcompat.app.d a;
            final /* synthetic */ h0 b;

            a(androidx.appcompat.app.d dVar, h0 h0Var) {
                this.a = dVar;
                this.b = h0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                Context baseContext;
                androidx.appcompat.app.d dVar = this.a;
                if (dVar == null || (baseContext = dVar.getBaseContext()) == null) {
                    return Unit.INSTANCE;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    this.b.x1(androidx.core.content.a.checkSelfPermission(baseContext, "android.permission.POST_NOTIFICATIONS") == 0);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = h0Var;
            this.l = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> iVarJ0 = this.k.J0();
                a aVar = new a(this.l, this.k);
                this.j = 1;
                if (iVarJ0.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$7$1", f = "MyExperienceDetailScreen.kt", i = {0}, l = {330}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.navigation.n0 m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @Instrumented
        static final class a<T> implements ln0.j {
            final /* synthetic */ kotlinx.coroutines.p0 a;
            final /* synthetic */ androidx.navigation.n0 b;

            a(kotlinx.coroutines.p0 p0Var, androidx.navigation.n0 n0Var) {
                this.a = p0Var;
                this.b = n0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                Object obj;
                androidx.navigation.n0 n0Var = this.b;
                try {
                    Result.Companion companion = Result.Companion;
                    NavigationController.navigate$default(n0Var, "SCREEN_NAME_LISTING", (androidx.navigation.y1) null, (m2.a) null, 6, (Object) null);
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    th2.getMessage();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h0 h0Var, androidx.navigation.n0 n0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = n0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.l, this.m, continuation);
            dVar.k = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> iVarY0 = this.l.Y0();
                a aVar = new a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarY0.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$8$1", f = "MyExperienceDetailScreen.kt", i = {0}, l = {340}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.appcompat.app.d m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class a<T> implements ln0.j {
            final /* synthetic */ kotlinx.coroutines.p0 a;
            final /* synthetic */ androidx.appcompat.app.d b;

            a(kotlinx.coroutines.p0 p0Var, androidx.appcompat.app.d dVar) {
                this.a = p0Var;
                this.b = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Object obj;
                Unit unit;
                Context context = this.b;
                try {
                    Result.Companion companion = Result.Companion;
                    if (context != null) {
                        context.startActivity(OrderHistoryActivity.INSTANCE.a(context, str, sl.a.b.b.getName()));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    th2.getMessage();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.l, this.m, continuation);
            eVar.k = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> iVarZ0 = this.l.Z0();
                a aVar = new a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarZ0.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$MyExperienceDetailScreen$9$1", f = "MyExperienceDetailScreen.kt", i = {0}, l = {357}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.appcompat.app.d m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nMyExperienceDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceDetailScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailScreenKt$MyExperienceDetailScreen$9$1$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,476:1\n29#2:477\n*S KotlinDebug\n*F\n+ 1 MyExperienceDetailScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailScreenKt$MyExperienceDetailScreen$9$1$1\n*L\n360#1:477\n*E\n"})
        static final class a<T> implements ln0.j {
            final /* synthetic */ kotlinx.coroutines.p0 a;
            final /* synthetic */ androidx.appcompat.app.d b;

            a(kotlinx.coroutines.p0 p0Var, androidx.appcompat.app.d dVar) {
                this.a = p0Var;
                this.b = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Unit unit;
                androidx.appcompat.app.d dVar = this.b;
                try {
                    Result.Companion companion = Result.Companion;
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    intent.setFlags(268435456);
                    if (dVar != null) {
                        dVar.startActivity(intent);
                    }
                    if (dVar != null) {
                        dVar.finish();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.l, this.m, continuation);
            fVar.k = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> iVarX0 = this.l.X0();
                a aVar = new a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarX0.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"pl/g0$g", "Lk1/m0;", C4Constants.LogDomain.DEFAULT, "dispose", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MyExperienceDetailScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/MyExperienceDetailScreenKt\n*L\n1#1,69:1\n107#2,2:70\n*E\n"})
    public static final class g implements k1.m0 {
        final /* synthetic */ androidx.lifecycle.e0 a;
        final /* synthetic */ androidx.lifecycle.b0 b;

        public g(androidx.lifecycle.e0 e0Var, androidx.lifecycle.b0 b0Var) {
            this.a = e0Var;
            this.b = b0Var;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[androidx.lifecycle.u.a.values().length];
            try {
                iArr[androidx.lifecycle.u.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.u.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$debounceClick$1$1$1", f = "MyExperienceDetailScreen.kt", i = {}, l = {443}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function0<Unit> k;
        final /* synthetic */ long l;
        final /* synthetic */ k1.o1<kotlinx.coroutines.f2> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Function0<Unit> function0, long j, k1.o1<kotlinx.coroutines.f2> o1Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.k = function0;
            this.l = j;
            this.m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.k.invoke();
                long j = this.l;
                this.j = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            g0.l0(this.m, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreenKt$debounceClickWithString$1$1$1", f = "MyExperienceDetailScreen.kt", i = {}, l = {460}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Function1<String, Unit> k;
        final /* synthetic */ String l;
        final /* synthetic */ long m;
        final /* synthetic */ k1.o1<kotlinx.coroutines.f2> n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Function1<? super String, Unit> function1, String str, long j, k1.o1<kotlinx.coroutines.f2> o1Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.k = function1;
            this.l = str;
            this.m = j;
            this.n = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.k, this.l, this.m, this.n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.k.invoke(this.l);
                long j = this.m;
                this.j = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            g0.p0(this.n, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void C(Composer composer, final int i2) {
        Composer composerD = composer.D(-1549352674);
        if (composerD.g(i2 != 0, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1549352674, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.Divider (MyExperienceDetailScreen.kt:412)");
            }
            j3.a(g3.h(androidx.compose.foundation.h.d(g3.i(Modifier.a, u3.h.h(9)), b3.a.a(j70.c.hyperion_cool_gray_100, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.x
                public final Object invoke(Object obj, Object obj2) {
                    return g0.D(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(int i2, Composer composer, int i3) {
        C(composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void E(final androidx.navigation.n0 n0Var, final String str, final String str2, Composer composer, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Object obj;
        float f2;
        int i4;
        final h0 h0Var;
        int i5;
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        Composer composerD = composer.D(1498919747);
        if ((i2 & 6) == 0) {
            i3 = (composerD.R(n0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerD.changed(str2) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1498919747, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreen (MyExperienceDetailScreen.kt:66)");
            }
            Object objP = composerD.p(AndroidCompositionLocals_androidKt.g());
            final androidx.appcompat.app.d dVar = objP instanceof androidx.appcompat.app.d ? (androidx.appcompat.app.d) objP : null;
            androidx.lifecycle.u1.c cVarB = h0.INSTANCE.b(str, str2);
            androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final h0 h0Var2 = (h0) u5.d.c(Reflection.getOrCreateKotlinClass(h0.class), sVarC, (String) null, cVarB, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
            final androidx.lifecycle.e0 e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
            h.h hVar = new h.h();
            boolean zR = composerD.R(h0Var2);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: pl.e
                    public final Object invoke(Object obj2) {
                        return g0.F(h0Var2, ((Boolean) obj2).booleanValue());
                    }
                };
                composerD.I(objO);
            }
            d.x xVarD = d.e.d(hVar, (Function1) objO, composerD, 0);
            boolean zR2 = composerD.R(dVar) | composerD.R(h0Var2) | composerD.R(e0Var);
            Object objO2 = composerD.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: pl.g
                    public final Object invoke(Object obj2) {
                        return g0.G(e0Var, dVar, h0Var2, (k1.n0) obj2);
                    }
                };
                composerD.I(objO2);
            }
            k1.q0.c(e0Var, (Function1) objO2, composerD, 0);
            v2 v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
            Modifier modifierD = androidx.compose.foundation.h.d(modifierH, aVar2.j(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            Object objO3 = composerD.O();
            Composer.a aVar3 = Composer.a;
            if (objO3 == aVar3.a()) {
                objO3 = new Function1() { // from class: pl.h
                    public final Object invoke(Object obj2) {
                        return g0.K((d3.f0) obj2);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF = d3.u.f(modifierD, false, (Function1) objO3, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar4 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar4.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar5 = w2.g.y0;
            Function0 function0A = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar5.e());
            q3.b(composerA, c0VarI, aVar5.g());
            Function2 function2B = aVar5.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar5.f());
            final androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierD2 = androidx.compose.foundation.h.d(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), aVar2.j(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            String str3 = (String) androidx.compose.runtime.d0.a(h0Var2.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1).getValue();
            Integer numValueOf = Integer.valueOf(R.drawable.ic_back);
            Integer numValueOf2 = Integer.valueOf(j70.c.hyperion_blue_700);
            boolean zR3 = composerD.R(n0Var);
            Object objO4 = composerD.O();
            if (zR3 || objO4 == aVar3.a()) {
                objO4 = new Function0() { // from class: pl.i
                    public final Object invoke() {
                        return g0.L(n0Var);
                    }
                };
                composerD.I(objO4);
            }
            HKDLNavigationBarKt.HKDLNavigationBar(modifierD2, str3, null, numValueOf, numValueOf2, j0(0L, (Function0) objO4, composerD, 0, 1), null, null, null, new HKDLNavigationBarAccessibility(null, bl.a.GENERAL_CON_HEADER_LBL_TITLE.getValue(), bl.a.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composerD, (HKDLNavigationBarAccessibility.$stable << 27) | 6, 452);
            composerD = composerD;
            Modifier modifierI = androidx.compose.foundation.k2.i(aVar, v2VarD, false, (c0.w0) null, false, 14, (Object) null);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar4.k(), composerD, 0);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierI);
            Function0 function0A2 = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar5.e());
            q3.b(composerA2, c0VarI2, aVar5.g());
            Function2 function2B2 = aVar5.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar5.f());
            AlertMessageBarDisplayModel alertMessageBarDisplayModel = (AlertMessageBarDisplayModel) androidx.compose.runtime.d0.a(h0Var2.I0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (alertMessageBarDisplayModel == null) {
                composerD.v(863112509);
                composerD.t();
                i4 = 6;
                f2 = BitmapDescriptorFactory.HUE_RED;
            } else {
                composerD.v(863112510);
                Object objO5 = composerD.O();
                if (objO5 == aVar3.a()) {
                    obj = null;
                    objO5 = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO5);
                } else {
                    obj = null;
                }
                final k1.o1 o1Var = (k1.o1) objO5;
                f2 = BitmapDescriptorFactory.HUE_RED;
                Modifier modifierH2 = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, obj);
                boolean zM = M(o1Var);
                Object objO6 = composerD.O();
                if (objO6 == aVar3.a()) {
                    objO6 = new Function0() { // from class: pl.j
                        public final Object invoke() {
                            return g0.O(o1Var);
                        }
                    };
                    composerD.I(objO6);
                }
                i4 = 6;
                AlertMessageBarKt.AlertMessageBar(modifierH2, alertMessageBarDisplayModel, zM, j0(0L, (Function0) objO6, composerD, 48, 1), composerD, (AlertMessageBarDisplayModel.$stable << 3) | 6, 0);
                composerD = composerD;
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            RedemptionStatusDisplayModel redemptionStatusDisplayModel = (RedemptionStatusDisplayModel) androidx.compose.runtime.d0.a(h0Var2.W0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (redemptionStatusDisplayModel == null) {
                composerD.v(863626334);
                composerD.t();
                h0Var = h0Var2;
            } else {
                composerD.v(863626335);
                j3.a(g3.r(aVar, u3.h.h(16)), composerD, i4);
                boolean zR4 = composerD.R(h0Var2);
                Object objO7 = composerD.O();
                if (zR4 || objO7 == aVar3.a()) {
                    objO7 = new Function0() { // from class: pl.k
                        public final Object invoke() {
                            return g0.P(h0Var2);
                        }
                    };
                    composerD.I(objO7);
                }
                h0Var = h0Var2;
                Function0<Unit> function0J0 = j0(0L, (Function0) objO7, composerD, 0, 1);
                boolean zR5 = composerD.R(h0Var);
                Object objO8 = composerD.O();
                if (zR5 || objO8 == aVar3.a()) {
                    objO8 = new Function0() { // from class: pl.l
                        public final Object invoke() {
                            return g0.Q(h0Var);
                        }
                    };
                    composerD.I(objO8);
                }
                Function0 function0 = (Function0) objO8;
                boolean zR6 = composerD.R(h0Var);
                Object objO9 = composerD.O();
                if (zR6 || objO9 == aVar3.a()) {
                    objO9 = new Function1() { // from class: pl.m
                        public final Object invoke(Object obj2) {
                            return g0.R(h0Var, (Pair) obj2);
                        }
                    };
                    composerD.I(objO9);
                }
                Composer composer2 = composerD;
                e2.g(null, redemptionStatusDisplayModel, function0J0, function0, (Function1) objO9, composer2, 0, 1);
                composerD = composer2;
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            PickUpStatusDisplayModel pickUpStatusDisplayModel = (PickUpStatusDisplayModel) androidx.compose.runtime.d0.a(h0Var.S0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (pickUpStatusDisplayModel == null) {
                composerD.v(864275288);
                composerD.t();
                i5 = 16;
            } else {
                composerD.v(864275289);
                i5 = 16;
                float f3 = 16;
                Composer composer3 = composerD;
                o1.f(o2.q(g3.h(aVar, f2, 1, (Object) null), u3.h.h(f3), u3.h.h(f3), u3.h.h(f3), u3.h.h(f3)), pickUpStatusDisplayModel.getTitle(), pickUpStatusDisplayModel.getAnimation(), pickUpStatusDisplayModel.getContent(), composer3, 0, 0);
                composerD = composer3;
                Unit unit3 = Unit.INSTANCE;
                composerD.t();
            }
            NotificationDisplayModel notificationDisplayModel = (NotificationDisplayModel) androidx.compose.runtime.d0.a(h0Var.R0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (notificationDisplayModel == null) {
                composerD.v(864756377);
                composerD.t();
            } else {
                composerD.v(864756378);
                j3.a(g3.r(aVar, u3.h.h(8)), composerD, 6);
                boolean zR7 = composerD.R(dVar) | composerD.R(h0Var);
                Object objO10 = composerD.O();
                if (zR7 || objO10 == aVar3.a()) {
                    objO10 = new Function0() { // from class: pl.n
                        public final Object invoke() {
                            return g0.S(f0Var, dVar, h0Var);
                        }
                    };
                    composerD.I(objO10);
                }
                a1.g(aVar, notificationDisplayModel, j0(0L, (Function0) objO10, composerD, 0, 1), composerD, 6);
                Unit unit4 = Unit.INSTANCE;
                composerD.t();
            }
            AlertMessageBarDisplayModel alertMessageBarDisplayModel2 = (AlertMessageBarDisplayModel) androidx.compose.runtime.d0.a(h0Var.P0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (alertMessageBarDisplayModel2 == null) {
                composerD.v(865941259);
            } else {
                composerD.v(865941260);
                float f4 = i5;
                j3.a(g3.r(aVar, u3.h.h(f4)), composerD, 6);
                f0(composerD, 0);
                Modifier modifierP = o2.p(aVar, u3.h.h(f4), f2, 2, (Object) null);
                Object objO11 = composerD.O();
                if (objO11 == aVar3.a()) {
                    objO11 = new Function0() { // from class: pl.o
                        public final Object invoke() {
                            return g0.T();
                        }
                    };
                    composerD.I(objO11);
                }
                Composer composer4 = composerD;
                AlertMessageBarKt.AlertMessageBar(modifierP, alertMessageBarDisplayModel2, true, (Function0) objO11, composer4, (AlertMessageBarDisplayModel.$stable << 3) | 3462, 0);
                composerD = composer4;
                f0(composerD, 0);
                j3.a(g3.r(aVar, u3.h.h(f4)), composerD, 6);
                Unit unit5 = Unit.INSTANCE;
            }
            composerD.t();
            PrepareFoodSectionDisplayModel prepareFoodSectionDisplayModel = (PrepareFoodSectionDisplayModel) androidx.compose.runtime.d0.a(h0Var.U0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (prepareFoodSectionDisplayModel == null) {
                composerD.v(866436236);
            } else {
                composerD.v(866436237);
                Modifier modifierP2 = o2.p(aVar, u3.h.h(i5), f2, 2, (Object) null);
                boolean zR8 = composerD.R(h0Var);
                Object objO12 = composerD.O();
                if (zR8 || objO12 == aVar3.a()) {
                    objO12 = new Function0() { // from class: pl.p
                        public final Object invoke() {
                            return g0.U(h0Var);
                        }
                    };
                    composerD.I(objO12);
                }
                u1.f(modifierP2, prepareFoodSectionDisplayModel, j0(0L, (Function0) objO12, composerD, 0, 1), composerD, 6, 0);
                Unit unit6 = Unit.INSTANCE;
            }
            composerD.t();
            PickupLocationDisplayModel pickupLocationDisplayModel = (PickupLocationDisplayModel) androidx.compose.runtime.d0.a(h0Var.T0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (pickupLocationDisplayModel == null) {
                composerD.v(866836508);
            } else {
                composerD.v(866836509);
                C(composerD, 0);
                float f5 = i5;
                i1.c(o2.q(aVar, u3.h.h(f5), u3.h.h(f5), u3.h.h(f5), u3.h.h(24)), pickupLocationDisplayModel, composerD, 6);
                Unit unit7 = Unit.INSTANCE;
            }
            composerD.t();
            FulfillmentLocationDisplayModel fulfillmentLocationDisplayModel = (FulfillmentLocationDisplayModel) androidx.compose.runtime.d0.a(h0Var.N0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (fulfillmentLocationDisplayModel == null) {
                composerD.v(867191241);
            } else {
                composerD.v(867191242);
                C(composerD, 0);
                float f6 = i5;
                pl.d.d(fulfillmentLocationDisplayModel, o2.q(aVar, u3.h.h(f6), u3.h.h(f6), u3.h.h(f6), u3.h.h(24)), composerD, 48, 0);
                Unit unit8 = Unit.INSTANCE;
            }
            composerD.t();
            ServeMethodDisplayModel serveMethodDisplayModel = (ServeMethodDisplayModel) androidx.compose.runtime.d0.a(h0Var.getServeMethodDisplayModel(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (serveMethodDisplayModel == null) {
                composerD.v(867521856);
            } else {
                composerD.v(867521857);
                C(composerD, 0);
                h2.c(o2.n(aVar, u3.h.h(i5)), serveMethodDisplayModel, composerD, 6);
                j3.a(g3.r(aVar, u3.h.h((float) r5)), composerD, 6);
                Unit unit9 = Unit.INSTANCE;
            }
            composerD.t();
            MyOrderSectionDisplayModel myOrderSectionDisplayModel = (MyOrderSectionDisplayModel) androidx.compose.runtime.d0.a(h0Var.O0(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (myOrderSectionDisplayModel == null) {
                composerD.v(867745862);
            } else {
                composerD.v(867745863);
                C(composerD, 0);
                Object objO13 = composerD.O();
                if (objO13 == aVar3.a()) {
                    objO13 = new Function1() { // from class: pl.y
                        public final Object invoke(Object obj2) {
                            return g0.V((String) obj2);
                        }
                    };
                    composerD.I(objO13);
                }
                Function1 function1 = (Function1) objO13;
                boolean zR9 = composerD.R(h0Var);
                Object objO14 = composerD.O();
                if (zR9 || objO14 == aVar3.a()) {
                    objO14 = new Function1() { // from class: pl.z
                        public final Object invoke(Object obj2) {
                            return g0.W(h0Var, (String) obj2);
                        }
                    };
                    composerD.I(objO14);
                }
                Composer composer5 = composerD;
                t0.j(aVar, myOrderSectionDisplayModel, function1, n0(0L, (Function1) objO14, composerD, 0, 1), composer5, 390, 0);
                composerD = composer5;
                j3.a(g3.r(aVar, u3.h.h((float) 8)), composerD, 6);
                Unit unit10 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            EmptyStatus emptyStatus = (EmptyStatus) androidx.compose.runtime.d0.a(h0Var.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (emptyStatus == null) {
                composerD.v(1523485398);
            } else {
                composerD.v(1523485399);
                boolean zR10 = composerD.R(h0Var);
                Object objO15 = composerD.O();
                if (zR10 || objO15 == aVar3.a()) {
                    objO15 = new Function0() { // from class: pl.a0
                        public final Object invoke() {
                            return g0.X(h0Var);
                        }
                    };
                    composerD.I(objO15);
                }
                ln0.g.f(emptyStatus, null, (Function0) objO15, composerD, 0, 2);
                Unit unit11 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            if (((Boolean) androidx.compose.runtime.d0.a(h0Var.c1(), (CoroutineContext) null, composerD, 0, 1).getValue()).booleanValue()) {
                composerD.v(1648097557);
                Pair pair = (Pair) androidx.compose.runtime.d0.a(h0Var.V0(), (CoroutineContext) null, composerD, 0, 1).getValue();
                if (pair == null) {
                    composerD.v(-448583284);
                } else {
                    composerD.v(-448583283);
                    final String str4 = (String) pair.component1();
                    final RedemptionStatusDisplayModel redemptionStatusDisplayModel2 = (RedemptionStatusDisplayModel) pair.component2();
                    PopUpCardAccessibility popUpCardAccessibility = new PopUpCardAccessibility(bl.a.MY_EXP_IMAGE_QR_CODE_CLOSE_BTN.getValue());
                    s1.b bVarE = s1.v.e(-1830204103, true, new Function2() { // from class: pl.b0
                        public final Object invoke(Object obj2, Object obj3) {
                            return g0.Y(str4, redemptionStatusDisplayModel2, h0Var, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54);
                    boolean zR11 = composerD.R(h0Var);
                    Object objO16 = composerD.O();
                    if (zR11 || objO16 == aVar3.a()) {
                        objO16 = new Function0() { // from class: pl.c0
                            public final Object invoke() {
                                return g0.c0(h0Var);
                            }
                        };
                        composerD.I(objO16);
                    }
                    Function0 function2 = (Function0) objO16;
                    boolean zR12 = composerD.R(h0Var);
                    Object objO17 = composerD.O();
                    if (zR12 || objO17 == aVar3.a()) {
                        objO17 = new Function0() { // from class: pl.d0
                            public final Object invoke() {
                                return g0.d0(h0Var);
                            }
                        };
                        composerD.I(objO17);
                    }
                    Composer composer6 = composerD;
                    PopUpCardKt.PopUpCard(aVar, bVarE, function2, (Function0) objO17, popUpCardAccessibility, composer6, (PopUpCardAccessibility.$stable << 12) | 54, 0);
                    composerD = composer6;
                    Unit unit12 = Unit.INSTANCE;
                }
                composerD.t();
            } else {
                composerD.v(-459607937);
            }
            composerD.t();
            LoadingState loadingState = (LoadingState) androidx.compose.runtime.d0.a(h0Var.getLoadingState(), (CoroutineContext) null, composerD, 0, 1).getValue();
            if (loadingState == null) {
                composerD.v(-446660013);
            } else {
                composerD.v(-446660012);
                ln0.m0.w(loadingState, composerD, LoadingState.$stable);
                Unit unit13 = Unit.INSTANCE;
            }
            composerD.t();
            ln0.i<Unit> routeToLoginEvent = h0Var.getRouteToLoginEvent();
            boolean zR13 = composerD.R(h0Var) | composerD.R(dVar);
            Object objO18 = composerD.O();
            if (zR13 || objO18 == aVar3.a()) {
                objO18 = new Function1() { // from class: pl.e0
                    public final Object invoke(Object obj2) {
                        return g0.e0(h0Var, dVar, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO18);
            }
            ln0.i.e(routeToLoginEvent, (Function1) objO18, composerD, 0, 0);
            Unit unit14 = Unit.INSTANCE;
            boolean zR14 = composerD.R(h0Var) | composerD.R(n0Var);
            Object objO19 = composerD.O();
            if (zR14 || objO19 == aVar3.a()) {
                objO19 = new d(h0Var, n0Var, null);
                composerD.I(objO19);
            }
            k1.q0.g(unit14, (Function2) objO19, composerD, 6);
            boolean zR15 = composerD.R(h0Var) | composerD.R(dVar);
            Object objO20 = composerD.O();
            if (zR15 || objO20 == aVar3.a()) {
                objO20 = new e(h0Var, dVar, null);
                composerD.I(objO20);
            }
            k1.q0.g(unit14, (Function2) objO20, composerD, 6);
            boolean zR16 = composerD.R(h0Var) | composerD.R(dVar);
            Object objO21 = composerD.O();
            if (zR16 || objO21 == aVar3.a()) {
                objO21 = new f(h0Var, dVar, null);
                composerD.I(objO21);
            }
            k1.q0.g(unit14, (Function2) objO21, composerD, 6);
            boolean zR17 = composerD.R(h0Var) | composerD.R(dVar);
            Object objO22 = composerD.O();
            if (zR17 || objO22 == aVar3.a()) {
                objO22 = new a(h0Var, dVar, null);
                composerD.I(objO22);
            }
            k1.q0.g(unit14, (Function2) objO22, composerD, 6);
            boolean zR18 = composerD.R(h0Var) | composerD.R(xVarD);
            Object objO23 = composerD.O();
            if (zR18 || objO23 == aVar3.a()) {
                objO23 = new b(h0Var, xVarD, null);
                composerD.I(objO23);
            }
            k1.q0.g(unit14, (Function2) objO23, composerD, 6);
            boolean zR19 = composerD.R(h0Var) | composerD.R(dVar);
            Object objO24 = composerD.O();
            if (zR19 || objO24 == aVar3.a()) {
                objO24 = new c(h0Var, dVar, null);
                composerD.I(objO24);
            }
            k1.q0.g(unit14, (Function2) objO24, composerD, 6);
            ln0.i<String> routeToMaintenanceEvent = h0Var.getRouteToMaintenanceEvent();
            boolean zR20 = composerD.R(dVar);
            Object objO25 = composerD.O();
            if (zR20 || objO25 == aVar3.a()) {
                objO25 = new Function1() { // from class: pl.f0
                    public final Object invoke(Object obj2) {
                        return g0.I(dVar, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO25);
            }
            C0366w.d(routeToMaintenanceEvent, (Function1) objO25, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.f
                public final Object invoke(Object obj2, Object obj3) {
                    return g0.J(n0Var, str, str2, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(h0 h0Var, boolean z) {
        h0Var.x1(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.m0 G(androidx.lifecycle.e0 e0Var, final androidx.appcompat.app.d dVar, final h0 h0Var, k1.n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0() { // from class: pl.s
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                g0.H(dVar, h0Var, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new g(e0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(androidx.appcompat.app.d dVar, h0 h0Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        int i2 = h.a[aVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            h0Var.v1();
            h0Var.o1();
            return;
        }
        if ((dVar != null ? dVar.getBaseContext() : null) != null) {
            h0Var.r1(true);
            h0Var.p1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.appcompat.app.d dVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit J(androidx.navigation.n0 n0Var, String str, String str2, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        E(n0Var, str, str2, composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_ORDER_STATUS_CONTAINER.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(androidx.navigation.n0 n0Var) {
        if (n0Var instanceof androidx.navigation.v1) {
            NavigationController.popBackStack((androidx.navigation.v1) n0Var);
        } else {
            n0Var.S();
        }
        return Unit.INSTANCE;
    }

    private static final boolean M(k1.o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void N(k1.o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(k1.o1 o1Var) {
        N(o1Var, !M(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(h0 h0Var) {
        h0Var.h1(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(h0 h0Var) {
        h0Var.f1(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(h0 h0Var, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        h0Var.j1((bb.e.c) pair.component1(), (String) pair.component2(), "qr");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(androidx.compose.foundation.layout.e0 e0Var, androidx.appcompat.app.d dVar, h0 h0Var) {
        ApplicationInfo applicationInfo;
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 33) {
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                Integer numValueOf = null;
                intent.putExtra("android.provider.extra.APP_PACKAGE", dVar != null ? dVar.getPackageName() : null);
                intent.putExtra("app_package", dVar != null ? dVar.getPackageName() : null);
                if (dVar != null && (applicationInfo = dVar.getApplicationInfo()) != null) {
                    numValueOf = Integer.valueOf(applicationInfo.uid);
                }
                intent.putExtra("app_uid", numValueOf);
                if (dVar != null) {
                    dVar.startActivity(intent);
                }
                h0Var.w1();
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(h0 h0Var) {
        h0Var.e1();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(h0 h0Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        h0Var.i1(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(h0 h0Var) {
        h0Var.retry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(String str, RedemptionStatusDisplayModel redemptionStatusDisplayModel, final h0 h0Var, Composer composer, int i2) {
        if (composer.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1830204103, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.MyExperienceDetailScreen.<anonymous>.<anonymous> (MyExperienceDetailScreen.kt:277)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            Object objO = composer.O();
            Composer.a aVar3 = Composer.a;
            if (objO == aVar3.a()) {
                objO = new Function1() { // from class: pl.t
                    public final Object invoke(Object obj) {
                        return g0.Z((d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer, 0), (i3) null, u3.w.f(24), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(32), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
            boolean zR = composer.R(h0Var);
            Object objO2 = composer.O();
            if (zR || objO2 == aVar3.a()) {
                objO2 = new Function0() { // from class: pl.u
                    public final Object invoke() {
                        return g0.a0(h0Var);
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            boolean zR2 = composer.R(h0Var);
            Object objO3 = composer.O();
            if (zR2 || objO3 == aVar3.a()) {
                objO3 = new Function1() { // from class: pl.v
                    public final Object invoke(Object obj) {
                        return g0.b0(h0Var, (Pair) obj);
                    }
                };
                composer.I(objO3);
            }
            e2.g(aVar, redemptionStatusDisplayModel, null, function0, (Function1) objO3, composer, 6, 4);
            j3.a(g3.r(aVar, u3.h.h(24)), composer, 6);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_QR_CODE_ORDER_NUMBER.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(h0 h0Var) {
        h0Var.f1(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(h0 h0Var, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        h0Var.j1((bb.e.c) pair.component1(), (String) pair.component2(), "qr_popup");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(h0 h0Var) {
        h0Var.g1();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(h0 h0Var) {
        h0Var.g1();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(h0 h0Var, androidx.appcompat.app.d dVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        h0Var.setLoading();
        if (activityResult.b() != 0) {
            h0Var.onLoginSuccess();
        } else if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void f0(Composer composer, final int i2) {
        Composer composerD = composer.D(-1375030809);
        if (composerD.g(i2 != 0, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1375030809, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.NoteSectionDivider (MyExperienceDetailScreen.kt:422)");
            }
            j3.a(androidx.compose.foundation.h.d(o2.p(g3.i(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(1)), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(j70.c.hyperion_cool_gray_300, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.r
                public final Object invoke(Object obj, Object obj2) {
                    return g0.g0(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(int i2, Composer composer, int i3) {
        f0(composer, k2.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Function0<Unit> j0(final long j2, final Function0<Unit> function0, Composer composer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(function0, "onClick");
        boolean z = true;
        if ((i3 & 1) != 0) {
            j2 = 800;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(406616636, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.debounceClick (MyExperienceDetailScreen.kt:436)");
        }
        Object objO = composer.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
            composer.I(objO);
        }
        final k1.o1 o1Var = (k1.o1) objO;
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.changed(function0)) || (i2 & 48) == 32;
        if ((((i2 & 14) ^ 6) <= 4 || !composer.A(j2)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objO2 = composer.O();
        if (z3 || objO2 == aVar.a()) {
            objO2 = new Function0() { // from class: pl.w
                public final Object invoke() {
                    return g0.m0(o1Var, function0, j2);
                }
            };
            composer.I(objO2);
        }
        Function0<Unit> function1 = (Function0) objO2;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return function1;
    }

    private static final kotlinx.coroutines.f2 k0(k1.o1<kotlinx.coroutines.f2> o1Var) {
        return (kotlinx.coroutines.f2) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(k1.o1<kotlinx.coroutines.f2> o1Var, kotlinx.coroutines.f2 f2Var) {
        o1Var.setValue(f2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(k1.o1 o1Var, Function0 function0, long j2) {
        if (k0(o1Var) == null) {
            l0(o1Var, kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(function0, j2, o1Var, null), 3, (Object) null));
        }
        return Unit.INSTANCE;
    }

    public static final Function1<String, Unit> n0(final long j2, final Function1<? super String, Unit> function1, Composer composer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(function1, "onClick");
        boolean z = true;
        if ((i3 & 1) != 0) {
            j2 = 800;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-781576825, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.debounceClickWithString (MyExperienceDetailScreen.kt:453)");
        }
        Object objO = composer.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
            composer.I(objO);
        }
        final k1.o1 o1Var = (k1.o1) objO;
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.changed(function1)) || (i2 & 48) == 32;
        if ((((i2 & 14) ^ 6) <= 4 || !composer.A(j2)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objO2 = composer.O();
        if (z3 || objO2 == aVar.a()) {
            objO2 = new Function1() { // from class: pl.q
                public final Object invoke(Object obj) {
                    return g0.q0(o1Var, function1, j2, (String) obj);
                }
            };
            composer.I(objO2);
        }
        Function1<String, Unit> function2 = (Function1) objO2;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return function2;
    }

    private static final kotlinx.coroutines.f2 o0(k1.o1<kotlinx.coroutines.f2> o1Var) {
        return (kotlinx.coroutines.f2) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(k1.o1<kotlinx.coroutines.f2> o1Var, kotlinx.coroutines.f2 f2Var) {
        o1Var.setValue(f2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(k1.o1 o1Var, Function1 function1, long j2, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        if (o0(o1Var) == null) {
            p0(o1Var, kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(function1, str, j2, o1Var, null), 3, (Object) null));
        }
        return Unit.INSTANCE;
    }
}
