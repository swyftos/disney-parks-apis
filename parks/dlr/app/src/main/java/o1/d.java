package o1;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotWriter;
import p008n1.a3;
import p008n1.a4;
import p008n1.c3;
import p008n1.g2;
import p008n1.p0;
import p008n1.p3;
import p008n1.r3;
import p008n1.w1;
import p008n1.x1;
import v1.IntRef;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:% !\"\u0016#$%&'\u0011()*+,-./0123456789:\u001d;<\u001b\u001e=>\u0014B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u0011\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0016\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH$¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019\u0082\u0001$?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`ab¨\u0006c"}, d2 = {"Lo1/d;", "", "", "ints", "objects", "<init>", "(II)V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "b", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "Ln1/b;", "c", "(Lo1/e;Ln1/d4;)Ln1/b;", "a", "", "toString", "()Ljava/lang/String;", "I", "d", "()I", "f", "e", "name", "t", "j0", "h", "b0", "w", "x", "d0", "l", "e0", "i0", "f0", "g0", "n", "m", "y", "r", "j", "c0", "i", "k0", "h0", "z", "s", "p", "q", "o", "u", "a0", "g", "k", "v", "Lo1/d$a;", "Lo1/d$b;", "Lo1/d$c;", "Lo1/d$d;", "Lo1/d$e;", "Lo1/d$f;", "Lo1/d$g;", "Lo1/d$h;", "Lo1/d$i;", "Lo1/d$j;", "Lo1/d$k;", "Lo1/d$l;", "Lo1/d$m;", "Lo1/d$n;", "Lo1/d$o;", "Lo1/d$p;", "Lo1/d$q;", "Lo1/d$r;", "Lo1/d$s;", "Lo1/d$u;", "Lo1/d$v;", "Lo1/d$w;", "Lo1/d$x;", "Lo1/d$y;", "Lo1/d$z;", "Lo1/d$a0;", "Lo1/d$b0;", "Lo1/d$c0;", "Lo1/d$d0;", "Lo1/d$e0;", "Lo1/d$f0;", "Lo1/d$g0;", "Lo1/d$h0;", "Lo1/d$i0;", "Lo1/d$j0;", "Lo1/d$k0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation\n+ 2 Operation.kt\nandroidx/compose/runtime/changelist/OperationKt\n*L\n1#1,1151:1\n1104#2,6:1152\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation\n*L\n61#1:1152,6\n*E\n"})
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int ints;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int objects;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$a;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n*L\n1#1,1151:1\n131#1:1152\n131#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy\n*L\n135#1:1152\n145#1:1153\n*E\n"})
    public static final class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f20164c = new a();

        private a() {
            super(1, 0, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.A(eVar.getInt(0));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$a0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a0 f20165c = new a0();

        /* JADX WARN: Illegal instructions before constructor call */
        private a0() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.R0();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$b;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n*L\n1#1,1151:1\n257#1:1152\n260#1:1153\n257#1:1154\n260#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$AppendValue\n*L\n264#1:1152\n265#1:1153\n275#1:1154\n276#1:1155\n*E\n"})
    public static final class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f20166c = new b();

        private b() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(0));
            Object objA = eVar.a(t.a(1));
            if (objA instanceof r3) {
                p3Var.f((r3) objA);
            }
            slotWriter.D(bVar, objA);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$b0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n*L\n1#1,1151:1\n154#1:1152\n154#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$SideEffect\n*L\n158#1:1152\n168#1:1153\n*E\n"})
    public static final class b0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b0 f20167c = new b0();

        /* JADX WARN: Illegal instructions before constructor call */
        private b0() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p3Var.b((Function0) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$c;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n1#1,1151:1\n981#1:1152\n984#1:1153\n984#1:1154\n981#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ApplyChangeList\n*L\n988#1:1152\n989#1:1153\n999#1:1154\n1001#1:1155\n*E\n"})
    public static final class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c f20168c = new c();

        private c() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            IntRef intRef = (IntRef) eVar.a(t.a(1));
            int element = intRef != null ? intRef.getElement() : 0;
            o1.a aVar = (o1.a) eVar.a(t.a(0));
            if (element > 0) {
                dVar = new g2(dVar, element);
            }
            aVar.b(dVar, slotWriter, p3Var, fVar != null ? o1.h.k(fVar, slotWriter) : null);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$c0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final c0 f20169c = new c0();

        /* JADX WARN: Illegal instructions before constructor call */
        private c0() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.Z0();
        }
    }

    /* JADX INFO: renamed from: o1.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$d;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,1151:1\n840#1:1152\n843#1:1153\n840#1:1154\n843#1:1155\n64#2,5:1156\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation\n*L\n847#1:1152\n848#1:1153\n858#1:1154\n859#1:1155\n861#1:1156,5\n*E\n"})
    public static final class C0238d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0238d f20170c = new C0238d();

        private C0238d() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            int element = ((IntRef) eVar.a(t.a(0))).getElement();
            List list = (List) eVar.a(t.a(1));
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = list.get(i6);
                Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i7 = element + i6;
                dVar.i(i7, obj);
                dVar.h(i7, obj);
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$d0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$StartResumingScope\n*L\n1#1,1151:1\n215#1:1152\n215#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$StartResumingScope\n*L\n219#1:1152\n229#1:1153\n*E\n"})
    public static final class d0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final d0 f20171c = new d0();

        /* JADX WARN: Illegal instructions before constructor call */
        private d0() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p3Var.d((a3) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$e;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n1#1,1151:1\n872#1:1152\n875#1:1153\n878#1:1154\n881#1:1155\n878#1:1156\n881#1:1157\n875#1:1158\n872#1:1159\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation\n*L\n885#1:1152\n886#1:1153\n887#1:1154\n888#1:1155\n898#1:1156\n899#1:1157\n900#1:1158\n903#1:1159\n*E\n"})
    public static final class e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final e f20172c = new e();

        private e() {
            super(0, 4, 1, null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) throws KotlinNothingValueException {
            x1 x1Var = (x1) eVar.a(t.a(2));
            x1 x1Var2 = (x1) eVar.a(t.a(3));
            p008n1.y yVar = (p008n1.y) eVar.a(t.a(1));
            w1 w1VarP = (w1) eVar.a(t.a(0));
            if (w1VarP == null && (w1VarP = yVar.p(x1Var)) == null) {
                p008n1.w.w("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
            List<p008n1.b> listA0 = slotWriter.A0(1, w1VarP.getSlotTable(), 2);
            a3.Companion companion = a3.INSTANCE;
            p0 composition = x1Var2.getComposition();
            Intrinsics.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
            companion.a(slotWriter, listA0, (c3) composition);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$e0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n*L\n1#1,1151:1\n286#1:1152\n286#1:1153\n1695#2,6:1154\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$TrimParentValues\n*L\n290#1:1152\n300#1:1153\n301#1:1154,6\n*E\n"})
    public static final class e0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final e0 f20173c = new e0();

        private e0() {
            super(1, 0, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            int i6 = eVar.getInt(0);
            int parent = slotWriter.getParent();
            int iF1 = slotWriter.f1(parent);
            int iE1 = slotWriter.e1(parent);
            for (int iMax = Math.max(iF1, iE1 - i6); iMax < iE1; iMax++) {
                Object obj = slotWriter.slots[slotWriter.P(iMax)];
                if (obj instanceof r3) {
                    p3Var.h((r3) obj);
                } else if (obj instanceof a3) {
                    ((a3) obj).A();
                }
            }
            slotWriter.m1(i6);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$f;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final f f20174c = new f();

        /* JADX WARN: Illegal instructions before constructor call */
        private f() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p008n1.w.x(slotWriter, p3Var);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$f0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n*L\n1#1,1151:1\n360#1:1152\n354#1:1153\n357#1:1154\n354#1:1155\n357#1:1156\n360#1:1157\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue\n*L\n364#1:1152\n370#1:1153\n371#1:1154\n381#1:1155\n382#1:1156\n383#1:1157\n*E\n"})
    public static final class f0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final f0 f20175c = new f0();

        private f0() {
            super(1, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            Object objA = eVar.a(t.a(0));
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(1));
            int i6 = eVar.getInt(0);
            if (objA instanceof r3) {
                p3Var.f((r3) objA);
            }
            Object objV0 = slotWriter.V0(slotWriter.C(bVar), i6, objA);
            if (objV0 instanceof r3) {
                p3Var.h((r3) objV0);
            } else if (objV0 instanceof a3) {
                ((a3) objV0).A();
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$g;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n1#1,1151:1\n807#1:1152\n810#1:1153\n807#1:1154\n810#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex\n*L\n814#1:1152\n815#1:1153\n825#1:1154\n830#1:1155\n*E\n"})
    public static final class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final g f20176c = new g();

        private g() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            IntRef intRef = (IntRef) eVar.a(t.a(0));
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(1));
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            intRef.b(o1.h.i(slotWriter, bVar, dVar));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$g0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n*L\n1#1,1151:1\n402#1:1152\n402#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateAuxData\n*L\n406#1:1152\n416#1:1153\n*E\n"})
    public static final class g0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final g0 f20177c = new g0();

        /* JADX WARN: Illegal instructions before constructor call */
        private g0() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.q1(eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$h;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n*L\n1#1,1151:1\n107#1:1152\n107#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Downs\n*L\n111#1:1152\n122#1:1153\n*E\n"})
    public static final class h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final h f20178c = new h();

        /* JADX WARN: Illegal instructions before constructor call */
        private h() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) eVar.a(t.a(0))) {
                dVar.j(obj);
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$h0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n1#1,1151:1\n544#1:1152\n547#1:1153\n544#1:1154\n547#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n551#1:1152\n552#1:1153\n562#1:1154\n563#1:1155\n*E\n"})
    public static final class h0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final h0 f20179c = new h0();

        private h0() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            dVar.g((Function2) eVar.a(t.a(1)), eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$i;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n*L\n1#1,1151:1\n506#1:1152\n509#1:1153\n506#1:1154\n509#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndCompositionScope\n*L\n513#1:1152\n514#1:1153\n524#1:1154\n525#1:1155\n*E\n"})
    public static final class i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final i f20180c = new i();

        private i() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            ((Function1) eVar.a(t.a(0))).invoke((p008n1.x) eVar.a(t.a(1)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$i0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n*L\n1#1,1151:1\n318#1:1152\n315#1:1153\n315#1:1154\n318#1:1155\n1628#2:1156\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateValue\n*L\n322#1:1152\n328#1:1153\n338#1:1154\n339#1:1155\n343#1:1156\n*E\n"})
    public static final class i0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final i0 f20181c = new i0();

        /* JADX WARN: Illegal instructions before constructor call */
        private i0() {
            int i6 = 1;
            super(i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            Object objA = eVar.a(t.a(0));
            int i6 = eVar.getInt(0);
            if (objA instanceof r3) {
                p3Var.f((r3) objA);
            }
            Object objV0 = slotWriter.V0(slotWriter.getCurrentGroup(), i6, objA);
            if (objV0 instanceof r3) {
                p3Var.h((r3) objV0);
            } else if (objV0 instanceof a3) {
                ((a3) objV0).A();
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$j;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final j f20182c = new j();

        /* JADX WARN: Illegal instructions before constructor call */
        private j() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.R();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$j0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1151:1\n87#1:1152\n87#1:1153\n1#2:1154\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Ups\n*L\n91#1:1152\n101#1:1153\n*E\n"})
    public static final class j0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final j0 f20183c = new j0();

        private j0() {
            super(1, 0, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            int i6 = eVar.getInt(0);
            for (int i7 = 0; i7 < i6; i7++) {
                dVar.k();
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$k;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final k f20184c = new k();

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            o1.h.j(slotWriter, dVar, 0);
            slotWriter.R();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$k0;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class k0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final k0 f20185c = new k0();

        /* JADX WARN: Illegal instructions before constructor call */
        private k0() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            dVar.d();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$l;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndResumingScope\n*L\n1#1,1151:1\n236#1:1152\n236#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EndResumingScope\n*L\n240#1:1152\n250#1:1153\n*E\n"})
    public static final class l extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final l f20186c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p3Var.c((a3) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$m;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n*L\n1#1,1151:1\n433#1:1152\n433#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$EnsureGroupStarted\n*L\n437#1:1152\n447#1:1153\n*E\n"})
    public static final class m extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final m f20187c = new m();

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.U((p008n1.b) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$n;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final n f20188c = new n();

        /* JADX WARN: Illegal instructions before constructor call */
        private n() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.T(0);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\u00020\u0010*\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo1/d$o;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d4;", "slots", "Ln1/b;", "c", "(Lo1/e;Ln1/d4;)Ln1/b;", "Ln1/d;", "applier", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n*L\n1#1,1151:1\n704#1:1152\n701#1:1153\n707#1:1154\n707#1:1155\n701#1:1156\n707#1:1157\n704#1:1158\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n*L\n711#1:1152\n717#1:1153\n718#1:1154\n723#1:1155\n731#1:1156\n732#1:1157\n733#1:1158\n*E\n"})
    public static final class o extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final o f20189c = new o();

        private o() {
            super(1, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            Object objInvoke = ((Function0) eVar.a(t.a(0))).invoke();
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(1));
            int i6 = eVar.getInt(0);
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            slotWriter.v1(bVar, objInvoke);
            dVar.h(i6, objInvoke);
            dVar.j(objInvoke);
        }

        @Override // o1.d
        @Nullable
        protected p008n1.b c(@NotNull o1.e eVar, @NotNull SlotWriter slotWriter) {
            return (p008n1.b) eVar.a(t.a(1));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$p;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n*L\n1#1,1151:1\n622#1:1152\n625#1:1153\n625#1:1154\n622#1:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlots\n*L\n629#1:1152\n630#1:1153\n640#1:1154\n641#1:1155\n*E\n"})
    public static final class p extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final p f20190c = new p();

        private p() {
            super(0, 2, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            a4 a4Var = (a4) eVar.a(t.a(1));
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(0));
            slotWriter.F();
            slotWriter.x0(a4Var, bVar.d(a4Var), false);
            slotWriter.S();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$q;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1151:1\n655#1:1152\n658#1:1153\n661#1:1154\n658#1:1155\n655#1:1156\n661#1:1157\n175#2,4:1158\n180#2,3:1163\n1#3:1162\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups\n*L\n665#1:1152\n666#1:1153\n667#1:1154\n677#1:1155\n678#1:1156\n679#1:1157\n681#1:1158,4\n681#1:1163,3\n681#1:1162\n*E\n"})
    public static final class q extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final q f20191c = new q();

        private q() {
            super(0, 3, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            o1.f fVarK;
            a4 a4Var = (a4) eVar.a(t.a(1));
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(0));
            o1.c cVar = (o1.c) eVar.a(t.a(2));
            SlotWriter slotWriterZ = a4Var.z();
            if (fVar != null) {
                try {
                    fVarK = o1.h.k(fVar, slotWriter);
                } catch (Throwable th) {
                    slotWriterZ.J(false);
                    throw th;
                }
            } else {
                fVarK = null;
            }
            cVar.d(dVar, slotWriterZ, p3Var, fVarK);
            Unit unit = Unit.INSTANCE;
            slotWriterZ.J(true);
            slotWriter.F();
            slotWriter.x0(a4Var, bVar.d(a4Var), false);
            slotWriter.S();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$r;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n*L\n1#1,1151:1\n464#1:1152\n464#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveCurrentGroup\n*L\n468#1:1152\n478#1:1153\n*E\n"})
    public static final class r extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final r f20192c = new r();

        private r() {
            super(1, 0, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            slotWriter.y0(eVar.getInt(0));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$s;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n*L\n1#1,1151:1\n594#1:1152\n597#1:1153\n600#1:1154\n594#1,7:1155\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$MoveNode\n*L\n604#1:1152\n605#1:1153\n606#1:1154\n616#1:1155,7\n*E\n"})
    public static final class s extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final s f20193c = new s();

        private s() {
            super(3, 0, 2, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            dVar.f(eVar.getInt(0), eVar.getInt(1), eVar.getInt(2));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0007"}, d2 = {"Lo1/d$t;", "T", "", "", "offset", "a", "(I)I", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @JvmInline
    public static final class t<T> {
        public static <T> int a(int i6) {
            return i6;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\u00020\u0010*\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo1/d$u;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d4;", "slots", "Ln1/b;", "c", "(Lo1/e;Ln1/d4;)Ln1/b;", "Ln1/d;", "applier", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n*L\n1#1,1151:1\n744#1:1152\n747#1:1153\n747#1:1154\n747#1:1155\n744#1:1156\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n*L\n751#1:1152\n757#1:1153\n762#1:1154\n770#1:1155\n771#1:1156\n*E\n"})
    public static final class u extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final u f20194c = new u();

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i6 = 1;
            super(i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p008n1.b bVar = (p008n1.b) eVar.a(t.a(0));
            int i6 = eVar.getInt(0);
            dVar.k();
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            dVar.i(i6, slotWriter.E0(bVar));
        }

        @Override // o1.d
        @Nullable
        protected p008n1.b c(@NotNull o1.e eVar, @NotNull SlotWriter slotWriter) {
            return (p008n1.b) eVar.a(t.a(0));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$v;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n1#1,1151:1\n943#1:1152\n946#1:1153\n949#1:1154\n943#1:1155\n949#1:1156\n946#1:1157\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent\n*L\n953#1:1152\n954#1:1153\n955#1:1154\n965#1:1155\n966#1:1156\n967#1:1157\n*E\n"})
    public static final class v extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final v f20195c = new v();

        private v() {
            super(0, 3, 1, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p0 p0Var = (p0) eVar.a(t.a(0));
            x1 x1Var = (x1) eVar.a(t.a(2));
            ((p008n1.y) eVar.a(t.a(1))).o(x1Var, p008n1.w.A(p0Var, x1Var, slotWriter, null), dVar);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$w;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n*L\n1#1,1151:1\n174#1:1152\n174#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$Remember\n*L\n178#1:1152\n188#1:1153\n*E\n"})
    public static final class w extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final w f20196c = new w();

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p3Var.f((r3) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$x;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RememberPausingScope\n*L\n1#1,1151:1\n194#1:1152\n194#1:1153\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RememberPausingScope\n*L\n198#1:1152\n208#1:1153\n*E\n"})
    public static final class x extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final x f20197c = new x();

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i6 = 1;
            super(0, i6, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p3Var.g((a3) eVar.a(t.a(0)));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$y;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class y extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final y f20198c = new y();

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i6 = 0;
            super(i6, i6, 3, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            p008n1.w.S(slotWriter, p3Var);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo1/d$z;", "Lo1/d;", "<init>", "()V", "Lo1/e;", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "", "a", "(Lo1/e;Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n*L\n1#1,1151:1\n570#1:1152\n573#1:1153\n570#1,4:1154\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/changelist/Operation$RemoveNode\n*L\n577#1:1152\n578#1:1153\n588#1:1154,4\n*E\n"})
    public static final class z extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final z f20199c = new z();

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i6 = 2;
            super(i6, 0, i6, null);
        }

        @Override // o1.d
        protected void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) {
            dVar.b(eVar.getInt(0), eVar.getInt(1));
        }
    }

    public /* synthetic */ d(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7);
    }

    protected abstract void a(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar);

    public final void b(@NotNull o1.e eVar, @NotNull p008n1.d<?> dVar, @NotNull SlotWriter slotWriter, @NotNull p3 p3Var, @Nullable o1.f fVar) throws Throwable {
        p008n1.b bVarC = c(eVar, slotWriter);
        try {
            a(eVar, dVar, slotWriter, p3Var, fVar);
        } catch (Throwable th) {
            throw o1.h.f(th, fVar, slotWriter, bVarC);
        }
    }

    @Nullable
    protected p008n1.b c(@NotNull o1.e eVar, @NotNull SlotWriter slotWriter) {
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getInts() {
        return this.ints;
    }

    @NotNull
    public final String e() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getObjects() {
        return this.objects;
    }

    @NotNull
    public String toString() {
        return e();
    }

    private d(int i6, int i7) {
        this.ints = i6;
        this.objects = i7;
    }

    public /* synthetic */ d(int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? 0 : i7, null);
    }
}
