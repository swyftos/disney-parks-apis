package com.disney.wdpro.fnb.commons.compose.ui.components.tabs;

import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/k;", "Landroidx/compose/ui/graphics/x1;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/k$a;", "roundedCornerDirection", "Lh2/a;", "cornerRadius", "<init>", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/k$a;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/k$a;", "J", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwoRoundedCornersShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoRoundedCornersShape.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/TwoRoundedCornersShape\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,62:1\n33#2:63\n53#3,3:64\n53#3,3:68\n60#3:72\n70#3:75\n53#3,3:77\n53#3,3:81\n60#3:85\n70#3:88\n53#3,3:90\n30#4:67\n30#4:80\n57#5:71\n61#5:74\n57#5:84\n61#5:87\n22#6:73\n22#6:86\n33#7:76\n33#7:89\n*S KotlinDebug\n*F\n+ 1 TwoRoundedCornersShape.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/tabs/TwoRoundedCornersShape\n*L\n21#1:63\n21#1:64,3\n36#1:68,3\n37#1:72\n37#1:75\n37#1:77,3\n46#1:81,3\n47#1:85\n47#1:88\n47#1:90,3\n36#1:67\n46#1:80\n37#1:71\n37#1:74\n47#1:84\n47#1:87\n37#1:73\n47#1:86\n37#1:76\n47#1:89\n*E\n"})
public final class k implements x1 {
    public static final int $stable = 0;
    private final long cornerRadius;

    @NotNull
    private final a roundedCornerDirection;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/k$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        LEFT,
        RIGHT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ k(a aVar, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public g1 a(long size, @NotNull t layoutDirection, @NotNull x3.d density) throws NoWhenBranchMatchedException {
        h2.i iVarD;
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        long j = this.cornerRadius;
        k1 k1VarA = s.a();
        int i = b.$EnumSwitchMapping$0[this.roundedCornerDirection.ordinal()];
        if (i == 1) {
            long jE = h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            float fIntBitsToFloat = Float.intBitsToFloat((int) (size >> 32));
            iVarD = h2.j.d(h2.h.c(jE, h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (size & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32))), j, 0L, 0L, j, 12, (Object) null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            long jE2 = h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (size >> 32));
            iVarD = h2.j.d(h2.h.c(jE2, h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (size & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32))), 0L, j, j, 0L, 18, (Object) null);
        }
        k1.r(k1VarA, iVarD, (k1.b) null, 2, (Object) null);
        return new g1.a(k1VarA);
    }

    private k(a aVar, long j) {
        Intrinsics.checkNotNullParameter(aVar, "roundedCornerDirection");
        this.roundedCornerDirection = aVar;
        this.cornerRadius = j;
    }

    public /* synthetic */ k(a aVar, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? a.LEFT : aVar, (i & 2) != 0 ? h2.a.b((((long) Float.floatToRawIntBits(100.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(100.0f)))) : j, null);
    }
}
