package o1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotWriter;
import p008n1.p3;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J3\u0010\u0011\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001a\u001a\u00020\u00072\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0003J@\u0010#\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u001d\"\u0004\b\u0001\u0010\u001e2\u0006\u0010\u001f\u001a\u00028\u00002\u001d\u0010\"\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070 ¢\u0006\u0002\b!¢\u0006\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006)"}, d2 = {"Lo1/c;", "Lo1/j;", "<init>", "()V", "", "e", "()Z", "", "a", "Ln1/d;", "applier", "Ln1/d4;", "slots", "Ln1/p3;", "rememberManager", "Lo1/f;", "errorContext", "d", "(Ln1/d;Ln1/d4;Ln1/p3;Lo1/f;)V", "Lkotlin/Function0;", "", "factory", "", "insertIndex", "Ln1/b;", "groupAnchor", "b", "(Lkotlin/jvm/functions/Function0;ILn1/b;)V", "c", "V", "T", "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "f", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lo1/i;", "Lo1/i;", "operations", "pendingOperations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/changelist/Operation$InsertNodeFixup\n+ 5 Operations.kt\nandroidx/compose/runtime/changelist/Operations$WriteScope\n+ 6 Operation.kt\nandroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/changelist/Operation$UpdateNode\n*L\n1#1,96:1\n4788#2,4:97\n4788#2,4:138\n204#3,2:101\n360#3:114\n357#3:115\n207#3,2:118\n204#3,2:120\n360#3:132\n357#3:133\n207#3,2:136\n204#3,2:142\n207#3,2:146\n701#4:103\n704#4:104\n707#4:117\n371#5,9:105\n380#5:116\n371#5,9:123\n380#5:134\n744#6:122\n747#6:135\n544#7:144\n547#7:145\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/changelist/FixupList\n*L\n50#1:97,4\n76#1:138,4\n63#1:101,2\n65#1:114\n65#1:115\n63#1:118,2\n69#1:120,2\n70#1:132\n70#1:133\n69#1:136,2\n83#1:142,2\n83#1:146,2\n64#1:103\n65#1:104\n66#1:117\n65#1:105,9\n65#1:116\n70#1:123,9\n70#1:134\n70#1:122\n71#1:135\n84#1:144\n85#1:145\n*E\n"})
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i operations = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i pendingOperations = new i();

    public final void a() {
        this.pendingOperations.a();
        this.operations.a();
    }

    public final void b(@NotNull Function0<? extends Object> factory, int insertIndex, @NotNull p008n1.b groupAnchor) {
        i iVar = this.operations;
        d.o oVar = d.o.f20189c;
        iVar.j(oVar);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), factory);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = insertIndex;
        i.b.b(iVarA, d.t.a(1), groupAnchor);
        iVar.c(oVar);
        i iVar2 = this.pendingOperations;
        d.u uVar = d.u.f20194c;
        iVar2.j(uVar);
        i iVarA2 = i.b.a(iVar2);
        iVarA2.intArgs[iVarA2.intArgsSize - iVarA2.opCodes[iVarA2.opCodesSize - 1].getInts()] = insertIndex;
        i.b.b(iVarA2, d.t.a(0), groupAnchor);
        iVar2.c(uVar);
    }

    public final void c() {
        if (!this.pendingOperations.g()) {
            w.v("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.pendingOperations.h(this.operations);
    }

    public final void d(@NotNull p008n1.d<?> applier, @NotNull SlotWriter slots, @NotNull p3 rememberManager, @Nullable f errorContext) {
        if (!this.pendingOperations.f()) {
            w.v("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.operations.d(applier, slots, rememberManager, errorContext);
    }

    public final boolean e() {
        return this.operations.f();
    }

    public final <V, T> void f(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        i iVar = this.operations;
        d.h0 h0Var = d.h0.f20179c;
        iVar.j(h0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), value);
        int iA = d.t.a(1);
        Intrinsics.checkNotNull(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.b(iVarA, iA, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2));
        iVar.c(h0Var);
    }
}
