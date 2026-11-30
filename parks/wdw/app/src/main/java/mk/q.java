package mk;

import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import g3.g0;
import g3.u;
import gl.NotificationIndicatorTheme;
import gl.TabTheme;
import gl.Typography;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n²\u0006\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lmk/g;", "model", "Landroidx/compose/ui/e;", "modifier", C4Constants.LogDomain.DEFAULT, "e", "(Lmk/g;Landroidx/compose/ui/e;Ln1/m;II)V", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "failedNetworkUrls", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,363:1\n75#2:364\n75#2:365\n75#2:366\n1#3:367\n1282#4,6:368\n1282#4,6:374\n1282#4,6:380\n1282#4,6:386\n1282#4,6:392\n1282#4,6:403\n1282#4,6:409\n1282#4,6:415\n123#5:398\n123#5:399\n123#5:400\n123#5:401\n123#5:402\n123#5:533\n123#5:534\n123#5:535\n70#6:421\n68#6,8:422\n70#6:495\n66#6,10:496\n77#6:540\n77#6:548\n80#7,6:430\n87#7,3:445\n90#7,2:454\n80#7,6:468\n87#7,3:483\n90#7,2:492\n80#7,6:506\n87#7,3:521\n90#7,2:530\n94#7:539\n94#7:543\n94#7:547\n391#8,9:436\n400#8:456\n391#8,9:474\n400#8:494\n391#8,9:512\n400#8:532\n401#8,2:537\n401#8,2:541\n401#8,2:545\n4360#9,6:448\n4360#9,6:486\n4360#9,6:524\n87#10:457\n83#10,10:458\n94#10:544\n60#11:536\n85#12:549\n117#12,2:550\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt\n*L\n58#1:364\n59#1:365\n102#1:366\n109#1:368,6\n113#1:374,6\n156#1:380,6\n160#1:386,6\n164#1:392,6\n191#1:403,6\n250#1:409,6\n252#1:415,6\n169#1:398\n170#1:399\n171#1:400\n172#1:401\n173#1:402\n281#1:533\n282#1:534\n283#1:535\n188#1:421\n188#1:422,8\n271#1:495\n271#1:496,10\n271#1:540\n188#1:548\n188#1:430,6\n188#1:445,3\n188#1:454,2\n265#1:468,6\n265#1:483,3\n265#1:492,2\n271#1:506,6\n271#1:521,3\n271#1:530,2\n271#1:539\n265#1:543\n188#1:547\n188#1:436,9\n188#1:456\n265#1:474,9\n265#1:494\n271#1:512,9\n271#1:532\n271#1:537,2\n265#1:541,2\n188#1:545,2\n188#1:448,6\n265#1:486,6\n271#1:524,6\n265#1:457\n265#1:458,10\n265#1:544\n288#1:536\n109#1:549\n109#1:550,2\n*E\n"})
public final class q {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1", f = "VistaTab.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n1869#2,2:364\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1\n*L\n146#1:364,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Context p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;
        final /* synthetic */ b2<Set<String>> s;
        final /* synthetic */ String t;
        final /* synthetic */ String u;

        /* JADX INFO: renamed from: mk.q$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1$1", f = "VistaTab.kt", i = {0, 0}, l = {135}, m = "invokeSuspend", n = {"$this$withTimeout", "networkImageLoader"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n1563#2:364\n1634#2,3:365\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1$1\n*L\n124#1:364\n124#1:365,3\n*E\n"})
        static final class C0040a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object o;
            int p;
            private /* synthetic */ Object q;
            final /* synthetic */ Context r;
            final /* synthetic */ String s;
            final /* synthetic */ String t;
            final /* synthetic */ b2<Set<String>> u;

