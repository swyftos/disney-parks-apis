package x1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p008k1.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\tJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%¨\u0006'"}, d2 = {"Lx1/a;", "", "<init>", "()V", "Lk1/t0;", "groupSourceInformation", "child", "", "a", "(Lk1/t0;Ljava/lang/Object;)V", "targetChild", "Lx1/c;", "b", "(Lk1/t0;Ljava/lang/Object;)Lx1/c;", "group", "g", "(Ljava/lang/Object;)Lk1/t0;", "", "e", "(Lk1/t0;)Z", "sourceInformation", "target", "c", "(Lk1/t0;Ljava/lang/Object;)Z", "", "i", "()Ljava/util/List;", "childData", "f", "Lk1/b;", "anchor", "h", "(Lk1/b;)Lk1/t0;", "", "d", "(Lk1/b;)I", "", "Ljava/util/List;", "_trace", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTraceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,311:1\n1#2:312\n34#3,5:313\n34#3,5:318\n*S KotlinDebug\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilder\n*L\n90#1:313,5\n162#1:318,5\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<ComposeStackTraceFrame> _trace = new ArrayList();

    private final void a(t0 groupSourceInformation, Object child) {
        ComposeStackTraceFrame composeStackTraceFrameB = b(groupSourceInformation, child);
        if (composeStackTraceFrameB != null) {
            this._trace.add(composeStackTraceFrameB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    private final ComposeStackTraceFrame b(t0 groupSourceInformation, Object targetChild) {
        ArrayList<Object> arrayListF;
        String sourceInformation = groupSourceInformation.getSourceInformation();
        x xVarE = sourceInformation != null ? y.e(sourceInformation) : null;
        if (xVarE == null) {
            return null;
        }
        if (targetChild == null) {
            return new ComposeStackTraceFrame(xVarE, null);
        }
        ArrayList<Object> arrayListF2 = groupSourceInformation.f();
        int i6 = 0;
        if (arrayListF2 != null) {
            int size = arrayListF2.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                Object obj = arrayListF2.get(i8);
                if (Intrinsics.areEqual(obj, targetChild)) {
                    break;
                }
                t0 t0VarG = g(obj);
                if (t0VarG != null && (t0VarG.getKey() == -127 || (t0VarG.getKey() == 0 && (obj instanceof p008k1.b) && d((p008k1.b) obj) == -127))) {
                    if ((t0VarG != null ? t0VarG.getSourceInformation() : null) == null) {
                        if (t0VarG != null && (arrayListF = t0VarG.f()) != null) {
                            int size2 = arrayListF.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                t0 t0VarG2 = g(arrayListF.get(i9));
                                if (t0VarG2 != null && e(t0VarG2)) {
                                    i7++;
                                }
                            }
                        }
                    } else if (t0VarG == null) {
                    }
                } else if (t0VarG == null && e(t0VarG)) {
                    i7++;
                }
            }
            i6 = i7;
        }
        return new ComposeStackTraceFrame(xVarE, Integer.valueOf(i6));
    }

    private final boolean c(t0 sourceInformation, Object target) {
        ArrayList<Object> arrayListF = sourceInformation.f();
        boolean z6 = false;
        if (arrayListF == null) {
            if (!sourceInformation.getClosed()) {
                a(sourceInformation, null);
                return true;
            }
            int dataStartOffset = sourceInformation.getDataStartOffset();
            int dataEndOffset = sourceInformation.getDataEndOffset();
            if (target instanceof Integer) {
                Number number = (Number) target;
                int iIntValue = number.intValue();
                if ((dataStartOffset <= iIntValue && iIntValue < dataEndOffset) || (dataStartOffset == dataEndOffset && dataStartOffset == number.intValue())) {
                    z6 = true;
                }
                if (z6) {
                    a(sourceInformation, null);
                }
            }
            return z6;
        }
        int size = arrayListF.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = arrayListF.get(i6);
            if (obj instanceof p008k1.b) {
                if (Intrinsics.areEqual(obj, target)) {
                    a(sourceInformation, obj);
                    return true;
                }
            } else {
                if (!(obj instanceof t0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj).toString());
                }
                if (c((t0) obj, target)) {
                    a(sourceInformation, obj);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean e(t0 t0Var) {
        String sourceInformation = t0Var.getSourceInformation();
        return sourceInformation != null && StringsKt.startsWith$default(sourceInformation, "C", false, 2, (Object) null);
    }

    private final t0 g(Object group) {
        if (group instanceof p008k1.b) {
            return h((p008k1.b) group);
        }
        if (group instanceof t0) {
            return (t0) group;
        }
        throw new IllegalStateException(("Unexpected child source info " + group).toString());
    }

    public abstract int d(p008k1.b anchor);

    public final void f(t0 sourceInformation, Object childData) {
        if (sourceInformation != null) {
            if (childData == null) {
                a(sourceInformation, null);
            } else {
                if (c(sourceInformation, childData) || sourceInformation.getClosed()) {
                    return;
                }
                a(sourceInformation, null);
            }
        }
    }

    public abstract t0 h(p008k1.b anchor);

    public final List<ComposeStackTraceFrame> i() {
        return this._trace;
    }
}
