package ql;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.u1;
import androidx.navigation.m2;
import androidx.navigation.n0;
import androidx.navigation.y1;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.EmptyStatusDisplayModel;
import com.disney.hkdlcore.models.ui.HKDLNavigationBarAccessibility;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.components.HKDLNavigationBarKt;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdluilib.view.column.ItemStatusRowDisplayModel;
import com.disney.hkdluilib.view.column.ItemStatusRowKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import g1.af;
import g3.z2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k1.d3;
import k1.k2;
import k1.m0;
import k1.n3;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import ln0.C0366w;
import ln0.r0;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006%²\u0006\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001e\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\"\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020#8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/navigation/n0;", "navController", "Lql/h0;", "viewModel", C4Constants.LogDomain.DEFAULT, "F", "(Landroidx/navigation/n0;Lql/h0;Landroidx/compose/runtime/Composer;II)V", C4Constants.LogDomain.DEFAULT, "emptyText", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "itemList", "Lkotlin/Function1;", "onClickItem", "v0", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "y0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "emptyViewState", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "loadingState", "nonUsedItemList", "nonUsedItemEmptyText", "usedItemList", "toggleUsedItemListLabel", C4Constants.LogDomain.DEFAULT, "isShowUsedItemList", "isPullToRefreshing", "prePullToRefreshMessage", "postPullToRefreshMessage", "toolbarTitle", "usedSectionTitle", "Lud/j;", "composition", C4Constants.LogDomain.DEFAULT, "progress", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceListingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceListingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingScreenKt\n+ 2 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 13 Uri.kt\nandroidx/core/net/UriKt\n+ 14 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,461:1\n68#2:462\n57#2,10:463\n75#3:473\n75#3:474\n1282#4,6:475\n1282#4,6:518\n1282#4,6:524\n1282#4,6:530\n1282#4,6:536\n1282#4,6:546\n1282#4,6:552\n1282#4,6:558\n1282#4,6:564\n1282#4,6:570\n1282#4,6:576\n1282#4,6:627\n1282#4,6:633\n1282#4,6:643\n1282#4,6:649\n1282#4,6:710\n1282#4,6:716\n1282#4,6:723\n1282#4,6:768\n1282#4,6:778\n1282#4,6:786\n1282#4,6:792\n1282#4,6:799\n1282#4,6:805\n1282#4,6:811\n87#5:481\n84#5,9:482\n94#5:545\n87#5,6:585\n94#5:622\n80#6,6:491\n87#6,3:506\n90#6,2:515\n94#6:544\n80#6,6:591\n87#6,3:606\n90#6,2:615\n94#6:621\n80#6,6:682\n87#6,3:697\n90#6,2:706\n94#6:731\n80#6,6:741\n87#6,3:756\n90#6,2:765\n94#6:776\n391#7,9:497\n400#7:517\n401#7,2:542\n391#7,9:597\n400#7:617\n401#7,2:619\n391#7,9:688\n400#7:708\n401#7,2:729\n391#7,9:747\n400#7:767\n401#7,2:774\n4360#8,6:509\n4360#8,6:609\n4360#8,6:700\n4360#8,6:759\n113#9:582\n113#9:583\n113#9:584\n113#9:618\n113#9:623\n113#9:674\n113#9:675\n113#9:709\n113#9:722\n113#9:784\n113#9:785\n113#9:798\n1563#10:624\n1634#10,2:625\n1636#10:639\n1563#10:640\n1634#10,2:641\n1636#10:655\n85#11:656\n85#11:657\n85#11:658\n85#11:659\n85#11:660\n85#11:661\n85#11:662\n85#11:663\n85#11:664\n85#11:665\n85#11:666\n85#11:667\n85#11:733\n85#11:734\n66#12,5:668\n29#13:673\n29#13:817\n99#14,6:676\n106#14:732\n99#14,6:735\n106#14:777\n*S KotlinDebug\n*F\n+ 1 MyExperienceListingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingScreenKt\n*L\n76#1:462\n76#1:463,10\n78#1:473\n94#1:474\n97#1:475,6\n126#1:518,6\n146#1:524,6\n156#1:530,6\n243#1:536,6\n335#1:546,6\n342#1:552,6\n355#1:558,6\n363#1:564,6\n378#1:570,6\n389#1:576,6\n437#1:627,6\n438#1:633,6\n454#1:643,6\n455#1:649,6\n189#1:710,6\n194#1:716,6\n200#1:723,6\n228#1:768,6\n250#1:778,6\n269#1:786,6\n291#1:792,6\n306#1:799,6\n309#1:805,6\n313#1:811,6\n121#1:481\n121#1:482,9\n121#1:545\n405#1:585,6\n405#1:622\n121#1:491,6\n121#1:506,3\n121#1:515,2\n121#1:544\n405#1:591,6\n405#1:606,3\n405#1:615,2\n405#1:621\n172#1:682,6\n172#1:697,3\n172#1:706,2\n172#1:731\n220#1:741,6\n220#1:756,3\n220#1:765,2\n220#1:776\n121#1:497,9\n121#1:517\n121#1:542,2\n405#1:597,9\n405#1:617\n405#1:619,2\n172#1:688,9\n172#1:708\n172#1:729,2\n220#1:747,9\n220#1:767\n220#1:774,2\n121#1:509,6\n405#1:609,6\n172#1:700,6\n220#1:759,6\n403#1:582\n408#1:583\n409#1:584\n418#1:618\n430#1:623\n169#1:674\n217#1:675\n187#1:709\n197#1:722\n258#1:784\n268#1:785\n304#1:798\n433#1:624\n433#1:625,2\n433#1:639\n450#1:640\n450#1:641,2\n450#1:655\n81#1:656\n82#1:657\n83#1:658\n84#1:659\n85#1:660\n86#1:661\n87#1:662\n88#1:663\n89#1:664\n90#1:665\n91#1:666\n92#1:667\n178#1:733\n181#1:734\n116#1:668,5\n129#1:673\n381#1:817\n172#1:676,6\n172#1:732\n220#1:735,6\n220#1:777\n*E\n"})
public final class f0 {

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreenKt$MyExperienceListingScreen$2$3$1", f = "MyExperienceListingScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ h0 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0 h0Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.k = h0Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.k.onPullToRefresh();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreenKt$MyExperienceListingScreen$4$1", f = "MyExperienceListingScreen.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ h0 k;
        final /* synthetic */ n0 l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @Instrumented
        static final class a<T> implements ln0.j {
            final /* synthetic */ n0 a;

