package p008n1;

import androidx.collection.i0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Ln1/t2;", "", "Landroidx/collection/i0;", "list", "b", "(Landroidx/collection/i0;)Landroidx/collection/i0;", "", "value", "", "a", "(Landroidx/collection/i0;I)V", "", "d", "(Landroidx/collection/i0;)Z", "e", "(Landroidx/collection/i0;)I", "f", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/PrioritySet\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 IntList.kt\nandroidx/collection/IntListKt\n*L\n1#1,4061:1\n366#2:4062\n65#2:4063\n65#2:4064\n363#2:4065\n366#2:4066\n65#2:4067\n366#2:4072\n65#2:4073\n65#2:4074\n65#2:4075\n65#2:4076\n4802#3,4:4068\n58#4,4:4077\n58#4,4:4081\n905#5:4085\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/PrioritySet\n*L\n3973#1:4062\n3973#1:4063\n3975#1:4064\n3990#1:4065\n3992#1:4066\n3998#1:4067\n4005#1:4072\n4008#1:4073\n4010#1:4074\n4011#1:4075\n4042#1:4076\n3998#1:4068,4\n4046#1:4077,4\n4047#1:4081,4\n3969#1:4085\n*E\n"})
public final class t2 {
    public static final void a(i0 i0Var, int i6) {
        if (i0Var._size == 0 || !(i0Var.e(0) == i6 || i0Var.e(i0Var._size - 1) == i6)) {
            int i7 = i0Var._size;
            i0Var.k(i6);
            while (i7 > 0) {
                int i8 = ((i7 + 1) >>> 1) - 1;
                int iE = i0Var.e(i8);
                if (i6 <= iE) {
                    break;
                }
                i0Var.r(i7, iE);
                i7 = i8;
            }
            i0Var.r(i7, i6);
        }
    }

    @NotNull
    public static i0 b(@NotNull i0 i0Var) {
        return i0Var;
    }

    public static /* synthetic */ i0 c(i0 i0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int i7 = 1;
        if ((i6 & 1) != 0) {
            i0Var = new i0(0, i7, null);
        }
        return b(i0Var);
    }

    public static final boolean d(i0 i0Var) {
        return i0Var._size != 0;
    }

    public static final int e(i0 i0Var) {
        return i0Var.d();
    }

    public static final int f(i0 i0Var) {
        int iE;
        int i6 = i0Var._size;
        int iE2 = i0Var.e(0);
        while (i0Var._size != 0 && i0Var.e(0) == iE2) {
            i0Var.r(0, i0Var.i());
            i0Var.p(i0Var._size - 1);
            int i7 = i0Var._size;
            int i8 = i7 >>> 1;
            int i9 = 0;
            while (i9 < i8) {
                int iE3 = i0Var.e(i9);
                int i10 = (i9 + 1) * 2;
                int i11 = i10 - 1;
                int iE4 = i0Var.e(i11);
                if (i10 < i7 && (iE = i0Var.e(i10)) > iE4) {
                    if (iE <= iE3) {
                        break;
                    }
                    i0Var.r(i9, iE);
                    i0Var.r(i10, iE3);
                    i9 = i10;
                } else {
                    if (iE4 <= iE3) {
                        break;
                    }
                    i0Var.r(i9, iE4);
                    i0Var.r(i11, iE3);
                    i9 = i11;
                }
            }
        }
        return iE2;
    }
}
