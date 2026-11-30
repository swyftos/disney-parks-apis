package wd;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vd.g;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lwd/d;", "", "<init>", "()V", "Lvd/g$b;", "horizontalAlignment", "", "offsetPercent", "Lx3/h;", "screenWidthDp", "a", "(Lvd/g$b;IF)F", "verticalAlignment", "screenHeightDp", "b", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageOffsetMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageOffsetMapper.kt\ncom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,82:1\n174#2:83\n154#2:85\n154#2:86\n174#2:87\n154#2:89\n154#2:90\n64#3:84\n64#3:88\n*S KotlinDebug\n*F\n+ 1 MessageOffsetMapper.kt\ncom/adobe/marketing/mobile/services/ui/message/mapping/MessageOffsetMapper\n*L\n43#1:83\n48#1:85\n49#1:86\n72#1:87\n77#1:89\n78#1:90\n47#1:84\n76#1:88\n*E\n"})
public final class d {

    @NotNull
    public static final d a = new d();

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.b.values().length];
            try {
                iArr[g.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g.b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    private d() {
    }

    public final float a(@NotNull g.b horizontalAlignment, int offsetPercent, float screenWidthDp) {
        Intrinsics.checkNotNullParameter(horizontalAlignment, "horizontalAlignment");
        float fH = h.h((offsetPercent * screenWidthDp) / 100);
        int i = a.a[horizontalAlignment.ordinal()];
        if (i == 1) {
            return fH;
        }
        if (i != 2) {
            return i != 3 ? h.h(0) : h.h(0);
        }
        return h.h(-fH);
    }

    public final float b(@NotNull g.b verticalAlignment, int offsetPercent, float screenHeightDp) {
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        float fH = h.h((offsetPercent * screenHeightDp) / 100);
        int i = a.a[verticalAlignment.ordinal()];
        if (i == 3) {
            return h.h(0);
        }
        if (i != 4) {
            return i != 5 ? h.h(0) : h.h(-fH);
        }
        return fH;
    }
}