            a(n0 n0Var) {
                this.a = n0Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                NavigationController.navigate$default(this.a, "SCREEN_NAME_DETAIL/" + str, (y1) null, (m2.a) null, 6, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h0 h0Var, n0 n0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = h0Var;
            this.l = n0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> iVarU0 = this.k.u0();
                a aVar = new a(this.l);
                this.j = 1;
                if (iVarU0.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreenKt$MyExperienceListingScreen$5$1", f = "MyExperienceListingScreen.kt", i = {0}, l = {343}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.appcompat.app.d m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nMyExperienceListingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceListingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingScreenKt$MyExperienceListingScreen$5$1$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,461:1\n29#2:462\n*S KotlinDebug\n*F\n+ 1 MyExperienceListingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingScreenKt$MyExperienceListingScreen$5$1$1\n*L\n346#1:462\n*E\n"})
        static final class a<T> implements ln0.j {
            final /* synthetic */ p0 a;
            final /* synthetic */ androidx.appcompat.app.d b;

            a(p0 p0Var, androidx.appcompat.app.d dVar) {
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
        c(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.l, this.m, continuation);
            cVar.k = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<String> iVarV0 = this.l.v0();
                a aVar = new a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarV0.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreenKt$MyExperienceListingScreen$7$1", f = "MyExperienceListingScreen.kt", i = {0}, l = {364}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ h0 l;
        final /* synthetic */ androidx.appcompat.app.d m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        static final class a<T> implements ln0.j {
            final /* synthetic */ p0 a;
            final /* synthetic */ androidx.appcompat.app.d b;

            a(p0 p0Var, androidx.appcompat.app.d dVar) {
                this.a = p0Var;
                this.b = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                Object obj;
                Unit unit2;
                androidx.fragment.app.r rVar = this.b;
                try {
                    Result.Companion companion = Result.Companion;
                    if (rVar != null) {
                        HKDLCoreApiErrorHelper.INSTANCE.showErrorDialog(rVar, ViewKt.localize((Context) rVar, "RUNTIME_EXCEPTION"));
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    obj = Result.constructor-impl(unit2);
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
        d(h0 h0Var, androidx.appcompat.app.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.l = h0Var;
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.l, this.m, continuation);
            dVar.k = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> iVarN0 = this.l.n0();
                a aVar = new a(p0Var, this.m);
                this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = 1;
                if (iVarN0.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ql/f0$e", "Lk1/m0;", C4Constants.LogDomain.DEFAULT, "dispose", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 MyExperienceListingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingScreenKt\n*L\n1#1,69:1\n117#2,2:70\n*E\n"})
    public static final class e implements m0 {
        final /* synthetic */ androidx.lifecycle.e0 a;
        final /* synthetic */ androidx.lifecycle.b0 b;

        public e(androidx.lifecycle.e0 e0Var, androidx.lifecycle.b0 b0Var) {
            this.a = e0Var;
            this.b = b0Var;
        }

        public void dispose() {
            this.a.getLifecycle().d(this.b);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[androidx.lifecycle.u.a.values().length];
            try {
                iArr[androidx.lifecycle.u.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.u.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        y0(list, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0359  */
    /* JADX WARN: Code duplicated, block: B:104:0x0363  */
    /* JADX WARN: Code duplicated, block: B:109:0x038c  */
    /* JADX WARN: Code duplicated, block: B:114:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:119:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:129:0x041d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0440  */
    /* JADX WARN: Code duplicated, block: B:137:0x0453  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x021a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0278  */
    /* JADX WARN: Code duplicated, block: B:82:0x0284  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0330  */
    public static final void F(n0 n0Var, h0 h0Var, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        h0 h0Var2;
        final n0 n0Var2;
        final h0 h0Var3;
        final h0 h0Var4;
        Object objP;
        final androidx.appcompat.app.d dVar;
        final n3 n3VarA;
        final n3 n3VarA2;
        final n3 n3VarA3;
        final n3 n3VarA4;
        final n3 n3VarA5;
        final n3 n3VarA6;
        final androidx.lifecycle.e0 e0Var;
        boolean zR;
        Object objO;
        final h0 h0Var5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final androidx.compose.foundation.layout.f0 f0Var;
        boolean zR2;
        Object objO2;
        final androidx.appcompat.app.d dVar2;
        EmptyStatus emptyStatusG;
        boolean zR3;
        Object objO3;
        Composer composer2;
        boolean zR4;
        Object objO4;
        boolean zChanged;
        final h0 h0Var6;
        Object obj;
        LoadingState loadingStateH;
        boolean zR5;
        Object objO5;
        boolean zR6;
        Object objO6;
        boolean zR7;
        Object objO7;
        boolean zR8;
        Object objO8;
        boolean zR9;
        Object objO9;
        boolean zR10;
        Object objO10;
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        Composer composerD = composer.D(-587471218);
        if ((i & 6) == 0) {
            i3 = i | (composerD.R(n0Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                h0Var2 = h0Var;
                int i4 = composerD.R(h0Var2) ? 32 : 16;
                i3 |= i4;
            } else {
                h0Var2 = h0Var;
            }
            i3 |= i4;
        } else {
            h0Var2 = h0Var;
        }
        int i5 = i3;
        if (composerD.g((i5 & 19) != 18, i5 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if ((i2 & 2) != 0) {
                    u1.c cVarA = h0.INSTANCE.a();
                    androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    h0Var4 = (h0) u5.d.c(Reflection.getOrCreateKotlinClass(h0.class), sVarC, (String) null, cVarA, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
                    i5 &= -113;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-587471218, i5, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen (MyExperienceListingScreen.kt:76)");
                }
                objP = composerD.p(AndroidCompositionLocals_androidKt.g());
                if (objP instanceof androidx.appcompat.app.d) {
                    dVar = (androidx.appcompat.app.d) objP;
                } else {
                    dVar = null;
                }
                n3 n3VarA7 = androidx.compose.runtime.d0.a(h0Var4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA8 = androidx.compose.runtime.d0.a(h0Var4.getLoadingState(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA = androidx.compose.runtime.d0.a(h0Var4.q0(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA2 = androidx.compose.runtime.d0.a(h0Var4.r0(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA3 = androidx.compose.runtime.d0.a(h0Var4.x0(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA4 = androidx.compose.runtime.d0.a(h0Var4.w0(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA5 = androidx.compose.runtime.d0.a(h0Var4.A0(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA9 = androidx.compose.runtime.d0.a(h0Var4.z0(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA10 = androidx.compose.runtime.d0.a(h0Var4.t0(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA11 = androidx.compose.runtime.d0.a(h0Var4.s0(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarA12 = androidx.compose.runtime.d0.a(h0Var4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1);
                n3VarA6 = androidx.compose.runtime.d0.a(h0Var4.y0(), (CoroutineContext) null, composerD, 0, 1);
                e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                zR = composerD.R(h0Var4) | composerD.R(e0Var);
                objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ql.a
                        public final Object invoke(Object obj2) {
                            return f0.K(e0Var, h0Var4, (k1.n0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                q0.c(e0Var, (Function1) objO, composerD, 0);
                Modifier.a aVar = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(aVar, i0.b.j(), (x1) null, 2, (Object) null);
                h0Var5 = h0Var4;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                f0Var = androidx.compose.foundation.layout.f0.a;
                Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                String strI = I(n3VarA12);
                zR2 = composerD.R(dVar);
                objO2 = composerD.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ql.l
                        public final Object invoke() {
                            return f0.M(f0Var, dVar);
                        }
                    };
                    composerD.I(objO2);
                }
                dVar2 = dVar;
                HKDLNavigationBarKt.HKDLNavigationBar(modifierH, strI, null, null, null, (Function0) objO2, null, null, null, new HKDLNavigationBarAccessibility(null, bl.a.GENERAL_CON_HEADER_LBL_TITLE.getValue(), bl.a.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composerD, (HKDLNavigationBarAccessibility.$stable << 27) | 6, 476);
                emptyStatusG = G(n3VarA7);
                if (emptyStatusG == null) {
                    composerD.v(704334971);
                    composerD.t();
                    composer2 = composerD;
                } else {
                    composerD.v(704334972);
                    EmptyStatusDisplayModel displayModel = emptyStatusG.getDisplayModel();
                    zR3 = composerD.R(h0Var5);
                    objO3 = composerD.O();
                    if (zR3 || objO3 == Composer.a.a()) {
                        objO3 = new Function0() { // from class: ql.w
                            public final Object invoke() {
                                return f0.N(h0Var5);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    ln0.g.f(emptyStatusG, displayModel, (Function0) objO3, composer2, EmptyStatusDisplayModel.$stable << 3, 0);
                    Unit unit = Unit.INSTANCE;
                    composer2.t();
                }
                Modifier modifierF = g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                boolean zS0 = s0(n3VarA9);
                zR4 = composer2.R(h0Var5);
                objO4 = composer2.O();
                if (zR4 || objO4 == Composer.a.a()) {
                    objO4 = new a(h0Var5, null);
                    composer2.I(objO4);
                }
                Function1 function1 = (Function1) objO4;
                s1.b bVarE = s1.v.e(264845370, true, new Function2() { // from class: ql.y
                    public final Object invoke(Object obj2, Object obj3) {
                        return f0.O(n3VarA9, n3VarA10, n3VarA11, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54);
                zChanged = composer2.changed(n3VarA) | composer2.changed(n3VarA2) | composer2.R(h0Var5) | composer2.changed(n3VarA3) | composer2.changed(n3VarA5) | composer2.changed(n3VarA6) | composer2.changed(n3VarA4);
                Object objO11 = composer2.O();
                if (!zChanged || objO11 == Composer.a.a()) {
                    h0Var6 = h0Var5;
                    obj = new Function1() { // from class: ql.z
                        public final Object invoke(Object obj2) {
                            return f0.Y(n3VarA, h0Var6, n3VarA2, n3VarA3, n3VarA5, n3VarA6, n3VarA4, (LazyListScope) obj2);
                        }
                    };
                    composer2.I(obj);
                } else {
                    h0Var6 = h0Var5;
                    obj = objO11;
                }
                Function1 function2 = (Function1) obj;
                h0Var3 = h0Var6;
                composerD = composer2;
                r0.e(modifierF, zS0, function1, bVarE, function2, composerD, 3078, 0);
                composerD.l();
                loadingStateH = H(n3VarA8);
                if (loadingStateH == null) {
                    composerD.v(648264927);
                } else {
                    composerD.v(648264928);
                    ln0.m0.w(loadingStateH, composerD, LoadingState.$stable);
                    Unit unit2 = Unit.INSTANCE;
                }
                composerD.t();
                Unit unit3 = Unit.INSTANCE;
                n0Var2 = n0Var;
                zR5 = composerD.R(h0Var3) | composerD.R(n0Var2);
                objO5 = composerD.O();
                if (zR5 || objO5 == Composer.a.a()) {
                    objO5 = new b(h0Var3, n0Var2, null);
                    composerD.I(objO5);
                }
                q0.g(unit3, (Function2) objO5, composerD, 6);
                zR6 = composerD.R(h0Var3) | composerD.R(dVar2);
                objO6 = composerD.O();
                if (zR6 || objO6 == Composer.a.a()) {
                    objO6 = new c(h0Var3, dVar2, null);
                    composerD.I(objO6);
                }
                q0.g(unit3, (Function2) objO6, composerD, 6);
                ln0.i<Unit> routeToLoginEvent = h0Var3.getRouteToLoginEvent();
                zR7 = composerD.R(dVar2) | composerD.R(h0Var3);
                objO7 = composerD.O();
                if (zR7 || objO7 == Composer.a.a()) {
                    objO7 = new Function1() { // from class: ql.a0
                        public final Object invoke(Object obj2) {
                            return f0.j0(dVar2, h0Var3, (ActivityResult) obj2);
                        }
                    };
                    composerD.I(objO7);
                }
                ln0.i.e(routeToLoginEvent, (Function1) objO7, composerD, 0, 0);
                zR8 = composerD.R(h0Var3) | composerD.R(dVar2);
                objO8 = composerD.O();
                if (zR8 || objO8 == Composer.a.a()) {
                    objO8 = new d(h0Var3, dVar2, null);
                    composerD.I(objO8);
                }
                q0.g(unit3, (Function2) objO8, composerD, 6);
                zR9 = composerD.R(dVar2);
                objO9 = composerD.O();
                if (zR9 || objO9 == Composer.a.a()) {
                    objO9 = new Function0() { // from class: ql.b0
                        public final Object invoke() {
                            return f0.k0(dVar2);
                        }
                    };
                    composerD.I(objO9);
                }
                d.m.g(false, (Function0) objO9, composerD, 0, 1);
                ln0.i<String> routeToMaintenanceEvent = h0Var3.getRouteToMaintenanceEvent();
                zR10 = composerD.R(dVar2);
                objO10 = composerD.O();
                if (zR10 || objO10 == Composer.a.a()) {
                    objO10 = new Function1() { // from class: ql.c0
                        public final Object invoke(Object obj2) {
                            return f0.m0(dVar2, (ActivityResult) obj2);
                        }
                    };
                    composerD.I(objO10);
                }
                C0366w.d(routeToMaintenanceEvent, (Function1) objO10, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i5 &= -113;
                }
            }
            h0Var4 = h0Var2;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-587471218, i5, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen (MyExperienceListingScreen.kt:76)");
            }
            objP = composerD.p(AndroidCompositionLocals_androidKt.g());
            if (objP instanceof androidx.appcompat.app.d) {
                dVar = (androidx.appcompat.app.d) objP;
            } else {
                dVar = null;
            }
            n3 n3VarA13 = androidx.compose.runtime.d0.a(h0Var4.getEmptyViewState(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA14 = androidx.compose.runtime.d0.a(h0Var4.getLoadingState(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA = androidx.compose.runtime.d0.a(h0Var4.q0(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA2 = androidx.compose.runtime.d0.a(h0Var4.r0(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA3 = androidx.compose.runtime.d0.a(h0Var4.x0(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA4 = androidx.compose.runtime.d0.a(h0Var4.w0(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA5 = androidx.compose.runtime.d0.a(h0Var4.A0(), (CoroutineContext) null, composerD, 0, 1);
            final n3 n3VarA15 = androidx.compose.runtime.d0.a(h0Var4.z0(), (CoroutineContext) null, composerD, 0, 1);
            final n3 n3VarA16 = androidx.compose.runtime.d0.a(h0Var4.t0(), (CoroutineContext) null, composerD, 0, 1);
            final n3 n3VarA17 = androidx.compose.runtime.d0.a(h0Var4.s0(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarA18 = androidx.compose.runtime.d0.a(h0Var4.getToolbarTitle(), (CoroutineContext) null, composerD, 0, 1);
            n3VarA6 = androidx.compose.runtime.d0.a(h0Var4.y0(), (CoroutineContext) null, composerD, 0, 1);
            e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
            zR = composerD.R(h0Var4) | composerD.R(e0Var);
            objO = composerD.O();
            if (zR) {
                objO = new Function1() { // from class: ql.a
                    public final Object invoke(Object obj2) {
                        return f0.K(e0Var, h0Var4, (k1.n0) obj2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: ql.a
                    public final Object invoke(Object obj2) {
                        return f0.K(e0Var, h0Var4, (k1.n0) obj2);
                    }
                };
                composerD.I(objO);
            }
            q0.c(e0Var, (Function1) objO, composerD, 0);
            Modifier.a aVar3 = Modifier.a;
            Modifier modifierD2 = androidx.compose.foundation.h.d(aVar3, i0.b.j(), (x1) null, 2, (Object) null);
            h0Var5 = h0Var4;
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD2);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA2, aVar4.e());
            q3.b(composerA, c0VarI2, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar4.f());
            f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierH2 = g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            String strI2 = I(n3VarA18);
            zR2 = composerD.R(dVar);
            objO2 = composerD.O();
            if (zR2) {
                objO2 = new Function0() { // from class: ql.l
                    public final Object invoke() {
                        return f0.M(f0Var, dVar);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: ql.l
                    public final Object invoke() {
                        return f0.M(f0Var, dVar);
                    }
                };
                composerD.I(objO2);
            }
            dVar2 = dVar;
            HKDLNavigationBarKt.HKDLNavigationBar(modifierH2, strI2, null, null, null, (Function0) objO2, null, null, null, new HKDLNavigationBarAccessibility(null, bl.a.GENERAL_CON_HEADER_LBL_TITLE.getValue(), bl.a.GENERAL_CON_HEADER_BTN_BACK.getValue(), null, 9, null), composerD, (HKDLNavigationBarAccessibility.$stable << 27) | 6, 476);
            emptyStatusG = G(n3VarA13);
            if (emptyStatusG == null) {
                composerD.v(704334971);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(704334972);
                EmptyStatusDisplayModel displayModel2 = emptyStatusG.getDisplayModel();
                zR3 = composerD.R(h0Var5);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new Function0() { // from class: ql.w
                        public final Object invoke() {
                            return f0.N(h0Var5);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: ql.w
                        public final Object invoke() {
                            return f0.N(h0Var5);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                ln0.g.f(emptyStatusG, displayModel2, (Function0) objO3, composer2, EmptyStatusDisplayModel.$stable << 3, 0);
                Unit unit4 = Unit.INSTANCE;
                composer2.t();
            }
            Modifier modifierF2 = g3.f(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            boolean zS1 = s0(n3VarA15);
            zR4 = composer2.R(h0Var5);
            objO4 = composer2.O();
            if (zR4) {
                objO4 = new a(h0Var5, null);
                composer2.I(objO4);
            } else {
                objO4 = new a(h0Var5, null);
                composer2.I(objO4);
            }
            Function1 function3 = (Function1) objO4;
            s1.b bVarE2 = s1.v.e(264845370, true, new Function2() { // from class: ql.y
                public final Object invoke(Object obj2, Object obj3) {
                    return f0.O(n3VarA15, n3VarA16, n3VarA17, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54);
            zChanged = composer2.changed(n3VarA) | composer2.changed(n3VarA2) | composer2.R(h0Var5) | composer2.changed(n3VarA3) | composer2.changed(n3VarA5) | composer2.changed(n3VarA6) | composer2.changed(n3VarA4);
            Object objO12 = composer2.O();
            if (zChanged) {
                h0Var6 = h0Var5;
                obj = new Function1() { // from class: ql.z
                    public final Object invoke(Object obj2) {
                        return f0.Y(n3VarA, h0Var6, n3VarA2, n3VarA3, n3VarA5, n3VarA6, n3VarA4, (LazyListScope) obj2);
                    }
                };
                composer2.I(obj);
            } else {
                h0Var6 = h0Var5;
                obj = new Function1() { // from class: ql.z
                    public final Object invoke(Object obj2) {
                        return f0.Y(n3VarA, h0Var6, n3VarA2, n3VarA3, n3VarA5, n3VarA6, n3VarA4, (LazyListScope) obj2);
                    }
                };
                composer2.I(obj);
            }
            Function1 function4 = (Function1) obj;
            h0Var3 = h0Var6;
            composerD = composer2;
            r0.e(modifierF2, zS1, function3, bVarE2, function4, composerD, 3078, 0);
            composerD.l();
            loadingStateH = H(n3VarA14);
            if (loadingStateH == null) {
                composerD.v(648264927);
            } else {
                composerD.v(648264928);
                ln0.m0.w(loadingStateH, composerD, LoadingState.$stable);
                Unit unit5 = Unit.INSTANCE;
            }
            composerD.t();
            Unit unit6 = Unit.INSTANCE;
            n0Var2 = n0Var;
            zR5 = composerD.R(h0Var3) | composerD.R(n0Var2);
            objO5 = composerD.O();
            if (zR5) {
                objO5 = new b(h0Var3, n0Var2, null);
                composerD.I(objO5);
            } else {
                objO5 = new b(h0Var3, n0Var2, null);
                composerD.I(objO5);
            }
            q0.g(unit6, (Function2) objO5, composerD, 6);
            zR6 = composerD.R(h0Var3) | composerD.R(dVar2);
            objO6 = composerD.O();
            if (zR6) {
                objO6 = new c(h0Var3, dVar2, null);
                composerD.I(objO6);
            } else {
                objO6 = new c(h0Var3, dVar2, null);
                composerD.I(objO6);
            }
            q0.g(unit6, (Function2) objO6, composerD, 6);
            ln0.i<Unit> routeToLoginEvent2 = h0Var3.getRouteToLoginEvent();
            zR7 = composerD.R(dVar2) | composerD.R(h0Var3);
            objO7 = composerD.O();
            if (zR7) {
                objO7 = new Function1() { // from class: ql.a0
                    public final Object invoke(Object obj2) {
                        return f0.j0(dVar2, h0Var3, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO7);
            } else {
                objO7 = new Function1() { // from class: ql.a0
                    public final Object invoke(Object obj2) {
                        return f0.j0(dVar2, h0Var3, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO7);
            }
            ln0.i.e(routeToLoginEvent2, (Function1) objO7, composerD, 0, 0);
            zR8 = composerD.R(h0Var3) | composerD.R(dVar2);
            objO8 = composerD.O();
            if (zR8) {
                objO8 = new d(h0Var3, dVar2, null);
                composerD.I(objO8);
            } else {
                objO8 = new d(h0Var3, dVar2, null);
                composerD.I(objO8);
            }
            q0.g(unit6, (Function2) objO8, composerD, 6);
            zR9 = composerD.R(dVar2);
            objO9 = composerD.O();
            if (zR9) {
                objO9 = new Function0() { // from class: ql.b0
                    public final Object invoke() {
                        return f0.k0(dVar2);
                    }
                };
                composerD.I(objO9);
            } else {
                objO9 = new Function0() { // from class: ql.b0
                    public final Object invoke() {
                        return f0.k0(dVar2);
                    }
                };
                composerD.I(objO9);
            }
            d.m.g(false, (Function0) objO9, composerD, 0, 1);
            ln0.i<String> routeToMaintenanceEvent2 = h0Var3.getRouteToMaintenanceEvent();
            zR10 = composerD.R(dVar2);
            objO10 = composerD.O();
            if (zR10) {
                objO10 = new Function1() { // from class: ql.c0
                    public final Object invoke(Object obj2) {
                        return f0.m0(dVar2, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO10);
            } else {
                objO10 = new Function1() { // from class: ql.c0
                    public final Object invoke(Object obj2) {
                        return f0.m0(dVar2, (ActivityResult) obj2);
                    }
                };
                composerD.I(objO10);
            }
            C0366w.d(routeToMaintenanceEvent2, (Function1) objO10, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            n0Var2 = n0Var;
            composerD.r();
            h0Var3 = h0Var2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ql.d0
                public final Object invoke(Object obj2, Object obj3) {
                    return f0.n0(n0Var2, h0Var3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final EmptyStatus G(n3<? extends EmptyStatus> n3Var) {
        return (EmptyStatus) n3Var.getValue();
    }

    private static final LoadingState H(n3<? extends LoadingState> n3Var) {
        return (LoadingState) n3Var.getValue();
    }

    private static final String I(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final String J(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 K(androidx.lifecycle.e0 e0Var, final h0 h0Var, k1.n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0() { // from class: ql.g
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                f0.L(h0Var, e0Var2, aVar);
            }
        };
        e0Var.getLifecycle().a(b0Var);
        return new e(e0Var, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(h0 h0Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        int i = f.a[aVar.ordinal()];
        if (i == 1) {
            h0Var.F0();
        } else {
            if (i != 2) {
                return;
            }
            h0Var.G0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(androidx.compose.foundation.layout.e0 e0Var, androidx.appcompat.app.d dVar) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(CoreConstant.HOME));
            if (dVar != null) {
                dVar.startActivity(intent);
            }
            if (dVar != null) {
                dVar.finish();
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
            th2.getLocalizedMessage();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(h0 h0Var) {
        h0Var.retry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(n3 n3Var, final n3 n3Var2, final n3 n3Var3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(264845370, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:159)");
            }
            ln0.j.c(androidx.compose.foundation.h.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), b3.a.a(zk.a.a, composer, 0), (x1) null, 2, (Object) null), s0(n3Var), 0, 0, s1.v.e(-591548005, true, new Function2() { // from class: ql.e0
                public final Object invoke(Object obj, Object obj2) {
                    return f0.P(n3Var2, n3Var3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24576, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(final n3 n3Var, final n3 n3Var2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-591548005, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:165)");
            }
            Modifier.a aVar = Modifier.a;
            float f2 = 8;
            Modifier modifierN = o2.n(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f2));
            String strT0 = t0(n3Var);
            ln0.j.c(modifierN, strT0 != null && strT0.length() > 0, 0, 0, s1.v.e(1930073084, true, new Function2() { // from class: ql.j
                public final Object invoke(Object obj, Object obj2) {
                    return f0.Q(n3Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24582, 12);
            Modifier modifierN2 = o2.n(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f2));
            String strU0 = u0(n3Var2);
            ln0.j.c(modifierN2, strU0 != null && strU0.length() > 0, 0, 0, s1.v.e(-532691533, true, new Function2() { // from class: ql.k
                public final Object invoke(Object obj, Object obj2) {
                    return f0.W(n3Var2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24582, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(n3 n3Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1930073084, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:171)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.e(), y1.e.a.i(), composer, 54);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            yd.k kVarR = yd.q.r(yd.m.e.a(yd.m.e.b(zk.f.b)), (String) null, (String) null, (String) null, (String) null, (Function3) null, composer, 0, 62);
            final yd.h hVarC = yd.a.c(R(kVarR), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composer, 1572864, 958);
            Modifier modifierB = androidx.compose.foundation.layout.j.b(g3.r(aVar, u3.h.h(16)), 1.0f, false, 2, (Object) null);
            Object objO = composer.O();
            Composer.a aVar3 = Composer.a;
            if (objO == aVar3.a()) {
                objO = new Function1() { // from class: ql.q
                    public final Object invoke(Object obj) {
                        return f0.T((d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierB, false, (Function1) objO, 1, (Object) null);
            ud.j jVarR = R(kVarR);
            boolean zChanged = composer.changed(hVarC);
            Object objO2 = composer.O();
            if (zChanged || objO2 == aVar3.a()) {
                objO2 = new Function0() { // from class: ql.r
                    public final Object invoke() {
                        return Float.valueOf(f0.U(hVarC));
                    }
                };
                composer.I(objO2);
            }
            yd.e.a(jVarR, (Function0) objO2, modifierF, false, false, false, false, (ud.m0) null, false, (yd.n) null, (y1.e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer, 0, 0, 131064);
            j3.a(g3.r(aVar, u3.h.h(4)), composer, 6);
            Object objO3 = composer.O();
            if (objO3 == aVar3.a()) {
                objO3 = new Function1() { // from class: ql.s
                    public final Object invoke(Object obj) {
                        return f0.V((d3.f0) obj);
                    }
                };
                composer.I(objO3);
            }
            af.g(String.valueOf(t0(n3Var)), d3.u.f(aVar, false, (Function1) objO3, 1, (Object) null), b3.a.a(j70.c.black, composer, 0), (i3) null, u3.w.f(10), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 259880);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    private static final ud.j R(yd.k kVar) {
        return (ud.j) kVar.getValue();
    }

    private static final float S(yd.h hVar) {
        return ((Number) hVar.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_ICON_LISTING_ITEM_PULL_TO_REFRESH_LOADING.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float U(yd.h hVar) {
        return S(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_LISTING_ITEM_PULL_TO_REFRESH_LOADING.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(n3 n3Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-532691533, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:219)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.e(), y1.e.a.i(), composer, 54);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: ql.p
                    public final Object invoke(Object obj) {
                        return f0.X((d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(String.valueOf(u0(n3Var)), d3.u.f(aVar, false, (Function1) objO, 1, (Object) null), b3.a.a(j70.c.black, composer, 0), (i3) null, u3.w.f(10), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 259880);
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
    public static final Unit X(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_LISTING_ITEM_PULL_TO_REFRESH_DATE_TIME.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(final n3 n3Var, final h0 h0Var, final n3 n3Var2, final n3 n3Var3, final n3 n3Var4, final n3 n3Var5, final n3 n3Var6, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$PullToRefreshContainer");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(763501392, true, new Function3() { // from class: ql.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.Z(n3Var, h0Var, n3Var2, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-1828527673, true, new Function3() { // from class: ql.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.b0(n3Var3, n3Var4, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-1562113956, true, new Function4() { // from class: ql.d
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return f0.c0(n3Var3, n3Var4, n3Var5, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-1251331960, true, new Function3() { // from class: ql.e
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.e0(n3Var3, h0Var, n3Var4, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-674136247, true, new Function3() { // from class: ql.f
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.g0(n3Var6, h0Var, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(n3 n3Var, final h0 h0Var, n3 n3Var2, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(763501392, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:245)");
            }
            List<ItemStatusRowDisplayModel> listL0 = l0(n3Var);
            if (listL0 == null) {
                composer.v(-676783485);
                composer.t();
            } else {
                composer.v(-676783484);
                String strO0 = o0(n3Var2);
                boolean zR = composer.R(h0Var);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ql.n
                        public final Object invoke(Object obj) {
                            return f0.a0(h0Var, (String) obj);
                        }
                    };
                    composer.I(objO);
                }
                v0(strO0, listL0, (Function1) objO, composer, 0, 0);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(h0 h0Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        h0Var.B0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(n3 n3Var, n3 n3Var2, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1828527673, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:256)");
            }
            List<ItemStatusRowDisplayModel> listP0 = p0(n3Var);
            if (listP0 != null && (!listP0.isEmpty()) && r0(n3Var2)) {
                composer.v(-597605520);
                j3.a(g3.r(Modifier.a, u3.h.h(2)), composer, 6);
            } else {
                composer.v(-609315429);
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(n3 n3Var, n3 n3Var2, n3 n3Var3, h0.h hVar, int i, Composer composer, int i2) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (composer2.g((i2 & 129) != 128, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1562113956, i2, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:262)");
            }
            List<ItemStatusRowDisplayModel> listP0 = p0(n3Var);
            if (listP0 != null && (!listP0.isEmpty()) && r0(n3Var2)) {
                composer2.v(-966068310);
                float f2 = 16;
                Modifier modifierQ = o2.q(androidx.compose.foundation.h.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), i0.b.j(), (x1) null, 2, (Object) null), u3.h.h(f2), u3.h.h(24), u3.h.h(f2), u3.h.h(0));
                Object objO = composer2.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ql.o
                        public final Object invoke(Object obj) {
                            return f0.d0((d3.f0) obj);
                        }
                    };
                    composer2.I(objO);
                }
                af.g(J(n3Var3), d3.u.f(modifierQ, false, (Function1) objO, 1, (Object) null), b3.a.a(R.color.hyperion_slate_900, composer2, 0), (i3) null, u3.w.f(24), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.f()), u3.w.f(32), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                composer2 = composer;
            } else {
                composer2.v(-978082298);
            }
            composer2.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        bl.a aVar = bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_USED;
        String lowerCase = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        d3.d0.d0(f0Var, kl.a.b(aVar, null, lowerCase, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(n3 n3Var, final h0 h0Var, n3 n3Var2, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1251331960, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:286)");
            }
            List<ItemStatusRowDisplayModel> listP0 = p0(n3Var);
            if (listP0 == null) {
                composer.v(1885753840);
            } else {
                composer.v(1885753841);
                if (r0(n3Var2)) {
                    composer.v(-236287858);
                    boolean zR = composer.R(h0Var);
                    Object objO = composer.O();
                    if (zR || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ql.m
                            public final Object invoke(Object obj) {
                                return f0.f0(h0Var, (String) obj);
                            }
                        };
                        composer.I(objO);
                    }
                    y0(listP0, (Function1) objO, composer, 0, 0);
                } else {
                    composer.v(-249529973);
                }
                composer.t();
            }
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(h0 h0Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        h0Var.B0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(n3 n3Var, final h0 h0Var, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-674136247, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceListingScreen.kt:298)");
            }
            String strQ0 = q0(n3Var);
            if (strQ0 == null) {
                composer.v(74234782);
                composer.t();
            } else {
                composer.v(74234783);
                Modifier modifierO = o2.o(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(16), u3.h.h(12));
                Object objO = composer.O();
                Composer.a aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composer.I(objO);
                }
                e0.m mVar = (e0.m) objO;
                boolean zR = composer.R(h0Var);
                Object objO2 = composer.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: ql.h
                        public final Object invoke() {
                            return f0.h0(h0Var);
                        }
                    };
                    composer.I(objO2);
                }
                Modifier modifierF = androidx.compose.foundation.z.f(modifierO, mVar, (e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
                Object objO3 = composer.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: ql.i
                        public final Object invoke(Object obj) {
                            return f0.i0((d3.f0) obj);
                        }
                    };
                    composer.I(objO3);
                }
                af.g(strQ0, d3.u.f(modifierF, false, (Function1) objO3, 1, (Object) null), b3.a.a(R.color.hyperion_blue_700, composer, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(h0 h0Var) {
        h0Var.C0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        bl.a aVar = bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_SHOW_HIDE;
        String lowerCase = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        d3.d0.d0(f0Var, kl.a.b(aVar, null, lowerCase, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(androidx.appcompat.app.d dVar, h0 h0Var, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() != 0) {
            h0Var.onLoginSuccess();
        } else if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(androidx.appcompat.app.d dVar) {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(CoreConstant.HOME));
            if (dVar != null) {
                dVar.startActivity(intent);
            }
            if (dVar != null) {
                dVar.finish();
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
            th2.getLocalizedMessage();
        }
        return Unit.INSTANCE;
    }

    private static final List<ItemStatusRowDisplayModel> l0(n3<? extends List<ItemStatusRowDisplayModel>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(androidx.appcompat.app.d dVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (dVar != null) {
            dVar.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n0(n0 n0Var, h0 h0Var, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        F(n0Var, h0Var, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final String o0(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final List<ItemStatusRowDisplayModel> p0(n3<? extends List<ItemStatusRowDisplayModel>> n3Var) {
        return (List) n3Var.getValue();
    }

    private static final String q0(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final boolean r0(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final boolean s0(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final String t0(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    private static final String u0(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0213  */
    /* JADX WARN: Code duplicated, block: B:61:0x0227  */
    /* JADX WARN: Code duplicated, block: B:64:0x0238  */
    /* JADX WARN: Code duplicated, block: B:65:0x023a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0250  */
    /* JADX WARN: Code duplicated, block: B:76:0x0284  */
    /* JADX WARN: Code duplicated, block: B:78:0x028a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0295  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void v0(final String str, final List<ItemStatusRowDisplayModel> list, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function2;
        boolean z;
        Composer composer2;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        int i3;
        Function1<? super String, Unit> function4;
        boolean z2;
        ArrayList arrayList;
        Object objO;
        Composer.a aVar;
        int i4;
        boolean z3;
        boolean zR;
        Object objO2;
        final Function1<? super String, Unit> function5;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(str, "emptyText");
        Intrinsics.checkNotNullParameter(list, "itemList");
        Composer composerD = composer.D(-123795770);
        int i5 = (i & 6) == 0 ? (composerD.changed(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= composerD.R(list) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                i5 |= composerD.R(function2) ? 256 : 128;
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i5 & 1)) {
                if (i6 != 0) {
                    function2 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-123795770, i5, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.NonUsedSection (MyExperienceListingScreen.kt:398)");
                }
                if (list.isEmpty()) {
                    composerD.v(1377319798);
                    Modifier.a aVar2 = Modifier.a;
                    j3.a(g3.i(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(8)), composerD, 6);
                    Modifier modifierD = androidx.compose.foundation.h.d(o2.p(g3.i(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(240)), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(j70.c.hyperion_cool_gray_000, composerD, 0), (x1) null, 2, (Object) null);
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                    w2.g.a aVar3 = w2.g.y0;
                    function0A = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar3.e());
                    q3.b(composerA, c0VarI, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar3.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    i3 = i5;
                    function4 = function2;
                    af.g(str, o2.p(g3.h(aVar2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(24), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(R.color.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composerD, (i5 & 14) | 1597488, 48, 258856);
                    composer2 = composerD;
                    composer2.l();
                    composer2.t();
                    z2 = true;
                } else {
                    composer2 = composerD;
                    i3 = i5;
                    function4 = function2;
                    composer2.v(1378318587);
                    z2 = true;
                    j3.a(g3.i(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(2)), composer2, 6);
                    composer2.t();
                }
                List<ItemStatusRowDisplayModel> list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (final ItemStatusRowDisplayModel itemStatusRowDisplayModel : list2) {
                    Modifier.a aVar4 = Modifier.a;
                    objO = composer2.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = e0.l.a();
                        composer2.I(objO);
                    }
                    e0.m mVar = (e0.m) objO;
                    i4 = i3;
                    if ((i4 & 896) == 256) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    zR = composer2.R(itemStatusRowDisplayModel) | z3;
                    objO2 = composer2.O();
                    if (!zR || objO2 == aVar.a()) {
                        function5 = function4;
                        objO2 = new Function0() { // from class: ql.t
                            public final Object invoke() {
                                return f0.w0(function5, itemStatusRowDisplayModel);
                            }
                        };
                        composer2.I(objO2);
                    } else {
                        function5 = function4;
                    }
                    ItemStatusRowKt.ItemStatusRow(androidx.compose.foundation.z.f(aVar4, mVar, (e1) null, false, (String) null, (d3.j) null, (Function0) objO2, 28, (Object) null), itemStatusRowDisplayModel, composer2, ItemStatusRowDisplayModel.$stable << 3, 0);
                    arrayList.add(Unit.INSTANCE);
                    i3 = i4;
                    function4 = function5;
                }
                Function1<? super String, Unit> function6 = function4;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function3 = function6;
            } else {
                composer2 = composerD;
                composer2.r();
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ql.u
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.x0(str, list, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        function2 = function1;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i5 & 1)) {
            if (i6 != 0) {
                function2 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-123795770, i5, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.NonUsedSection (MyExperienceListingScreen.kt:398)");
            }
            if (list.isEmpty()) {
                composerD.v(1377319798);
                Modifier.a aVar5 = Modifier.a;
                j3.a(g3.i(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(8)), composerD, 6);
                Modifier modifierD2 = androidx.compose.foundation.h.d(o2.p(g3.i(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(240)), u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(j70.c.hyperion_cool_gray_000, composerD, 0), (x1) null, 2, (Object) null);
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.e(), y1.e.a.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD2);
                w2.g.a aVar6 = w2.g.y0;
                function0A = aVar6.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar6.e());
                q3.b(composerA, c0VarI2, aVar6.g());
                function2B = aVar6.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar6.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                i3 = i5;
                function4 = function2;
                af.g(str, o2.p(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(24), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(R.color.hyperion_cool_gray_700, composerD, 0), (i3) null, u3.w.f(14), (k3.y) null, k3.d0.b.f(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composerD, (i5 & 14) | 1597488, 48, 258856);
                composer2 = composerD;
                composer2.l();
                composer2.t();
                z2 = true;
            } else {
                composer2 = composerD;
                i3 = i5;
                function4 = function2;
                composer2.v(1378318587);
                z2 = true;
                j3.a(g3.i(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(2)), composer2, 6);
                composer2.t();
            }
            List<ItemStatusRowDisplayModel> list3 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r1.hasNext()) {
                Modifier.a aVar7 = Modifier.a;
                objO = composer2.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composer2.I(objO);
                }
                e0.m mVar2 = (e0.m) objO;
                i4 = i3;
                if ((i4 & 896) == 256) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                zR = composer2.R(itemStatusRowDisplayModel) | z3;
                objO2 = composer2.O();
                if (zR) {
                    function5 = function4;
                    objO2 = new Function0() { // from class: ql.t
                        public final Object invoke() {
                            return f0.w0(function5, itemStatusRowDisplayModel);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    function5 = function4;
                    objO2 = new Function0() { // from class: ql.t
                        public final Object invoke() {
                            return f0.w0(function5, itemStatusRowDisplayModel);
                        }
                    };
                    composer2.I(objO2);
                }
                ItemStatusRowKt.ItemStatusRow(androidx.compose.foundation.z.f(aVar7, mVar2, (e1) null, false, (String) null, (d3.j) null, (Function0) objO2, 28, (Object) null), itemStatusRowDisplayModel, composer2, ItemStatusRowDisplayModel.$stable << 3, 0);
                arrayList.add(Unit.INSTANCE);
                i3 = i4;
                function4 = function5;
            }
            Function1<? super String, Unit> function7 = function4;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function3 = function7;
        } else {
            composer2 = composerD;
            composer2.r();
            function3 = function2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ql.u
                public final Object invoke(Object obj, Object obj2) {
                    return f0.x0(str, list, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(Function1 function1, ItemStatusRowDisplayModel itemStatusRowDisplayModel) {
        if (function1 != null) {
            function1.invoke(itemStatusRowDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(String str, List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        v0(str, list, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void y0(final List<ItemStatusRowDisplayModel> list, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function2;
        boolean z;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        ArrayList arrayList;
        Object objO;
        Composer.a aVar;
        boolean z2;
        boolean zR;
        Object objO2;
        Intrinsics.checkNotNullParameter(list, "itemList");
        Composer composerD = composer.D(1372369172);
        int i3 = (i & 6) == 0 ? (composerD.R(list) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        int i5 = 32;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1372369172, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.UsedSection (MyExperienceListingScreen.kt:448)");
                }
                List<ItemStatusRowDisplayModel> list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (final ItemStatusRowDisplayModel itemStatusRowDisplayModel : list2) {
                    Modifier.a aVar2 = Modifier.a;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    e0.m mVar = (e0.m) objO;
                    if ((i3 & 112) == i5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zR = z2 | composerD.R(itemStatusRowDisplayModel);
                    objO2 = composerD.O();
                    if (zR || objO2 == aVar.a()) {
                        objO2 = new Function0() { // from class: ql.v
                            public final Object invoke() {
                                return f0.z0(function3, itemStatusRowDisplayModel);
                            }
                        };
                        composerD.I(objO2);
                    }
                    ItemStatusRowKt.ItemStatusRow(androidx.compose.foundation.z.f(aVar2, mVar, (e1) null, false, (String) null, (d3.j) null, (Function0) objO2, 28, (Object) null), itemStatusRowDisplayModel, composerD, ItemStatusRowDisplayModel.$stable << 3, 0);
                    arrayList.add(Unit.INSTANCE);
                    i5 = 32;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ql.x
                    public final Object invoke(Object obj, Object obj2) {
                        return f0.A0(list, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function1;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1372369172, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.UsedSection (MyExperienceListingScreen.kt:448)");
            }
            List<ItemStatusRowDisplayModel> list3 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r3.hasNext()) {
                Modifier.a aVar3 = Modifier.a;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                e0.m mVar2 = (e0.m) objO;
                if ((i3 & 112) == i5) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zR = z2 | composerD.R(itemStatusRowDisplayModel);
                objO2 = composerD.O();
                if (zR) {
                    objO2 = new Function0() { // from class: ql.v
                        public final Object invoke() {
                            return f0.z0(function3, itemStatusRowDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: ql.v
                        public final Object invoke() {
                            return f0.z0(function3, itemStatusRowDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                }
                ItemStatusRowKt.ItemStatusRow(androidx.compose.foundation.z.f(aVar3, mVar2, (e1) null, false, (String) null, (d3.j) null, (Function0) objO2, 28, (Object) null), itemStatusRowDisplayModel, composerD, ItemStatusRowDisplayModel.$stable << 3, 0);
                arrayList.add(Unit.INSTANCE);
                i5 = 32;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ql.x
                public final Object invoke(Object obj, Object obj2) {
                    return f0.A0(list, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(Function1 function1, ItemStatusRowDisplayModel itemStatusRowDisplayModel) {
        if (function1 != null) {
            function1.invoke(itemStatusRowDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }
}
