package tk;

import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q0;
import k1.q3;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n²\u0006\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Ltk/g;", "model", "Landroidx/compose/ui/Modifier;", "modifier", C4Constants.LogDomain.DEFAULT, "e", "(Ltk/g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "failedNetworkUrls", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,363:1\n75#2:364\n75#2:365\n75#2:366\n1#3:367\n1282#4,6:368\n1282#4,6:374\n1282#4,6:380\n1282#4,6:386\n1282#4,6:392\n1282#4,6:403\n1282#4,6:409\n1282#4,6:415\n123#5:398\n123#5:399\n123#5:400\n123#5:401\n123#5:402\n123#5:533\n123#5:534\n123#5:535\n70#6:421\n68#6,8:422\n70#6:495\n66#6,10:496\n77#6:540\n77#6:548\n80#7,6:430\n87#7,3:445\n90#7,2:454\n80#7,6:468\n87#7,3:483\n90#7,2:492\n80#7,6:506\n87#7,3:521\n90#7,2:530\n94#7:539\n94#7:543\n94#7:547\n391#8,9:436\n400#8:456\n391#8,9:474\n400#8:494\n391#8,9:512\n400#8:532\n401#8,2:537\n401#8,2:541\n401#8,2:545\n4360#9,6:448\n4360#9,6:486\n4360#9,6:524\n87#10:457\n83#10,10:458\n94#10:544\n60#11:536\n85#12:549\n117#12,2:550\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt\n*L\n58#1:364\n59#1:365\n102#1:366\n109#1:368,6\n113#1:374,6\n156#1:380,6\n160#1:386,6\n164#1:392,6\n191#1:403,6\n250#1:409,6\n252#1:415,6\n169#1:398\n170#1:399\n171#1:400\n172#1:401\n173#1:402\n281#1:533\n282#1:534\n283#1:535\n188#1:421\n188#1:422,8\n271#1:495\n271#1:496,10\n271#1:540\n188#1:548\n188#1:430,6\n188#1:445,3\n188#1:454,2\n265#1:468,6\n265#1:483,3\n265#1:492,2\n271#1:506,6\n271#1:521,3\n271#1:530,2\n271#1:539\n265#1:543\n188#1:547\n188#1:436,9\n188#1:456\n265#1:474,9\n265#1:494\n271#1:512,9\n271#1:532\n271#1:537,2\n265#1:541,2\n188#1:545,2\n188#1:448,6\n265#1:486,6\n271#1:524,6\n265#1:457\n265#1:458,10\n265#1:544\n288#1:536\n109#1:549\n109#1:550,2\n*E\n"})
public final class q {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1", f = "VistaTab.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n1869#2,2:364\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1\n*L\n146#1:364,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ Context k;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ o1<Set<String>> n;
        final /* synthetic */ String o;
        final /* synthetic */ String p;

        /* JADX INFO: renamed from: tk.q$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1$1", f = "VistaTab.kt", i = {0, 0}, l = {135}, m = "invokeSuspend", n = {"$this$withTimeout", "networkImageLoader"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nVistaTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n1563#2:364\n1634#2,3:365\n*S KotlinDebug\n*F\n+ 1 VistaTab.kt\ncom/disney/components/atoms/VistaTabKt$VistaTab$1$1$1\n*L\n124#1:364\n124#1:365,3\n*E\n"})
        static final class C0161a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object j;
            int k;
            private /* synthetic */ Object l;
            final /* synthetic */ Context m;
            final /* synthetic */ String n;
            final /* synthetic */ String o;
            final /* synthetic */ o1<Set<String>> p;

            /* JADX INFO: renamed from: tk.q$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.components.atoms.VistaTabKt$VistaTab$1$1$1$failed$1$1", f = "VistaTab.kt", i = {0}, l = {132}, m = "invokeSuspend", n = {"request"}, s = {"L$0"}, v = 1)
            static final class C0162a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
                Object j;
                int k;
                final /* synthetic */ Context l;
                final /* synthetic */ String m;
                final /* synthetic */ ab.s n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0162a(Context context, String str, ab.s sVar, Continuation<? super C0162a> continuation) {
                    super(2, continuation);
                    this.l = context;
                    this.m = str;
                    this.n = sVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0162a(this.l, this.m, this.n, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.k;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        rb.f fVarA = new rb.f.a(this.l).c(this.m).k(new mb.d.b(this.m, (Map) null, 2, (DefaultConstructorMarker) null)).a();
                        ab.s sVar = this.n;
                        this.j = SpillingKt.nullOutSpilledVariable(fVarA);
                        this.k = 1;
                        obj = sVar.e(fVarA, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((rb.l) obj) instanceof rb.e) {
                        return this.m;
                    }
                    return null;
                }

                public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0161a(Context context, String str, String str2, o1<Set<String>> o1Var, Continuation<? super C0161a> continuation) {
                super(2, continuation);
                this.m = context;
                this.n = str;
                this.o = str2;
                this.p = o1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0161a c0161a = new C0161a(this.m, this.n, this.o, this.p, continuation);
                c0161a.l = obj;
                return c0161a;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ab.s sVarB = uk.b.a.b(this.m);
                    List listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{this.n, this.o});
                    Context context = this.m;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
                    Iterator it = listListOfNotNull.iterator();
                    while (it.hasNext()) {
                        arrayList.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new C0162a(context, (String) it.next(), sVarB, null), 3, (Object) null));
                    }
                    this.l = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.j = SpillingKt.nullOutSpilledVariable(sVarB);
                    this.k = 1;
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
                q.i(this.p, CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) obj)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str, String str2, o1<Set<String>> o1Var, String str3, String str4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = context;
            this.l = str;
            this.m = str2;
            this.n = o1Var;
            this.o = str3;
            this.p = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    q.i(this.n, SetsKt.emptySet());
                    C0161a c0161a = new C0161a(this.k, this.o, this.p, this.n, null);
                    this.j = 1;
                    if (m3.c(7000L, c0161a, this) == coroutine_suspended) {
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
            ab.s sVarA = uk.a.a.a(this.k);
            List<String> listListOfNotNull = CollectionsKt.listOfNotNull(new String[]{this.l, this.m});
            Context context = this.k;
            for (String str : listListOfNotNull) {
                sVarA.d(new rb.f.a(context).c("file:///android_asset/" + str).a());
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
    public static final void e(final VistaMoleculeTabModel vistaMoleculeTabModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        om.h hVar;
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
        Object objO;
        Composer.a aVar;
        o1 o1Var;
        boolean zR;
        Object objO2;
        Object objO3;
        final String str2;
        Object objO4;
        final String str3;
        Object objO5;
        final String str4;
        om.h hVarH;
        float fI;
        float fD;
        float fC;
        float fB;
        float fA;
        float fH;
        om.i iVarH;
        om.i iVar;
        int i4;
        boolean z2;
        Object objO6;
        Object objO7;
        boolean z3;
        Object objO8;
        y1.e.a aVar2;
        int iHashCode;
        w2.g.a aVar3;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        VistaMoleculeIconModel unselectedIconModel3;
        Modifier.a aVar4;
        int iHashCode2;
        VistaMoleculeIconModel vistaMoleculeIconModel;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        VistaMoleculeTextModel label;
        String networkUrl2;
        String networkUrl3;
        Intrinsics.checkNotNullParameter(vistaMoleculeTabModel, "model");
        Composer composerD = composer.D(-2073370969);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(vistaMoleculeTabModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-2073370969, i3, -1, "com.disney.components.atoms.VistaTab (VistaTab.kt:56)");
                }
                hVar = (om.h) composerD.p(mm.j.r());
                om.f fVar = (om.f) composerD.p(mm.j.p());
                if (hVar != null) {
                    if (vistaMoleculeTabModel.getSelected()) {
                        jE = hVar.e();
                    } else {
                        jE = hVar.g();
                    }
                } else if (vistaMoleculeTabModel.getSelected()) {
                    jE = i0.b.a();
                } else {
                    jE = i0.b.e();
                }
                j = jE;
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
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
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(SetsKt.emptySet(), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Object[] objArr = {networkUrl, str, fallbackAssetPath, fallbackAssetPath2};
                zR = composerD.R(context) | composerD.changed(networkUrl) | composerD.changed(str) | composerD.changed(fallbackAssetPath) | composerD.changed(fallbackAssetPath2);
                objO2 = composerD.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new a(context, fallbackAssetPath, fallbackAssetPath2, o1Var, networkUrl, str, null);
                    composerD.I(objO2);
                }
                q0.h(objArr, (Function2) objO2, composerD, 0);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = bp.m.a(context.getString(j70.l.cb_accessibility_tab_suffix));
                    composerD.I(objO3);
                }
                str2 = (String) objO3;
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = bp.m.a(context.getString(j70.l.cb_accessibility_of_suffix));
                    composerD.I(objO4);
                }
                str3 = (String) objO4;
                objO5 = composerD.O();
                if (objO5 == aVar.a()) {
                    objO5 = bp.m.a(context.getString(j70.l.accessibility_selected));
                    composerD.I(objO5);
                }
                str4 = (String) objO5;
                hVarH = om.b.d(om.b.a, false, 1, (Object) null).h();
                if (hVar != 0) {
                    fI = hVar.i();
                } else {
                    fI = hVarH.i();
                }
                float fH2 = u3.h.h(fI);
                if (hVar != 0) {
                    fD = hVar.d();
                } else {
                    fD = hVarH.d();
                }
                float fH3 = u3.h.h(fD);
                if (hVar != 0) {
                    fC = hVar.c();
                } else {
                    fC = hVarH.c();
                }
                float fH4 = u3.h.h(fC);
                if (hVar != 0) {
                    fB = hVar.b();
                } else {
                    fB = hVarH.b();
                }
                float fH5 = u3.h.h(fB);
                if (hVar != 0) {
                    fA = hVar.a();
                } else {
                    fA = hVarH.a();
                }
                fH = u3.h.h(fA);
                if (hVar != 0) {
                    if (vistaMoleculeTabModel.getSelected()) {
                        iVarH = hVar.f();
                    } else {
                        iVarH = hVar.h();
                    }
                } else if (vistaMoleculeTabModel.getSelected()) {
                    iVarH = hVarH.f();
                } else {
                    iVarH = hVarH.h();
                }
                iVar = iVarH;
                Modifier modifierW = g3.w(modifier3, fH2);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO6 = composerD.O();
                if (z2 || objO6 == aVar.a()) {
                    objO6 = new Function1() { // from class: tk.m
                        public final Object invoke(Object obj) {
                            return q.j(vistaMoleculeTabModel, str4, str2, str3, (f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierC = u.c(modifierW, (Function1) objO6);
                objO7 = composerD.O();
                if (objO7 == aVar.a()) {
                    objO7 = e0.l.a();
                    composerD.I(objO7);
                }
                e0.m mVar = (e0.m) objO7;
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO8 = composerD.O();
                if (z3 || objO8 == aVar.a()) {
                    objO8 = new Function0() { // from class: tk.n
                        public final Object invoke() {
                            return q.f(vistaMoleculeTabModel);
                        }
                    };
                    composerD.I(objO8);
                }
                Modifier modifierR = o2.r(z.f(modifierC, mVar, (e1) null, false, (String) null, (d3.j) null, (Function0) objO8, 28, (Object) null), BitmapDescriptorFactory.HUE_RED, fH3, BitmapDescriptorFactory.HUE_RED, fH4, 5, (Object) null);
                aVar2 = y1.e.a;
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                aVar3 = w2.g.y0;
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
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                v vVar = v.a;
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
                    if (networkUrl2 == null && h(o1Var).contains(networkUrl2)) {
                        unselectedIconModel3 = VistaMoleculeIconModel.b(unselectedIconModel3, null, null, 2, null);
                    }
                } else {
                    unselectedIconModel3 = null;
                }
                y1.e.b bVarG = aVar2.g();
                androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(fH5);
                aVar4 = Modifier.a;
                u2.d0 d0VarA = b0.a(fVarR, bVarG, composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                vistaMoleculeIconModel = unselectedIconModel3;
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar4);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                if (vistaMoleculeIconModel == null) {
                    composerD.v(-608969158);
                } else {
                    composerD.v(-608969157);
                    u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
                    iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar4);
                    function0A3 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A3);
                    } else {
                        composerD.j();
                    }
                    composerA3 = q3.a(composerD);
                    q3.b(composerA3, d0VarI2, aVar3.e());
                    q3.b(composerA3, c0VarI3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE3, aVar3.f());
                    e.g(vistaMoleculeIconModel, fH, null, composerD, 0, 4);
                    if (vistaMoleculeTabModel.getShowNotification() || fVar == null) {
                        composerD.v(1722078583);
                    } else {
                        composerD.v(1734757986);
                        float fH6 = u3.h.h(fVar.d());
                        androidx.compose.foundation.layout.p.b(androidx.compose.foundation.h.c(g3.t(e2.f(vVar.k(aVar4, aVar2.n()), u3.h.h(fH6 / 2), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), fH6, u3.h.h(fVar.c())), fVar.a(), n0.h.d(u3.h.h(fVar.b()))), composerD, 0);
                    }
                    composerD.t();
                    composerD.l();
                    Unit unit = Unit.INSTANCE;
                }
                composerD.t();
                label = vistaMoleculeTabModel.getLabel();
                if (label == null) {
                    composerD.v(-607580482);
                } else {
                    composerD.v(-607580481);
                    t.c(label, j, iVar, null, composerD, om.i.f << 6, 8);
                    composerD = composerD;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerD.t();
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: tk.o
                    public final Object invoke(Object obj, Object obj2) {
                        return q.g(vistaMoleculeTabModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i5 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2073370969, i3, -1, "com.disney.components.atoms.VistaTab (VistaTab.kt:56)");
            }
            hVar = (om.h) composerD.p(mm.j.r());
            om.f fVar2 = (om.f) composerD.p(mm.j.p());
            if (hVar != null) {
                if (vistaMoleculeTabModel.getSelected()) {
                    jE = hVar.e();
                } else {
                    jE = hVar.g();
                }
            } else if (vistaMoleculeTabModel.getSelected()) {
                jE = i0.b.a();
            } else {
                jE = i0.b.e();
            }
            j = jE;
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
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
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(SetsKt.emptySet(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            Object[] objArr2 = {networkUrl, str, fallbackAssetPath, fallbackAssetPath2};
            zR = composerD.R(context) | composerD.changed(networkUrl) | composerD.changed(str) | composerD.changed(fallbackAssetPath) | composerD.changed(fallbackAssetPath2);
            objO2 = composerD.O();
            if (zR) {
                objO2 = new a(context, fallbackAssetPath, fallbackAssetPath2, o1Var, networkUrl, str, null);
                composerD.I(objO2);
            } else {
                objO2 = new a(context, fallbackAssetPath, fallbackAssetPath2, o1Var, networkUrl, str, null);
                composerD.I(objO2);
            }
            q0.h(objArr2, (Function2) objO2, composerD, 0);
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = bp.m.a(context.getString(j70.l.cb_accessibility_tab_suffix));
                composerD.I(objO3);
            }
            str2 = (String) objO3;
            objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = bp.m.a(context.getString(j70.l.cb_accessibility_of_suffix));
                composerD.I(objO4);
            }
            str3 = (String) objO4;
            objO5 = composerD.O();
            if (objO5 == aVar.a()) {
                objO5 = bp.m.a(context.getString(j70.l.accessibility_selected));
                composerD.I(objO5);
            }
            str4 = (String) objO5;
            hVarH = om.b.d(om.b.a, false, 1, (Object) null).h();
            if (hVar != 0) {
                fI = hVar.i();
            } else {
                fI = hVarH.i();
            }
            float fH7 = u3.h.h(fI);
            if (hVar != 0) {
                fD = hVar.d();
            } else {
                fD = hVarH.d();
            }
            float fH8 = u3.h.h(fD);
            if (hVar != 0) {
                fC = hVar.c();
            } else {
                fC = hVarH.c();
            }
            float fH9 = u3.h.h(fC);
            if (hVar != 0) {
                fB = hVar.b();
            } else {
                fB = hVarH.b();
            }
            float fH10 = u3.h.h(fB);
            if (hVar != 0) {
                fA = hVar.a();
            } else {
                fA = hVarH.a();
            }
            fH = u3.h.h(fA);
            if (hVar != 0) {
                if (vistaMoleculeTabModel.getSelected()) {
                    iVarH = hVar.f();
                } else {
                    iVarH = hVar.h();
                }
            } else if (vistaMoleculeTabModel.getSelected()) {
                iVarH = hVarH.f();
            } else {
                iVarH = hVarH.h();
            }
            iVar = iVarH;
            Modifier modifierW2 = g3.w(modifier3, fH7);
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO6 = composerD.O();
            if (z2) {
                objO6 = new Function1() { // from class: tk.m
                    public final Object invoke(Object obj) {
                        return q.j(vistaMoleculeTabModel, str4, str2, str3, (f0) obj);
                    }
                };
                composerD.I(objO6);
            } else {
                objO6 = new Function1() { // from class: tk.m
                    public final Object invoke(Object obj) {
                        return q.j(vistaMoleculeTabModel, str4, str2, str3, (f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            Modifier modifierC2 = u.c(modifierW2, (Function1) objO6);
            objO7 = composerD.O();
            if (objO7 == aVar.a()) {
                objO7 = e0.l.a();
                composerD.I(objO7);
            }
            e0.m mVar2 = (e0.m) objO7;
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO8 = composerD.O();
            if (z3) {
                objO8 = new Function0() { // from class: tk.n
                    public final Object invoke() {
                        return q.f(vistaMoleculeTabModel);
                    }
                };
                composerD.I(objO8);
            } else {
                objO8 = new Function0() { // from class: tk.n
                    public final Object invoke() {
                        return q.f(vistaMoleculeTabModel);
                    }
                };
                composerD.I(objO8);
            }
            Modifier modifierR2 = o2.r(z.f(modifierC2, mVar2, (e1) null, false, (String) null, (d3.j) null, (Function0) objO8, 28, (Object) null), BitmapDescriptorFactory.HUE_RED, fH8, BitmapDescriptorFactory.HUE_RED, fH9, 5, (Object) null);
            aVar2 = y1.e.a;
            u2.d0 d0VarI3 = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierR2);
            aVar3 = w2.g.y0;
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
            q3.b(composerA, d0VarI3, aVar3.e());
            q3.b(composerA, c0VarI4, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar3.f());
            v vVar2 = v.a;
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
            y1.e.b bVarG2 = aVar2.g();
            androidx.compose.foundation.layout.i.f fVarR2 = androidx.compose.foundation.layout.i.a.r(fH10);
            aVar4 = Modifier.a;
            u2.d0 d0VarA2 = b0.a(fVarR2, bVarG2, composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            vistaMoleculeIconModel = unselectedIconModel3;
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, aVar4);
            function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI5, aVar3.g());
            function2B2 = aVar3.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE5, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            if (vistaMoleculeIconModel == null) {
                composerD.v(-608969158);
            } else {
                composerD.v(-608969157);
                u2.d0 d0VarI4 = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, aVar4);
                function0A3 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarI4, aVar3.e());
                q3.b(composerA3, c0VarI6, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE6, aVar3.f());
                e.g(vistaMoleculeIconModel, fH, null, composerD, 0, 4);
                if (vistaMoleculeTabModel.getShowNotification()) {
                    composerD.v(1722078583);
                } else {
                    composerD.v(1722078583);
                }
                composerD.t();
                composerD.l();
                Unit unit3 = Unit.INSTANCE;
            }
            composerD.t();
            label = vistaMoleculeTabModel.getLabel();
            if (label == null) {
                composerD.v(-607580482);
            } else {
                composerD.v(-607580481);
                t.c(label, j, iVar, null, composerD, om.i.f << 6, 8);
                composerD = composerD;
                Unit unit4 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tk.o
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(vistaMoleculeTabModel, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit g(VistaMoleculeTabModel vistaMoleculeTabModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        e(vistaMoleculeTabModel, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Set<String> h(o1<Set<String>> o1Var) {
        return (Set) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(o1<Set<String>> o1Var, Set<String> set) {
        o1Var.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final VistaMoleculeTabModel vistaMoleculeTabModel, String str, String str2, String str3, f0 f0Var) {
        String notificationTextSingular;
        String text;
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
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
            if (ya.m.b(notificationTextSingular)) {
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
        d3.d0.d0(f0Var, sb.toString());
        d3.d0.A(f0Var, (String) null, new Function0() { // from class: tk.p
            public final Object invoke() {
                return Boolean.valueOf(q.k(vistaMoleculeTabModel));
            }
        }, 1, (Object) null);
        d3.d0.s0(f0Var, "vista-tab");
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
