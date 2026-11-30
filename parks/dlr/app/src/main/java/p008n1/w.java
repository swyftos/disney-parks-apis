package p008n1;

import androidx.collection.i1;
import androidx.collection.t0;
import androidx.collection.u0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.b;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a%\u0010\u0017\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c\"\b\b\u0000\u0010\u0019*\u00020\u0015\"\b\b\u0001\u0010\u001a*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\"\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a3\u0010)\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010*\u001a+\u0010-\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.\u001a#\u0010\u001a\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010/\u001a)\u00100\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0%2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00102\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105\u001a#\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001f*\u0002062\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:\u001a#\u0010=\u001a\u00020\u0003*\u00020;2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>\u001a+\u0010B\u001a\u00020\u0003*\u00020;2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u0003H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020\u0007H\u0000¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010H\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u0007H\u0000¢\u0006\u0004\bH\u0010I\u001a5\u0010R\u001a\u00020Q2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u000e2\f\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010OH\u0000¢\u0006\u0004\bR\u0010S\"\"\u0010X\u001a\u00020\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010T\u001a\u0004\bU\u0010\u0002\"\u0004\bV\u0010W\" \u0010]\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b@\u0010Y\u0012\u0004\b\\\u0010\r\u001a\u0004\bZ\u0010[\" \u0010a\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b^\u0010Y\u0012\u0004\b`\u0010\r\u001a\u0004\b_\u0010[\" \u0010e\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bb\u0010Y\u0012\u0004\bd\u0010\r\u001a\u0004\bc\u0010[\" \u0010i\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bf\u0010Y\u0012\u0004\bh\u0010\r\u001a\u0004\bg\u0010[\" \u0010l\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bj\u0010Y\u0012\u0004\bk\u0010\r\u001a\u0004\b\u0019\u0010[\" \u0010M\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bm\u0010Y\u0012\u0004\bo\u0010\r\u001a\u0004\bn\u0010[\"$\u0010t\u001a\u0012\u0012\u0004\u0012\u00020 0pj\b\u0012\u0004\u0012\u00020 `q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s\"\u0018\u0010w\u001a\u00020\u0003*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v\"\u0018\u0010z\u001a\u00020\u0000*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010y\"\u0018\u0010z\u001a\u00020\u0000*\u00020;8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|\"\u0019\u0010\u0080\u0001\u001a\u00020\u0015*\u00020}8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"", "P", "()Z", "", "key", "dirty1", "dirty2", "", "info", "", "Y", "(IIILjava/lang/String;)V", "X", "()V", "Ln1/d4;", "Ln1/p3;", "rememberManager", "S", "(Ln1/d4;Ln1/p3;)V", "x", "index", "", "data", "U", "(Ln1/d4;ILjava/lang/Object;)V", "K", "V", "initialCapacity", "Lp1/b;", "Q", "(I)Landroidx/collection/t0;", "", "Ln1/i1;", "location", "C", "(Ljava/util/List;I)I", "B", "", "Ln1/a3;", "scope", "instance", "M", "(Ljava/util/List;ILn1/a3;Ljava/lang/Object;)V", "start", "end", "D", "(Ljava/util/List;II)Ln1/i1;", "(Ljava/util/List;I)Ln1/i1;", "W", "(Ljava/util/List;II)V", "s", "(Z)I", "r", "(I)Z", "Ln1/a4;", "Ln1/b;", "anchor", "t", "(Ln1/a4;Ln1/b;)Ljava/util/List;", "Ln1/z3;", "root", "z", "(Ln1/z3;II)I", "a", "b", "common", "R", "(Ln1/z3;III)I", "message", "", "w", "(Ljava/lang/String;)Ljava/lang/Void;", "v", "(Ljava/lang/String;)V", "Ln1/p0;", "composition", "Ln1/x1;", "reference", "slots", "Ln1/d;", "applier", "Ln1/w1;", "A", "(Ln1/p0;Ln1/x1;Ln1/d4;Ln1/d;)Ln1/w1;", "Z", "E", "setComposeStackTraceEnabled", "(Z)V", "composeStackTraceEnabled", "Ljava/lang/Object;", "G", "()Ljava/lang/Object;", "getInvocation$annotations", "invocation", "c", "J", "getProvider$annotations", "provider", "d", "F", "getCompositionLocalMap$annotations", "compositionLocalMap", "e", "getProviderValues", "getProviderValues$annotations", "providerValues", "f", "getProviderMaps$annotations", "providerMaps", "g", "L", "getReference$annotations", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "h", "Ljava/util/Comparator;", "InvalidationLocationAscending", "I", "(Ln1/d4;)I", "nextGroup", "O", "(Ln1/d4;)Z", "isAfterFirstChild", "N", "(Ln1/z3;)Z", "Ln1/l1;", "H", "(Ln1/l1;)Ljava/lang/Object;", "joinedKey", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,5012:1\n4788#1,4:5014\n4802#1,4:5025\n4788#1,4:5029\n1#2:5013\n1#2:5037\n1#2:5045\n159#3,7:5018\n175#3,4:5033\n180#3,3:5038\n175#3,4:5041\n180#3,3:5046\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n4536#1:5014,4\n4807#1:5025,4\n4809#1:5029,4\n4899#1:5037\n4959#1:5045\n4652#1:5018,7\n4899#1:5033,4\n4899#1:5038,3\n4959#1:5041,4\n4959#1:5046,3\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Object f19830b = new OpaqueKey("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Object f19831c = new OpaqueKey("provider");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Object f19832d = new OpaqueKey("compositionLocalMap");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final Object f19833e = new OpaqueKey("providerValues");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final Object f19834f = new OpaqueKey("providers");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final Object f19835g = new OpaqueKey("reference");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final Comparator<i1> f19836h = new Comparator() { // from class: n1.t
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return w.d((i1) obj, (i1) obj2);
        }
    };

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"n1/w$a", "Ln1/c3;", "Ln1/a3;", "scope", "", "instance", "Ln1/j1;", "b", "(Ln1/a3;Ljava/lang/Object;)Ln1/j1;", "", "n", "(Ln1/a3;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements c3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p0 f19837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x1 f19838b;

        a(p0 p0Var, x1 x1Var) {
            this.f19837a = p0Var;
            this.f19838b = x1Var;
        }

        @Override // p008n1.c3
        public void a(Object value) {
        }

        @Override // p008n1.c3
        public j1 b(a3 scope, Object instance) {
            j1 j1VarB;
            p0 p0Var = this.f19837a;
            c3 c3Var = p0Var instanceof c3 ? (c3) p0Var : null;
            if (c3Var == null || (j1VarB = c3Var.b(scope, instance)) == null) {
                j1VarB = j1.IGNORED;
            }
            if (j1VarB != j1.IGNORED) {
                return j1VarB;
            }
            x1 x1Var = this.f19838b;
            x1Var.i(CollectionsKt.plus(x1Var.d(), TuplesKt.to(scope, instance)));
            return j1.SCHEDULED;
        }

        @Override // p008n1.c3
        public void n(a3 scope) {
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
    @NotNull
    public static final w1 A(@NotNull p0 p0Var, @NotNull x1 x1Var, @NotNull SlotWriter slotWriter, @Nullable d<?> dVar) {
        a4 a4Var = new a4();
        if (slotWriter.a0()) {
            a4Var.j();
        }
        if (slotWriter.Z()) {
            a4Var.i();
        }
        int currentGroup = slotWriter.getCurrentGroup();
        boolean z5 = false;
        int i6 = 0;
        boolean z6 = false;
        Object[] objArr = 0;
        int i7 = 1;
        int i8 = 1;
        int i9 = 1;
        boolean z7 = true;
        boolean z8 = true;
        int i10 = 1;
        if (dVar != null && slotWriter.F0(currentGroup) > 0) {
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
                dVar.j(objD0);
                dVar.b(iF0, iF1);
                dVar.k();
            }
        }
        SlotWriter slotWriterZ = a4Var.z();
        try {
            slotWriterZ.F();
            slotWriterZ.j1(126665345, x1Var.c());
            SlotWriter.v0(slotWriterZ, objArr == true ? 1 : 0, i7, null);
            slotWriterZ.o1(x1Var.getParameter());
            List<b> listC0 = slotWriter.C0(x1Var.getAnchor(), i10, slotWriterZ);
            slotWriterZ.Y0();
            slotWriterZ.R();
            slotWriterZ.S();
            slotWriterZ.J(z8);
            w1 w1Var = new w1(a4Var);
            a3.Companion companion = a3.INSTANCE;
            if (!companion.b(a4Var, listC0)) {
                return w1Var;
            }
            a aVar = new a(p0Var, x1Var);
            SlotWriter slotWriterZ2 = a4Var.z();
            try {
                companion.a(slotWriterZ2, listC0, aVar);
                Unit unit = Unit.INSTANCE;
                return w1Var;
            } finally {
                slotWriterZ2.J(z6);
            }
        } catch (Throwable th) {
            slotWriterZ.J(z5);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(List<i1> list, int i6) {
        int iC = C(list, i6);
        return iC < 0 ? -(iC + 1) : iC;
    }

    private static final int C(List<i1> list, int i6) {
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
    public static final i1 D(List<i1> list, int i6, int i7) {
        int iB = B(list, i6);
        if (iB >= list.size()) {
            return null;
        }
        i1 i1Var = list.get(iB);
        if (i1Var.getLocation() < i7) {
            return i1Var;
        }
        return null;
    }

    public static final boolean E() {
        return f19829a;
    }

    @NotNull
    public static final Object F() {
        return f19832d;
    }

    @NotNull
    public static final Object G() {
        return f19830b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object H(l1 l1Var) {
        return l1Var.getObjectKey() != null ? new JoinedKey(Integer.valueOf(l1Var.getKey()), l1Var.getObjectKey()) : Integer.valueOf(l1Var.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() + slotWriter.k0(slotWriter.getCurrentGroup());
    }

    @NotNull
    public static final Object J() {
        return f19831c;
    }

    @NotNull
    public static final Object K() {
        return f19834f;
    }

    @NotNull
    public static final Object L() {
        return f19835g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(List<i1> list, int i6, a3 a3Var, Object obj) {
        int iC = C(list, i6);
        if (iC < 0) {
            int i7 = -(iC + 1);
            if (!(obj instanceof s0)) {
                obj = null;
            }
            list.add(i7, new i1(a3Var, i6, obj));
            return;
        }
        i1 i1Var = list.get(iC);
        if (!(obj instanceof s0)) {
            i1Var.e(null);
            return;
        }
        Object objA = i1Var.getInstances();
        if (objA == null) {
            i1Var.e(obj);
        } else if (objA instanceof u0) {
            ((u0) objA).h(obj);
        } else {
            i1Var.e(i1.c(objA, obj));
        }
    }

    public static final boolean N(@NotNull SlotReader z3Var) {
        return z3Var.getCurrent() > z3Var.getParent() + 1;
    }

    public static final boolean O(@NotNull SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() > slotWriter.getParent() + 1;
    }

    public static final boolean P() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> t0<Object, Object> Q(int i6) {
        return b.d(new t0(i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int R(SlotReader z3Var, int i6, int i7, int i8) {
        if (i6 != i7) {
            if (i6 == i8 || i7 == i8) {
                return i8;
            }
            if (z3Var.Q(i6) == i7) {
                return i7;
            }
            if (z3Var.Q(i7) != i6) {
                if (z3Var.Q(i6) == z3Var.Q(i7)) {
                    return z3Var.Q(i6);
                }
                int iZ = z(z3Var, i6, i8);
                int iZ2 = z(z3Var, i7, i8);
                int i9 = iZ - iZ2;
                for (int i10 = 0; i10 < i9; i10++) {
                    i6 = z3Var.Q(i6);
                }
                int i11 = iZ2 - iZ;
                for (int i12 = 0; i12 < i11; i12++) {
                    i7 = z3Var.Q(i7);
                }
                while (i6 != i7) {
                    i6 = z3Var.Q(i6);
                    i7 = z3Var.Q(i7);
                }
                return i6;
            }
        }
        return i6;
    }

    public static final void S(@NotNull SlotWriter slotWriter, @NotNull final p3 p3Var) {
        slotWriter.W(slotWriter.getCurrentGroup(), new Function2() { // from class: n1.u
            public final Object invoke(Object obj, Object obj2) {
                return w.T(p3Var, ((Integer) obj).intValue(), obj2);
            }
        });
        slotWriter.O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(p3 p3Var, int i6, Object obj) {
        if (obj instanceof i) {
            p3Var.a((i) obj);
        }
        if (obj instanceof r3) {
            p3Var.h((r3) obj);
        }
        if (obj instanceof a3) {
            ((a3) obj).A();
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
    public static final i1 V(List<i1> list, int i6) {
        int iC = C(list, i6);
        if (iC >= 0) {
            return list.remove(iC);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(List<i1> list, int i6, int i7) {
        int iB = B(list, i6);
        while (iB < list.size() && list.get(iB).getLocation() < i7) {
            list.remove(iB);
        }
    }

    public static final void X() {
    }

    public static final void Y(int i6, int i7, int i8, @NotNull String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(i1 i1Var, i1 i1Var2) {
        return Intrinsics.compare(i1Var.getLocation(), i1Var2.getLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(int i6) {
        return i6 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(boolean z5) {
        return z5 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> t(a4 a4Var, b bVar) {
        ArrayList arrayList = new ArrayList();
        SlotReader z3VarY = a4Var.y();
        try {
            u(z3VarY, arrayList, a4Var.e(bVar));
            Unit unit = Unit.INSTANCE;
            return arrayList;
        } finally {
            z3VarY.d();
        }
    }

    private static final void u(SlotReader z3Var, List<Object> list, int i6) {
        if (z3Var.K(i6)) {
            list.add(z3Var.M(i6));
            return;
        }
        int iF = i6 + 1;
        int iF2 = i6 + z3Var.F(i6);
        while (iF < iF2) {
            u(z3Var, list, iF);
            iF += z3Var.F(iF);
        }
    }

    public static final void v(@NotNull String str) {
        throw new k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    @NotNull
    public static final Void w(@NotNull String str) {
        throw new k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void x(@NotNull final SlotWriter slotWriter, @NotNull final p3 p3Var) {
        slotWriter.W(slotWriter.getCurrentGroup(), new Function2() { // from class: n1.v
            public final Object invoke(Object obj, Object obj2) {
                return w.y(p3Var, slotWriter, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(p3 p3Var, SlotWriter slotWriter, int i6, Object obj) {
        if (obj instanceof i) {
            p3Var.e((i) obj);
        } else if (obj instanceof r3) {
            r3 r3Var = (r3) obj;
            if (!(r3Var.getWrapped() instanceof u3)) {
                U(slotWriter, i6, obj);
                p3Var.h(r3Var);
            }
        } else if (obj instanceof a3) {
            U(slotWriter, i6, obj);
            ((a3) obj).A();
        }
        return Unit.INSTANCE;
    }

    private static final int z(SlotReader z3Var, int i6, int i7) {
        int i8 = 0;
        while (i6 > 0 && i6 != i7) {
            i6 = z3Var.Q(i6);
            i8++;
        }
        return i8;
    }
}
