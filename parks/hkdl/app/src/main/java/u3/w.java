package u3;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u001b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d\"\u001e\u0010\u001a\u001a\u00020\u0004*\u00020\u001f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\"\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"", "value", "Lu3/x;", "type", "Lu3/v;", "a", "(FJ)J", "", "unitType", "v", "h", "(JF)J", "", "b", "(J)V", "c", "(JJ)V", "start", "stop", "fraction", "g", "(JJF)J", "e", "(F)J", "getSp$annotations", "(F)V", "sp", "", "d", "(D)J", "(D)V", "", "f", "(I)J", "(I)V", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,371:1\n252#1:372\n247#1,6:373\n252#1:379\n252#1:384\n252#1:393\n38#2,4:380\n38#2,4:385\n38#2,4:389\n38#2,4:394\n38#2,4:398\n*S KotlinDebug\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n247#1:372\n258#1:373,6\n332#1:379\n337#1:384\n345#1:393\n332#1:380,4\n337#1:385,4\n340#1:389,4\n345#1:394,4\n348#1:398,4\n*E\n"})
public final class w {
    public static final long a(float f6, long j6) {
        return h(j6, f6);
    }

    @PublishedApi
    public static final void b(long j6) {
        if (v.f(j6) == 0) {
            m.a("Cannot perform operation for Unspecified type.");
        }
    }

    @PublishedApi
    public static final void c(long j6, long j7) {
        if (!((v.f(j6) == 0 || v.f(j7) == 0) ? false : true)) {
            m.a("Cannot perform operation for Unspecified type.");
        }
        if (x.g(v.g(j6), v.g(j7))) {
            return;
        }
        m.a("Cannot perform operation for " + ((Object) x.i(v.g(j6))) + " and " + ((Object) x.i(v.g(j7))));
    }

    public static final long d(double d7) {
        return h(4294967296L, (float) d7);
    }

    public static final long e(float f6) {
        return h(4294967296L, f6);
    }

    public static final long f(int i6) {
        return h(4294967296L, i6);
    }

    public static final long g(long j6, long j7, float f6) {
        c(j6, j7);
        return h(v.f(j6), w3.c.b(v.h(j6), v.h(j7), f6));
    }

    @PublishedApi
    public static final long h(long j6, float f6) {
        return v.c(j6 | (((long) Float.floatToRawIntBits(f6)) & 4294967295L));
    }
}
