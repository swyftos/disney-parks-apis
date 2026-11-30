package androidx.compose.runtime;

import androidx.collection.i1;
import androidx.collection.t0;
import androidx.collection.u0;
import androidx.compose.runtime.d;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.JoinedKey;
import p008k1.OpaqueKey;
import p008k1.b3;
import p008k1.j1;
import p008k1.k1;
import p008k1.l2;
import p008k1.w0;
import p008k1.w2;
import p008k1.y0;
import p008k1.y2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a%\u0010\u0017\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c\"\b\b\u0000\u0010\u0019*\u00020\u0015\"\b\b\u0001\u0010\u001a*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\"\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a3\u0010)\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010*\u001a+\u0010-\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.\u001a#\u0010\u001a\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010/\u001a)\u00100\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00102\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105\u001a#\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001f*\u0002062\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:\u001a#\u0010=\u001a\u00020\u0003*\u00020;2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>\u001a+\u0010B\u001a\u00020\u0003*\u00020;2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0003H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020\u0007H\u0000¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010H\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u0007H\u0000¢\u0006\u0004\bH\u0010I\u001a5\u0010R\u001a\u00020Q2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u000e2\f\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010OH\u0000¢\u0006\u0004\bR\u0010S\"\"\u0010X\u001a\u00020\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010T\u001a\u0004\bU\u0010\u0002\"\u0004\bV\u0010W\" \u0010]\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b@\u0010Y\u0012\u0004\b\\\u0010\r\u001a\u0004\bZ\u0010[\" \u0010a\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b^\u0010Y\u0012\u0004\b`\u0010\r\u001a\u0004\b_\u0010[\" \u0010e\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bb\u0010Y\u0012\u0004\bd\u0010\r\u001a\u0004\bc\u0010[\" \u0010i\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bf\u0010Y\u0012\u0004\bh\u0010\r\u001a\u0004\bg\u0010[\" \u0010l\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bj\u0010Y\u0012\u0004\bk\u0010\r\u001a\u0004\b\u0019\u0010[\" \u0010M\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bm\u0010Y\u0012\u0004\bo\u0010\r\u001a\u0004\bn\u0010[\"$\u0010t\u001a\u0012\u0012\u0004\u0012\u00020 0pj\b\u0012\u0004\u0012\u00020 `q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s\"\u0018\u0010w\u001a\u00020\u0003*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v\"\u0018\u0010z\u001a\u00020\u0000*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010y\"\u0018\u0010z\u001a\u00020\u0000*\u00020;8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|\"\u0019\u0010\u0080\u0001\u001a\u00020\u0015*\u00020}8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"", "P", "()Z", "", "key", "dirty1", "dirty2", "", "info", "", "Y", "(IIILjava/lang/String;)V", "X", "()V", "Landroidx/compose/runtime/v;", "Lk1/w2;", "rememberManager", "S", "(Landroidx/compose/runtime/v;Lk1/w2;)V", "x", "index", "", "data", "U", "(Landroidx/compose/runtime/v;ILjava/lang/Object;)V", "K", "V", "initialCapacity", "Lm1/b;", "Q", "(I)Landroidx/collection/t0;", "", "Landroidx/compose/runtime/l;", "location", "C", "(Ljava/util/List;I)I", "B", "", "Landroidx/compose/runtime/p;", "scope", "instance", "M", "(Ljava/util/List;ILandroidx/compose/runtime/p;Ljava/lang/Object;)V", "start", "end", "D", "(Ljava/util/List;II)Landroidx/compose/runtime/l;", "(Ljava/util/List;I)Landroidx/compose/runtime/l;", "W", "(Ljava/util/List;II)V", "s", "(Z)I", "r", "(I)Z", "Landroidx/compose/runtime/t;", "Lk1/b;", "anchor", "t", "(Landroidx/compose/runtime/t;Lk1/b;)Ljava/util/List;", "Landroidx/compose/runtime/s;", "root", "z", "(Landroidx/compose/runtime/s;II)I", "a", "b", "common", "R", "(Landroidx/compose/runtime/s;III)I", "message", "", "w", "(Ljava/lang/String;)Ljava/lang/Void;", "v", "(Ljava/lang/String;)V", "Lk1/j0;", "composition", "Lk1/k1;", "reference", "slots", "Lk1/c;", "applier", "Lk1/j1;", "A", "(Lk1/j0;Lk1/k1;Landroidx/compose/runtime/v;Lk1/c;)Lk1/j1;", "Z", "E", "setComposeStackTraceEnabled", "(Z)V", "composeStackTraceEnabled", "Ljava/lang/Object;", "G", "()Ljava/lang/Object;", "getInvocation$annotations", "invocation", "c", "J", "getProvider$annotations", "provider", "d", "F", "getCompositionLocalMap$annotations", "compositionLocalMap", "e", "getProviderValues", "getProviderValues$annotations", "providerValues", "f", "getProviderMaps$annotations", "providerMaps", "g", "L", "getReference$annotations", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "h", "Ljava/util/Comparator;", "InvalidationLocationAscending", "I", "(Landroidx/compose/runtime/v;)I", "nextGroup", "O", "(Landroidx/compose/runtime/v;)Z", "isAfterFirstChild", "N", "(Landroidx/compose/runtime/s;)Z", "Lk1/y0;", "H", "(Lk1/y0;)Ljava/lang/Object;", "joinedKey", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,5012:1\n4788#1,4:5014\n4802#1,4:5025\n4788#1,4:5029\n1#2:5013\n1#2:5037\n1#2:5045\n159#3,7:5018\n175#3,4:5033\n180#3,3:5038\n175#3,4:5041\n180#3,3:5046\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n4536#1:5014,4\n4807#1:5025,4\n4809#1:5029,4\n4899#1:5037\n4959#1:5045\n4652#1:5018,7\n4899#1:5033,4\n4899#1:5038,3\n4959#1:5041,4\n4959#1:5046,3\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f4568b = new OpaqueKey("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f4569c = new OpaqueKey("provider");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f4570d = new OpaqueKey("compositionLocalMap");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f4571e = new OpaqueKey("providerValues");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f4572f = new OpaqueKey("providers");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f4573g = new OpaqueKey("reference");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<l> f4574h = new Comparator() { // from class: androidx.compose.runtime.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d.d((l) obj, (l) obj2);
        }
    };

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/runtime/d$a", "Lk1/l2;", "Landroidx/compose/runtime/p;", "scope", "", "instance", "Lk1/w0;", "r", "(Landroidx/compose/runtime/p;Ljava/lang/Object;)Lk1/w0;", "", "f", "(Landroidx/compose/runtime/p;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements l2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p008k1.j0 f4575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k1 f4576b;

        a(p008k1.j0 j0Var, k1 k1Var) {
            this.f4575a = j0Var;
            this.f4576b = k1Var;
        }

        @Override // p008k1.l2
        public void a(Object value) {
        }

        @Override // p008k1.l2
        public void f(p scope) {
        }

        @Override // p008k1.l2
        public w0 r(p scope, Object instance) {
            w0 w0VarR;
            p008k1.j0 j0Var = this.f4575a;
            l2 l2Var = j0Var instanceof l2 ? (l2) j0Var : null;
            if (l2Var == null || (w0VarR = l2Var.r(scope, instance)) == null) {
                w0VarR = w0.IGNORED;
            }
            if (w0VarR != w0.IGNORED) {
                return w0VarR;
            }
            k1 k1Var = this.f4576b;
            k1Var.i(CollectionsKt.plus(k1Var.d(), TuplesKt.to(scope, instance)));
            return w0.SCHEDULED;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final j1 A(p008k1.j0 j0Var, k1 k1Var, SlotWriter slotWriter, p008k1.c<?> cVar) {
        t tVar = new t();
        if (slotWriter.a0()) {
            tVar.i();
        }
        if (slotWriter.Z()) {
            tVar.h();
        }
        int currentGroup = slotWriter.getCurrentGroup();
        boolean z6 = false;
        int i6 = 0;
        boolean z7 = false;
        Object[] objArr = 0;
        int i7 = 1;
        int i8 = 1;
        int i9 = 1;
        boolean z8 = true;
        boolean z9 = true;
        int i10 = 1;
        if (cVar != null && slotWriter.F0(currentGroup) > 0) {
            int parent = slotWriter.getParent();
            while (parent > 0 && !slotWriter.t0(parent)) {
                parent = slotWriter.H0(parent);
            }
            if (parent >= 0 && slotWriter.t0(parent)) {
                Object objD0 = slotWriter.D0(parent);
                int i11 = parent + 1;
                int iK0 = parent + slotWriter.k0(parent);
                int iF0 = i6;
                while (i11 < iK0) {
                    int iK1 = slotWriter.k0(i11) + i11;
                    if (iK1 > currentGroup) {
                        break;
                    }
                    iF0 += slotWriter.t0(i11) ? i8 : slotWriter.F0(i11);
                    i11 = iK1;
                }
                int iF1 = slotWriter.t0(currentGroup) ? i9 : slotWriter.F0(currentGroup);
                cVar.j(objD0);
                cVar.b(iF0, iF1);
                cVar.k();
            }
        }
        SlotWriter slotWriterA = tVar.A();
        try {
            slotWriterA.F();
            slotWriterA.j1(126665345, k1Var.c());
            SlotWriter.v0(slotWriterA, objArr == true ? 1 : 0, i7, null);
            slotWriterA.o1(k1Var.getParameter());
            List<p008k1.b> listC0 = slotWriter.C0(k1Var.getAnchor(), i10, slotWriterA);
            slotWriterA.Y0();
            slotWriterA.R();
            slotWriterA.S();
            slotWriterA.J(z9);
            j1 j1Var = new j1(tVar);
            p.Companion companion = p.INSTANCE;
            if (!companion.b(tVar, listC0)) {
                return j1Var;
            }
            a aVar = new a(j0Var, k1Var);
            SlotWriter slotWriterA2 = tVar.A();
            try {
                companion.a(slotWriterA2, listC0, aVar);
                Unit unit = Unit.INSTANCE;
                return j1Var;
            } finally {
                slotWriterA2.J(z7);
            }
        } catch (Throwable th) {
            slotWriterA.J(z6);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(List<l> list, int i6) {
        int iC = C(list, i6);
        return iC < 0 ? -(iC + 1) : iC;
    }

    private static final int C(List<l> list, int i6) {
        int size = list.size() - 1;
        int i7 = 0;
        while (i7 <= size) {
            int i8 = (i7 + size) >>> 1;
            int iCompare = Intrinsics.compare(list.get(i8).getLocation(), i6);
            if (iCompare < 0) {
                i7 = i8 + 1;
            } else {
                if (iCompare <= 0) {
                    return i8;
                }
                size = i8 - 1;
            }
        }
        return -(i7 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l D(List<l> list, int i6, int i7) {
        int iB = B(list, i6);
        if (iB >= list.size()) {
            return null;
        }
        l lVar = list.get(iB);
        if (lVar.getLocation() < i7) {
            return lVar;
        }
        return null;
    }

    public static final boolean E() {
        return f4567a;
    }

    public static final Object F() {
        return f4570d;
    }

    public static final Object G() {
        return f4568b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object H(y0 y0Var) {
        return y0Var.getObjectKey() != null ? new JoinedKey(Integer.valueOf(y0Var.getKey()), y0Var.getObjectKey()) : Integer.valueOf(y0Var.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() + slotWriter.k0(slotWriter.getCurrentGroup());
    }

    public static final Object J() {
        return f4569c;
    }

    public static final Object K() {
        return f4572f;
    }

    public static final Object L() {
        return f4573g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(List<l> list, int i6, p pVar, Object obj) {
        int iC = C(list, i6);
        if (iC < 0) {
            int i7 = -(iC + 1);
            if (!(obj instanceof h)) {
                obj = null;
            }
            list.add(i7, new l(pVar, i6, obj));
            return;
        }
        l lVar = list.get(iC);
        if (!(obj instanceof h)) {
            lVar.e(null);
            return;
        }
        Object objA = lVar.getInstances();
        if (objA == null) {
            lVar.e(obj);
        } else if (objA instanceof u0) {
            ((u0) objA).h(obj);
        } else {
            lVar.e(i1.c(objA, obj));
        }
    }

    public static final boolean N(SlotReader sVar) {
        return sVar.getCurrent() > sVar.getParent() + 1;
    }

    public static final boolean O(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() > slotWriter.getParent() + 1;
    }

    public static final boolean P() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> t0<Object, Object> Q(int i6) {
        return m1.b.d(new t0(i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int R(SlotReader sVar, int i6, int i7, int i8) {
        if (i6 != i7) {
            if (i6 == i8 || i7 == i8) {
                return i8;
            }
            if (sVar.Q(i6) == i7) {
                return i7;
            }
            if (sVar.Q(i7) != i6) {
                if (sVar.Q(i6) == sVar.Q(i7)) {
                    return sVar.Q(i6);
                }
                int iZ = z(sVar, i6, i8);
                int iZ2 = z(sVar, i7, i8);
                int i9 = iZ - iZ2;
                for (int i10 = 0; i10 < i9; i10++) {
                    i6 = sVar.Q(i6);
                }
                int i11 = iZ2 - iZ;
                for (int i12 = 0; i12 < i11; i12++) {
                    i7 = sVar.Q(i7);
                }
                while (i6 != i7) {
                    i6 = sVar.Q(i6);
                    i7 = sVar.Q(i7);
                }
                return i6;
            }
        }
        return i6;
    }

    public static final void S(SlotWriter slotWriter, final w2 w2Var) {
        slotWriter.W(slotWriter.getCurrentGroup(), new Function2() { // from class: k1.q
            public final Object invoke(Object obj, Object obj2) {
                return d.T(w2Var, ((Integer) obj).intValue(), obj2);
            }
        });
        slotWriter.O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(w2 w2Var, int i6, Object obj) {
        if (obj instanceof p008k1.h) {
            w2Var.d((p008k1.h) obj);
        }
        if (obj instanceof y2) {
            w2Var.e((y2) obj);
        }
        if (obj instanceof p) {
            ((p) obj).A();
        }
        return Unit.INSTANCE;
    }

    private static final void U(SlotWriter slotWriter, int i6, Object obj) {
        Object objH = slotWriter.H(i6);
        if (obj == objH) {
            return;
        }
        v("Slot table is out of sync (expected " + obj + ", got " + objH + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l V(List<l> list, int i6) {
        int iC = C(list, i6);
        if (iC >= 0) {
            return list.remove(iC);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(List<l> list, int i6, int i7) {
        int iB = B(list, i6);
        while (iB < list.size() && list.get(iB).getLocation() < i7) {
            list.remove(iB);
        }
    }

    public static final void X() {
    }

    public static final void Y(int i6, int i7, int i8, String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(l lVar, l lVar2) {
        return Intrinsics.compare(lVar.getLocation(), lVar2.getLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(int i6) {
        return i6 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(boolean z6) {
        return z6 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> t(t tVar, p008k1.b bVar) {
        ArrayList arrayList = new ArrayList();
        SlotReader sVarZ = tVar.z();
        try {
            u(sVarZ, arrayList, tVar.d(bVar));
            Unit unit = Unit.INSTANCE;
            return arrayList;
        } finally {
            sVarZ.d();
        }
    }

    private static final void u(SlotReader sVar, List<Object> list, int i6) {
        if (sVar.K(i6)) {
            list.add(sVar.M(i6));
            return;
        }
        int iF = i6 + 1;
        int iF2 = i6 + sVar.F(i6);
        while (iF < iF2) {
            u(sVar, list, iF);
            iF += sVar.F(iF);
        }
    }

    public static final void v(String str) {
        throw new p008k1.j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void w(String str) {
        throw new p008k1.j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void x(final SlotWriter slotWriter, final w2 w2Var) {
        slotWriter.W(slotWriter.getCurrentGroup(), new Function2() { // from class: k1.r
            public final Object invoke(Object obj, Object obj2) {
                return d.y(w2Var, slotWriter, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(w2 w2Var, SlotWriter slotWriter, int i6, Object obj) {
        if (obj instanceof p008k1.h) {
            w2Var.b((p008k1.h) obj);
        } else if (obj instanceof y2) {
            y2 y2Var = (y2) obj;
            if (!(y2Var.getWrapped() instanceof b3)) {
                U(slotWriter, i6, obj);
                w2Var.e(y2Var);
            }
        } else if (obj instanceof p) {
            U(slotWriter, i6, obj);
            ((p) obj).A();
        }
        return Unit.INSTANCE;
    }

    private static final int z(SlotReader sVar, int i6, int i7) {
        int i8 = 0;
        while (i6 > 0 && i6 != i7) {
            i6 = sVar.Q(i6);
            i8++;
        }
        return i8;
    }
}
