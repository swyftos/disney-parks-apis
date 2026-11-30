package p004i1;

import a0.h0;
import a0.k;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p010z.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0085\u0001\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001f\u0010\u001eJ\u001a\u0010!\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b4\u0010(R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b:\u0010(¨\u0006;"}, d2 = {"Li1/i1;", "", "Landroidx/compose/ui/graphics/i0;", "checkedCheckmarkColor", "uncheckedCheckmarkColor", "checkedBoxColor", "uncheckedBoxColor", "disabledCheckedBoxColor", "disabledUncheckedBoxColor", "disabledIndeterminateBoxColor", "checkedBorderColor", "uncheckedBorderColor", "disabledBorderColor", "disabledUncheckedBorderColor", "disabledIndeterminateBorderColor", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Li3/a;", "state", "La0/k;", "d", "(Li3/a;Ln1/m;I)La0/k;", "e", "(JJJJJJJJJJJJ)Li1/i1;", "Ln1/v4;", "c", "(Li3/a;Ln1/m;I)Ln1/v4;", "", "enabled", "b", "(ZLi3/a;Ln1/m;I)Ln1/v4;", "a", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getCheckedCheckmarkColor-0d7_KjU", "()J", "getUncheckedCheckmarkColor-0d7_KjU", "getCheckedBoxColor-0d7_KjU", "getUncheckedBoxColor-0d7_KjU", "getDisabledCheckedBoxColor-0d7_KjU", "f", "getDisabledUncheckedBoxColor-0d7_KjU", "g", "getDisabledIndeterminateBoxColor-0d7_KjU", "h", "getCheckedBorderColor-0d7_KjU", "i", "getUncheckedBorderColor-0d7_KjU", "j", "getDisabledBorderColor-0d7_KjU", "k", "getDisabledUncheckedBorderColor-0d7_KjU", "l", "getDisabledIndeterminateBorderColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,739:1\n646#2:740\n635#2:741\n646#2:742\n635#2:743\n646#2:744\n635#2:745\n646#2:746\n635#2:747\n646#2:748\n635#2:749\n646#2:750\n635#2:751\n646#2:752\n635#2:753\n646#2:754\n635#2:755\n646#2:756\n635#2:757\n646#2:758\n635#2:759\n646#2:760\n635#2:761\n646#2:762\n635#2:763\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxColors\n*L\n587#1:740\n587#1:741\n588#1:742\n588#1:743\n589#1:744\n589#1:745\n590#1:746\n590#1:747\n591#1:748\n591#1:749\n592#1:750\n592#1:751\n593#1:752\n593#1:753\n594#1:754\n594#1:755\n595#1:756\n595#1:757\n596#1:758\n596#1:759\n597#1:760\n597#1:761\n598#1:762\n598#1:763\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long checkedCheckmarkColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long uncheckedCheckmarkColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long checkedBoxColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long uncheckedBoxColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long disabledCheckedBoxColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long disabledUncheckedBoxColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long disabledIndeterminateBoxColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long checkedBorderColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long uncheckedBorderColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long disabledBorderColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long disabledUncheckedBorderColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long disabledIndeterminateBorderColor;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13740a;

        static {
            int[] iArr = new int[i3.a.values().length];
            try {
                iArr[i3.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i3.a.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i3.a.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13740a = iArr;
        }
    }

    public /* synthetic */ i1(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17);
    }

    private final k<i0> d(i3.a aVar, m mVar, int i6) {
        h0 h0VarB;
        if (w.P()) {
            w.Y(-1075456245, i6, -1, "androidx.compose.material3.CheckboxColors.colorAnimationSpecForState (Checkbox.kt:684)");
        }
        if (aVar == i3.a.Off) {
            mVar.s(1539262271);
            h0VarB = s9.b(b0.FastEffects, mVar, 6);
            mVar.q();
        } else {
            mVar.s(1539355581);
            h0VarB = s9.b(b0.DefaultEffects, mVar, 6);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return h0VarB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final v4<i0> a(boolean z5, @NotNull i3.a aVar, @Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        long j6;
        v4<i0> v4VarO;
        if (w.P()) {
            w.Y(1009643462, i6, -1, "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:657)");
        }
        if (z5) {
            int i7 = a.f13740a[aVar.ordinal()];
            if (i7 == 1 || i7 == 2) {
                j6 = this.checkedBorderColor;
            } else {
                if (i7 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j6 = this.uncheckedBorderColor;
            }
        } else {
            int i8 = a.f13740a[aVar.ordinal()];
            if (i8 == 1) {
                j6 = this.disabledBorderColor;
            } else if (i8 == 2) {
                j6 = this.disabledIndeterminateBorderColor;
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j6 = this.disabledUncheckedBorderColor;
            }
        }
        long j7 = j6;
        if (z5) {
            mVar.s(633231558);
            v4VarO = t.b(j7, d(aVar, mVar, (i6 >> 3) & 126), null, null, mVar, 0, 12);
            mVar.q();
        } else {
            mVar.s(633321768);
            v4VarO = j4.o(i0.m(j7), mVar, 0);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return v4VarO;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final v4<i0> b(boolean z5, @NotNull i3.a aVar, @Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        long j6;
        v4<i0> v4VarO;
        if (w.P()) {
            w.Y(360729865, i6, -1, "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:625)");
        }
        if (z5) {
            int i7 = a.f13740a[aVar.ordinal()];
            if (i7 == 1 || i7 == 2) {
                j6 = this.checkedBoxColor;
            } else {
                if (i7 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j6 = this.uncheckedBoxColor;
            }
        } else {
            int i8 = a.f13740a[aVar.ordinal()];
            if (i8 == 1) {
                j6 = this.disabledCheckedBoxColor;
            } else if (i8 == 2) {
                j6 = this.disabledIndeterminateBoxColor;
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j6 = this.disabledUncheckedBoxColor;
            }
        }
        long j7 = j6;
        if (z5) {
            mVar.s(496051715);
            v4VarO = t.b(j7, d(aVar, mVar, (i6 >> 3) & 126), null, null, mVar, 0, 12);
            mVar.q();
        } else {
            mVar.s(496141925);
            v4VarO = j4.o(i0.m(j7), mVar, 0);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return v4VarO;
    }

    @NotNull
    public final v4<i0> c(@NotNull i3.a aVar, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-507585681, i6, -1, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:606)");
        }
        v4<i0> v4VarB = t.b(aVar == i3.a.Off ? this.uncheckedCheckmarkColor : this.checkedCheckmarkColor, d(aVar, mVar, i6 & 126), null, null, mVar, 0, 12);
        if (w.P()) {
            w.X();
        }
        return v4VarB;
    }

    @NotNull
    public final i1 e(long checkedCheckmarkColor, long uncheckedCheckmarkColor, long checkedBoxColor, long uncheckedBoxColor, long disabledCheckedBoxColor, long disabledUncheckedBoxColor, long disabledIndeterminateBoxColor, long checkedBorderColor, long uncheckedBorderColor, long disabledBorderColor, long disabledUncheckedBorderColor, long disabledIndeterminateBorderColor) {
        return new i1(checkedCheckmarkColor != 16 ? checkedCheckmarkColor : this.checkedCheckmarkColor, uncheckedCheckmarkColor != 16 ? uncheckedCheckmarkColor : this.uncheckedCheckmarkColor, checkedBoxColor != 16 ? checkedBoxColor : this.checkedBoxColor, uncheckedBoxColor != 16 ? uncheckedBoxColor : this.uncheckedBoxColor, disabledCheckedBoxColor != 16 ? disabledCheckedBoxColor : this.disabledCheckedBoxColor, disabledUncheckedBoxColor != 16 ? disabledUncheckedBoxColor : this.disabledUncheckedBoxColor, disabledIndeterminateBoxColor != 16 ? disabledIndeterminateBoxColor : this.disabledIndeterminateBoxColor, checkedBorderColor != 16 ? checkedBorderColor : this.checkedBorderColor, uncheckedBorderColor != 16 ? uncheckedBorderColor : this.uncheckedBorderColor, disabledBorderColor != 16 ? disabledBorderColor : this.disabledBorderColor, disabledUncheckedBorderColor != 16 ? disabledUncheckedBorderColor : this.disabledUncheckedBorderColor, disabledIndeterminateBorderColor != 16 ? disabledIndeterminateBorderColor : this.disabledIndeterminateBorderColor, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) other;
        return i0.s(this.checkedCheckmarkColor, i1Var.checkedCheckmarkColor) && i0.s(this.uncheckedCheckmarkColor, i1Var.uncheckedCheckmarkColor) && i0.s(this.checkedBoxColor, i1Var.checkedBoxColor) && i0.s(this.uncheckedBoxColor, i1Var.uncheckedBoxColor) && i0.s(this.disabledCheckedBoxColor, i1Var.disabledCheckedBoxColor) && i0.s(this.disabledUncheckedBoxColor, i1Var.disabledUncheckedBoxColor) && i0.s(this.disabledIndeterminateBoxColor, i1Var.disabledIndeterminateBoxColor) && i0.s(this.checkedBorderColor, i1Var.checkedBorderColor) && i0.s(this.uncheckedBorderColor, i1Var.uncheckedBorderColor) && i0.s(this.disabledBorderColor, i1Var.disabledBorderColor) && i0.s(this.disabledUncheckedBorderColor, i1Var.disabledUncheckedBorderColor) && i0.s(this.disabledIndeterminateBorderColor, i1Var.disabledIndeterminateBorderColor);
    }

    public int hashCode() {
        return (((((((((((((((((((((i0.y(this.checkedCheckmarkColor) * 31) + i0.y(this.uncheckedCheckmarkColor)) * 31) + i0.y(this.checkedBoxColor)) * 31) + i0.y(this.uncheckedBoxColor)) * 31) + i0.y(this.disabledCheckedBoxColor)) * 31) + i0.y(this.disabledUncheckedBoxColor)) * 31) + i0.y(this.disabledIndeterminateBoxColor)) * 31) + i0.y(this.checkedBorderColor)) * 31) + i0.y(this.uncheckedBorderColor)) * 31) + i0.y(this.disabledBorderColor)) * 31) + i0.y(this.disabledUncheckedBorderColor)) * 31) + i0.y(this.disabledIndeterminateBorderColor);
    }

    private i1(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.checkedCheckmarkColor = j6;
        this.uncheckedCheckmarkColor = j7;
        this.checkedBoxColor = j8;
        this.uncheckedBoxColor = j9;
        this.disabledCheckedBoxColor = j10;
        this.disabledUncheckedBoxColor = j11;
        this.disabledIndeterminateBoxColor = j12;
        this.checkedBorderColor = j13;
        this.uncheckedBorderColor = j14;
        this.disabledBorderColor = j15;
        this.disabledUncheckedBorderColor = j16;
        this.disabledIndeterminateBorderColor = j17;
    }
}