            /* JADX INFO: renamed from: mk.q$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1$1$failed$1$1", f = "VistaTab.kt", i = {0}, l = {132}, m = "invokeSuspend", n = {"request"}, s = {"L$0"}, v = 1)
            static final class C0041a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
                Object o;
                int p;
                final /* synthetic */ Context q;
                final /* synthetic */ String r;
                final /* synthetic */ hb.s s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0041a(Context context, String str, hb.s sVar, Continuation<? super C0041a> continuation) {
                    super(2, continuation);
                    this.q = context;
                    this.r = str;
                    this.s = sVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0041a(this.q, this.r, this.s, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.p;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        yb.f fVarA = new yb.f.a(this.q).c(this.r).h(new tb.d.b(this.r, (Map) null, 2, (DefaultConstructorMarker) null)).a();
                        hb.s sVar = this.s;
                        this.o = SpillingKt.nullOutSpilledVariable(fVarA);
                        this.p = 1;
                        obj = sVar.d(fVarA, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((yb.k) obj) instanceof yb.e) {
                        return this.r;
                    }
                    return null;
                }

                public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0040a(Context context, String str, String str2, b2<Set<String>> b2Var, Continuation<? super C0040a> continuation) {
                super(2, continuation);
                this.r = context;
                this.s = str;
                this.t = str2;
                this.u = b2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0040a c0040a = new C0040a(this.r, this.s, this.t, this.u, continuation);
                c0040a.q = obj;
                return c0040a;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    hb.s sVarB = nk.b.a.b(this.r);
                    List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{this.s, this.t});
                    Context context = this.r;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
                    Iterator it = listListOfNotNull.iterator();
                    while (it.hasNext()) {
                        arrayList.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new C0041a(context, (String) it.next(), sVarB, null), 3, (Object) null));
                    }
                    this.q = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.o = SpillingKt.nullOutSpilledVariable(sVarB);
                    this.p = 1;
                    obj = kotlinx.coroutines.f.a(arrayList, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                q.i(this.u, CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) obj)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str, String str2, b2<Set<String>> b2Var, String str3, String str4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = context;
            this.q = str;
            this.r = str2;
            this.s = b2Var;
            this.t = str3;
            this.u = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, this.s, this.t, this.u, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    q.i(this.s, SetsKt.emptySet());
                    C0040a c0040a = new C0040a(this.p, this.t, this.u, this.s, null);
                    this.o = 1;
                    if (m3.c(7000L, c0040a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (k3 unused) {
            }
            hb.s sVarA = nk.a.a.a(this.p);
            List<String> listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{this.q, this.r});
            Context context = this.p;
            for (String str : listListOfNotNull) {
                sVarA.b(new yb.f.a(context).c("file:///android_asset/" + str).a());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x0207  */
    /* JADX WARN: Code duplicated, block: B:113:0x020c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:119:0x0225  */
    /* JADX WARN: Code duplicated, block: B:120:0x0227  */
    /* JADX WARN: Code duplicated, block: B:125:0x0234  */
    /* JADX WARN: Code duplicated, block: B:128:0x024c  */
    /* JADX WARN: Code duplicated, block: B:131:0x025a  */
    /* JADX WARN: Code duplicated, block: B:132:0x025d  */
    /* JADX WARN: Code duplicated, block: B:137:0x026b  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:152:0x0316  */
    /* JADX WARN: Code duplicated, block: B:153:0x031b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0321  */
    /* JADX WARN: Code duplicated, block: B:160:0x032e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0342  */
    /* JADX WARN: Code duplicated, block: B:166:0x0344  */
    /* JADX WARN: Code duplicated, block: B:169:0x0377  */
    /* JADX WARN: Code duplicated, block: B:172:0x0383  */
    /* JADX WARN: Code duplicated, block: B:173:0x0387  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:181:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:183:0x03da  */
    /* JADX WARN: Code duplicated, block: B:185:0x0403  */
    /* JADX WARN: Code duplicated, block: B:188:0x040f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0413  */
    /* JADX WARN: Code duplicated, block: B:194:0x0442  */
    /* JADX WARN: Code duplicated, block: B:200:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:204:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:210:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:213:0x0504  */
    /* JADX WARN: Code duplicated, block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0178  */
    /* JADX WARN: Code duplicated, block: B:85:0x0191  */
    /* JADX WARN: Code duplicated, block: B:88:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01be  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d2  */
    public static final void e(@NotNull final VistaMoleculeTabModel vistaMoleculeTabModel, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        TabTheme tabTheme;
        long jE;
        long j;
        Context context;
        VistaMoleculeIconModel selectedIconModel;
        String networkUrl;
        VistaMoleculeIconModel unselectedIconModel;
        String str;
        VistaMoleculeIconModel selectedIconModel2;
        String fallbackAssetPath;
        VistaMoleculeIconModel unselectedIconModel2;
        String fallbackAssetPath2;
        Object objN;
        n1.m.a aVar;
        b2 b2Var;
        boolean zP;
        Object objN2;
        Object objN3;
        final String str2;
        Object objN4;
        final String str3;
        Object objN5;
        final String str4;
        TabTheme tab;
        float width;
        float paddingTop;
        float paddingBottom;
        float iconToLabelSpacing;
        float iconSize;
        float fH;
        Typography unselectedTypography;
        Typography typography;
        int i4;
        boolean z2;
        Object objN6;
        Object objN7;
        boolean z3;
        Object objN8;
        b2.e.a aVar2;
        int iHashCode;
        z2.g.a aVar3;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        VistaMoleculeIconModel unselectedIconModel3;
        androidx.compose.ui.e.a aVar4;
        int iHashCode2;
        VistaMoleculeIconModel vistaMoleculeIconModel;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        VistaMoleculeTextModel label;
        String networkUrl2;
        String networkUrl3;
        Intrinsics.checkNotNullParameter(vistaMoleculeTabModel, "model");
        n1.m mVarA4 = mVar.A(-2073370969);
        if ((i & 6) == 0) {
            i3 = (mVarA4.changed(vistaMoleculeTabModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA4.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(-2073370969, i3, -1, "com.disney.components.atoms.VistaTab (VistaTab.kt:56)");
                }
                tabTheme = (TabTheme) mVarA4.l(n1.j.r());
                NotificationIndicatorTheme notificationIndicatorTheme = (NotificationIndicatorTheme) mVarA4.l(n1.j.p());
                if (tabTheme != null) {
                    if (vistaMoleculeTabModel.getSelected()) {
                        jE = tabTheme.getSelectedTextColor();
                    } else {
                        jE = tabTheme.getUnselectedTextColor();
                    }
                } else if (vistaMoleculeTabModel.getSelected()) {
                    jE = i0.b.a();
                } else {
                    jE = i0.b.e();
                }
                j = jE;
                context = (Context) mVarA4.l(AndroidCompositionLocals_androidKt.g());
                selectedIconModel = vistaMoleculeTabModel.getSelectedIconModel();
                if (selectedIconModel != null || (networkUrl = selectedIconModel.getNetworkUrl()) == null || StringsKt.isBlank(networkUrl)) {
                    networkUrl = null;
                }
                unselectedIconModel = vistaMoleculeTabModel.getUnselectedIconModel();
                if (unselectedIconModel != null || (networkUrl3 = unselectedIconModel.getNetworkUrl()) == null || StringsKt.isBlank(networkUrl3)) {
                    str = null;
                } else {
                    str = networkUrl3;
                }
                selectedIconModel2 = vistaMoleculeTabModel.getSelectedIconModel();
                if (selectedIconModel2 != null) {
                    fallbackAssetPath = selectedIconModel2.getFallbackAssetPath();
                } else {
                    fallbackAssetPath = null;
                }
                unselectedIconModel2 = vistaMoleculeTabModel.getUnselectedIconModel();
                if (unselectedIconModel2 != null) {
                    fallbackAssetPath2 = unselectedIconModel2.getFallbackAssetPath();
                } else {
                    fallbackAssetPath2 = null;
                }
                objN = mVarA4.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(SetsKt.emptySet(), (i4) null, 2, (Object) null);
                    mVarA4.G(objN);
                }
                b2Var = (b2) objN;
                Object[] objArr = {networkUrl, str, fallbackAssetPath, fallbackAssetPath2};
                zP = mVarA4.P(context) | mVarA4.changed(networkUrl) | mVarA4.changed(str) | mVarA4.changed(fallbackAssetPath) | mVarA4.changed(fallbackAssetPath2);
                objN2 = mVarA4.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new a(context, fallbackAssetPath, fallbackAssetPath2, b2Var, networkUrl, str, null);
                    mVarA4.G(objN2);
                }
                z0.h(objArr, (Function2) objN2, mVarA4, 0);
                objN3 = mVarA4.N();
                if (objN3 == aVar.a()) {
                    objN3 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.cb_accessibility_tab_suffix));
                    mVarA4.G(objN3);
                }
                str2 = (String) objN3;
                objN4 = mVarA4.N();
                if (objN4 == aVar.a()) {
                    objN4 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.cb_accessibility_of_suffix));
                    mVarA4.G(objN4);
                }
                str3 = (String) objN4;
                objN5 = mVarA4.N();
                if (objN5 == aVar.a()) {
                    objN5 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.accessibility_selected));
                    mVarA4.G(objN5);
                }
                str4 = (String) objN5;
                tab = gl.b.d(gl.b.a, false, 1, null).getTab();
                if (tabTheme != 0) {
                    width = tabTheme.getWidth();
                } else {
                    width = tab.getWidth();
                }
                float fH2 = x3.h.h(width);
                if (tabTheme != 0) {
                    paddingTop = tabTheme.getPaddingTop();
                } else {
                    paddingTop = tab.getPaddingTop();
                }
                float fH3 = x3.h.h(paddingTop);
                if (tabTheme != 0) {
                    paddingBottom = tabTheme.getPaddingBottom();
                } else {
                    paddingBottom = tab.getPaddingBottom();
                }
                float fH4 = x3.h.h(paddingBottom);
                if (tabTheme != 0) {
                    iconToLabelSpacing = tabTheme.getIconToLabelSpacing();
                } else {
                    iconToLabelSpacing = tab.getIconToLabelSpacing();
                }
                float fH5 = x3.h.h(iconToLabelSpacing);
                if (tabTheme != 0) {
                    iconSize = tabTheme.getIconSize();
                } else {
                    iconSize = tab.getIconSize();
                }
                fH = x3.h.h(iconSize);
                if (tabTheme != 0) {
                    if (vistaMoleculeTabModel.getSelected()) {
                        unselectedTypography = tabTheme.getSelectedTypography();
                    } else {
                        unselectedTypography = tabTheme.getUnselectedTypography();
                    }
                } else if (vistaMoleculeTabModel.getSelected()) {
                    unselectedTypography = tab.getSelectedTypography();
                } else {
                    unselectedTypography = tab.getUnselectedTypography();
                }
                typography = unselectedTypography;
                androidx.compose.ui.e eVarW = i3.w(eVar3, fH2);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN6 = mVarA4.N();
                if (z2 || objN6 == aVar.a()) {
                    objN6 = new Function1() { // from class: mk.m
                        public final Object invoke(Object obj) {
                            return q.j(vistaMoleculeTabModel, str4, str2, str3, (g0) obj);
                        }
                    };
                    mVarA4.G(objN6);
                }
                androidx.compose.ui.e eVarC = u.c(eVarW, (Function1) objN6);
                objN7 = mVarA4.N();
                if (objN7 == aVar.a()) {
                    objN7 = f0.l.a();
                    mVarA4.G(objN7);
                }
                f0.m mVar2 = (f0.m) objN7;
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN8 = mVarA4.N();
                if (z3 || objN8 == aVar.a()) {
                    objN8 = new Function0() { // from class: mk.n
                        public final Object invoke() {
                            return q.f(vistaMoleculeTabModel);
                        }
                    };
                    mVarA4.G(objN8);
                }
                androidx.compose.ui.e eVarR = p2.r(z.f(eVarC, mVar2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN8, 28, (Object) null), 0.0f, fH3, 0.0f, fH4, 5, (Object) null);
                aVar2 = b2.e.a;
                d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF = mVarA4.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVarR);
                aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                if (vistaMoleculeTabModel.getSelected()) {
                    unselectedIconModel3 = vistaMoleculeTabModel.getSelectedIconModel();
                } else {
                    unselectedIconModel3 = vistaMoleculeTabModel.getUnselectedIconModel();
                }
                if (unselectedIconModel3 != null) {
                    networkUrl2 = unselectedIconModel3.getNetworkUrl();
                    if (networkUrl2 != null || StringsKt.isBlank(networkUrl2)) {
                        networkUrl2 = null;
                    }
                    if (networkUrl2 == null && h(b2Var).contains(networkUrl2)) {
                        unselectedIconModel3 = VistaMoleculeIconModel.b(unselectedIconModel3, null, null, 2, null);
                    }
                } else {
                    unselectedIconModel3 = null;
                }
                b2.e.b bVarG = aVar2.g();
                androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(fH5);
                aVar4 = androidx.compose.ui.e.a;
                d0 d0VarA = c0.a(fVarR, bVarG, mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF2 = mVarA4.f();
                vistaMoleculeIconModel = unselectedIconModel3;
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, aVar4);
                function0A2 = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarA, aVar3.e());
                z4.b(mVarA2, i0VarF2, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                if (vistaMoleculeIconModel == null) {
                    mVarA4.s(-608969158);
                } else {
                    mVarA4.s(-608969157);
                    d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar2.e(), false);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    n1.i0 i0VarF3 = mVarA4.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, aVar4);
                    function0A3 = aVar3.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarI2, aVar3.e());
                    z4.b(mVarA3, i0VarF3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE3, aVar3.f());
                    e.g(vistaMoleculeIconModel, fH, null, mVarA4, 0, 4);
                    if (vistaMoleculeTabModel.getShowNotification() || notificationIndicatorTheme == null) {
                        mVarA4.s(1722078583);
                    } else {
                        mVarA4.s(1734757986);
                        float fH6 = x3.h.h(notificationIndicatorTheme.getXSmallMinWidth());
                        androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.c(i3.t(f2.f(wVar.h(aVar4, aVar2.n()), x3.h.h(fH6 / 2), 0.0f, 2, (Object) null), fH6, x3.h.h(notificationIndicatorTheme.getXSmallMinHeight())), notificationIndicatorTheme.getAlertBackgroundColor(), o0.h.d(x3.h.h(notificationIndicatorTheme.getCornerRadius()))), mVarA4, 0);
                    }
                    mVarA4.q();
                    mVarA4.i();
                    Unit unit = Unit.INSTANCE;
                }
                mVarA4.q();
                label = vistaMoleculeTabModel.getLabel();
                if (label == null) {
                    mVarA4.s(-607580482);
                } else {
                    mVarA4.s(-607580481);
                    t.c(label, j, typography, null, mVarA4, Typography.f << 6, 8);
                    mVarA4 = mVarA4;
                    Unit unit2 = Unit.INSTANCE;
                }
                mVarA4.q();
                mVarA4.i();
                mVarA4.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA4.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: mk.o
                    public final Object invoke(Object obj, Object obj2) {
                        return q.g(vistaMoleculeTabModel, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(-2073370969, i3, -1, "com.disney.components.atoms.VistaTab (VistaTab.kt:56)");
            }
            tabTheme = (TabTheme) mVarA4.l(n1.j.r());
            NotificationIndicatorTheme notificationIndicatorTheme2 = (NotificationIndicatorTheme) mVarA4.l(n1.j.p());
            if (tabTheme != null) {
                if (vistaMoleculeTabModel.getSelected()) {
                    jE = tabTheme.getSelectedTextColor();
                } else {
                    jE = tabTheme.getUnselectedTextColor();
                }
            } else if (vistaMoleculeTabModel.getSelected()) {
                jE = i0.b.a();
            } else {
                jE = i0.b.e();
            }
            j = jE;
            context = (Context) mVarA4.l(AndroidCompositionLocals_androidKt.g());
            selectedIconModel = vistaMoleculeTabModel.getSelectedIconModel();
            if (selectedIconModel != null) {
                networkUrl = null;
            } else {
                networkUrl = null;
            }
            unselectedIconModel = vistaMoleculeTabModel.getUnselectedIconModel();
            if (unselectedIconModel != null) {
                str = null;
            } else {
                str = null;
            }
            selectedIconModel2 = vistaMoleculeTabModel.getSelectedIconModel();
            if (selectedIconModel2 != null) {
                fallbackAssetPath = selectedIconModel2.getFallbackAssetPath();
            } else {
                fallbackAssetPath = null;
            }
            unselectedIconModel2 = vistaMoleculeTabModel.getUnselectedIconModel();
            if (unselectedIconModel2 != null) {
                fallbackAssetPath2 = unselectedIconModel2.getFallbackAssetPath();
            } else {
                fallbackAssetPath2 = null;
            }
            objN = mVarA4.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(SetsKt.emptySet(), (i4) null, 2, (Object) null);
                mVarA4.G(objN);
            }
            b2Var = (b2) objN;
            Object[] objArr2 = {networkUrl, str, fallbackAssetPath, fallbackAssetPath2};
            zP = mVarA4.P(context) | mVarA4.changed(networkUrl) | mVarA4.changed(str) | mVarA4.changed(fallbackAssetPath) | mVarA4.changed(fallbackAssetPath2);
            objN2 = mVarA4.N();
            if (zP) {
                objN2 = new a(context, fallbackAssetPath, fallbackAssetPath2, b2Var, networkUrl, str, null);
                mVarA4.G(objN2);
            } else {
                objN2 = new a(context, fallbackAssetPath, fallbackAssetPath2, b2Var, networkUrl, str, null);
                mVarA4.G(objN2);
            }
            z0.h(objArr2, (Function2) objN2, mVarA4, 0);
            objN3 = mVarA4.N();
            if (objN3 == aVar.a()) {
                objN3 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.cb_accessibility_tab_suffix));
                mVarA4.G(objN3);
            }
            str2 = (String) objN3;
            objN4 = mVarA4.N();
            if (objN4 == aVar.a()) {
                objN4 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.cb_accessibility_of_suffix));
                mVarA4.G(objN4);
            }
            str3 = (String) objN4;
            objN5 = mVarA4.N();
            if (objN5 == aVar.a()) {
                objN5 = com.disney.wdpro.commons.utils.m.a(context.getString(h80.l.accessibility_selected));
                mVarA4.G(objN5);
            }
            str4 = (String) objN5;
            tab = gl.b.d(gl.b.a, false, 1, null).getTab();
            if (tabTheme != 0) {
                width = tabTheme.getWidth();
            } else {
                width = tab.getWidth();
            }
            float fH7 = x3.h.h(width);
            if (tabTheme != 0) {
                paddingTop = tabTheme.getPaddingTop();
            } else {
                paddingTop = tab.getPaddingTop();
            }
            float fH8 = x3.h.h(paddingTop);
            if (tabTheme != 0) {
                paddingBottom = tabTheme.getPaddingBottom();
            } else {
                paddingBottom = tab.getPaddingBottom();
            }
            float fH9 = x3.h.h(paddingBottom);
            if (tabTheme != 0) {
                iconToLabelSpacing = tabTheme.getIconToLabelSpacing();
            } else {
                iconToLabelSpacing = tab.getIconToLabelSpacing();
            }
            float fH10 = x3.h.h(iconToLabelSpacing);
            if (tabTheme != 0) {
                iconSize = tabTheme.getIconSize();
            } else {
                iconSize = tab.getIconSize();
            }
            fH = x3.h.h(iconSize);
            if (tabTheme != 0) {
                if (vistaMoleculeTabModel.getSelected()) {
                    unselectedTypography = tabTheme.getSelectedTypography();
                } else {
                    unselectedTypography = tabTheme.getUnselectedTypography();
                }
            } else if (vistaMoleculeTabModel.getSelected()) {
                unselectedTypography = tab.getSelectedTypography();
            } else {
                unselectedTypography = tab.getUnselectedTypography();
            }
            typography = unselectedTypography;
            androidx.compose.ui.e eVarW2 = i3.w(eVar3, fH7);
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN6 = mVarA4.N();
            if (z2) {
                objN6 = new Function1() { // from class: mk.m
                    public final Object invoke(Object obj) {
                        return q.j(vistaMoleculeTabModel, str4, str2, str3, (g0) obj);
                    }
                };
                mVarA4.G(objN6);
            } else {
                objN6 = new Function1() { // from class: mk.m
                    public final Object invoke(Object obj) {
                        return q.j(vistaMoleculeTabModel, str4, str2, str3, (g0) obj);
                    }
                };
                mVarA4.G(objN6);
            }
            androidx.compose.ui.e eVarC2 = u.c(eVarW2, (Function1) objN6);
            objN7 = mVarA4.N();
            if (objN7 == aVar.a()) {
                objN7 = f0.l.a();
                mVarA4.G(objN7);
            }
            f0.m mVar3 = (f0.m) objN7;
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN8 = mVarA4.N();
            if (z3) {
                objN8 = new Function0() { // from class: mk.n
                    public final Object invoke() {
                        return q.f(vistaMoleculeTabModel);
                    }
                };
                mVarA4.G(objN8);
            } else {
                objN8 = new Function0() { // from class: mk.n
                    public final Object invoke() {
                        return q.f(vistaMoleculeTabModel);
                    }
                };
                mVarA4.G(objN8);
            }
            androidx.compose.ui.e eVarR2 = p2.r(z.f(eVarC2, mVar3, (e1) null, false, (String) null, (g3.j) null, (Function0) objN8, 28, (Object) null), 0.0f, fH8, 0.0f, fH9, 5, (Object) null);
            aVar2 = b2.e.a;
            d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar2.e(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF4 = mVarA4.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVarR2);
            aVar3 = z2.g.k0;
            function0A = aVar3.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarI3, aVar3.e());
            z4.b(mVarA, i0VarF4, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar3.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            if (vistaMoleculeTabModel.getSelected()) {
                unselectedIconModel3 = vistaMoleculeTabModel.getSelectedIconModel();
            } else {
                unselectedIconModel3 = vistaMoleculeTabModel.getUnselectedIconModel();
            }
            if (unselectedIconModel3 != null) {
                networkUrl2 = unselectedIconModel3.getNetworkUrl();
                if (networkUrl2 != null) {
                    networkUrl2 = null;
                } else {
                    networkUrl2 = null;
                }
                if (networkUrl2 == null) {
                }
            } else {
                unselectedIconModel3 = null;
            }
            b2.e.b bVarG2 = aVar2.g();
            androidx.compose.foundation.layout.j.f fVarR2 = androidx.compose.foundation.layout.j.a.r(fH10);
            aVar4 = androidx.compose.ui.e.a;
            d0 d0VarA2 = c0.a(fVarR2, bVarG2, mVarA4, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF5 = mVarA4.f();
            vistaMoleculeIconModel = unselectedIconModel3;
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, aVar4);
            function0A2 = aVar3.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarA2, aVar3.e());
            z4.b(mVarA2, i0VarF5, aVar3.g());
            function2B2 = aVar3.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE5, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            if (vistaMoleculeIconModel == null) {
                mVarA4.s(-608969158);
            } else {
                mVarA4.s(-608969157);
                d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar2.e(), false);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF6 = mVarA4.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA4, aVar4);
                function0A3 = aVar3.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarI4, aVar3.e());
                z4.b(mVarA3, i0VarF6, aVar3.g());
                function2B3 = aVar3.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE6, aVar3.f());
                e.g(vistaMoleculeIconModel, fH, null, mVarA4, 0, 4);
                if (vistaMoleculeTabModel.getShowNotification()) {
                    mVarA4.s(1722078583);
                } else {
                    mVarA4.s(1722078583);
                }
                mVarA4.q();
                mVarA4.i();
                Unit unit3 = Unit.INSTANCE;
            }
            mVarA4.q();
            label = vistaMoleculeTabModel.getLabel();
            if (label == null) {
                mVarA4.s(-607580482);
            } else {
                mVarA4.s(-607580481);
                t.c(label, j, typography, null, mVarA4, Typography.f << 6, 8);
                mVarA4 = mVarA4;
                Unit unit4 = Unit.INSTANCE;
            }
            mVarA4.q();
            mVarA4.i();
            mVarA4.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA4.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: mk.o
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(vistaMoleculeTabModel, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(VistaMoleculeTabModel vistaMoleculeTabModel) {
        Function0<Unit> function0G = vistaMoleculeTabModel.g();
        if (function0G != null) {
            function0G.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(VistaMoleculeTabModel vistaMoleculeTabModel, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        e(vistaMoleculeTabModel, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Set<String> h(b2<Set<String>> b2Var) {
        return (Set) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(b2<Set<String>> b2Var, Set<String> set) {
        b2Var.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final VistaMoleculeTabModel vistaMoleculeTabModel, String str, String str2, String str3, g0 g0Var) {
        String notificationTextSingular;
        String text;
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        StringBuilder sb = new StringBuilder();
        if (vistaMoleculeTabModel.getSelected() && str.length() > 0) {
            sb.append(str + ", ");
        }
        VistaMoleculeTextModel label = vistaMoleculeTabModel.getLabel();
        if (label != null && (text = label.getText()) != null) {
            sb.append(text + ", ");
        }
        if (str2.length() > 0) {
            sb.append(str2 + ", ");
        }
        if (vistaMoleculeTabModel.getShowNotification()) {
            if (vistaMoleculeTabModel.getNotificationCount() == null || vistaMoleculeTabModel.getNotificationCount().intValue() <= 0) {
                notificationTextSingular = null;
            } else {
                Integer notificationCount = vistaMoleculeTabModel.getNotificationCount();
                notificationTextSingular = (notificationCount != null && notificationCount.intValue() == 1) ? vistaMoleculeTabModel.getNotificationTextSingular() : vistaMoleculeTabModel.getNotificationTextPlural();
            }
            if (fb.m.b(notificationTextSingular)) {
                sb.append(notificationTextSingular + ", ");
            }
        }
        Integer tabIndex = vistaMoleculeTabModel.getTabIndex();
        if (tabIndex != null) {
            int iIntValue = tabIndex.intValue();
            Integer totalTabs = vistaMoleculeTabModel.getTotalTabs();
            if (totalTabs != null) {
                sb.append((iIntValue + 1) + " " + str3 + " " + totalTabs.intValue());
            }
        }
        g3.d0.f0(g0Var, sb.toString());
        g3.d0.C(g0Var, (String) null, new Function0() { // from class: mk.p
            public final Object invoke() {
                return Boolean.valueOf(q.k(vistaMoleculeTabModel));
            }
        }, 1, (Object) null);
        g3.d0.w0(g0Var, "vista-tab");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(VistaMoleculeTabModel vistaMoleculeTabModel) {
        Function0<Unit> function0G = vistaMoleculeTabModel.g();
        if (function0G == null) {
            return true;
        }
        function0G.invoke();
        return true;
    }
}
