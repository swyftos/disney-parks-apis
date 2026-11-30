package p005g1;

import androidx.compose.runtime.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.h3;
import p008k1.m1;
import p008k1.o1;
import u1.c0;
import u1.d0;
import u1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0012\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR$\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0016R$\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u001d\u0010\u0016¨\u0006%"}, d2 = {"Lg1/xg;", "Lg1/ug;", "", "initialHour", "initialMinute", "", "is24Hour", "<init>", "(IIZ)V", "a", "Z", "g", "()Z", "set24hour", "(Z)V", "is24hour", "Lg1/tg;", "<set-?>", "b", "Lk1/o1;", "c", "()I", "(I)V", "selection", "Lk1/m1;", "Lk1/m1;", "getHourState", "()Lk1/m1;", "hourState", "d", "getMinuteState", "minuteState", "value", "f", "e", "minute", "hour", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2144:1\n1#2:2145\n85#3:2146\n117#3,2:2147\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n*L\n696#1:2146\n696#1:2147,2\n*E\n"})
final class xg implements ug {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean is24hour;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1 selection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m1 hourState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m1 minuteState;

    /* JADX INFO: renamed from: g1.xg$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lg1/xg$a;", "", "<init>", "()V", "Lu1/z;", "Lg1/xg;", "c", "()Lu1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(d0 d0Var, xg xgVar) {
            return CollectionsKt.listOf(new Object[]{Integer.valueOf(xgVar.a()), Integer.valueOf(xgVar.f()), Boolean.valueOf(xgVar.getIs24hour())});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final xg e(List list) {
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj2).intValue();
            Object obj3 = list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new xg(iIntValue, iIntValue2, ((Boolean) obj3).booleanValue());
        }

        public final z<xg, ?> c() {
            return c0.e(new Function2() { // from class: g1.vg
                public final Object invoke(Object obj, Object obj2) {
                    return xg.Companion.d((d0) obj, (xg) obj2);
                }
            }, new Function1() { // from class: g1.wg
                public final Object invoke(Object obj) {
                    return xg.Companion.e((List) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public xg(int i6, int i7, boolean z6) {
        if (i6 < 0 || i6 >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i7 < 0 || i7 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.is24hour = z6;
        this.selection = k0.d(tg.c(tg.INSTANCE.a()), null, 2, null);
        this.hourState = h3.a(i6);
        this.minuteState = h3.a(i7);
    }

    @Override // p005g1.ug
    public int a() {
        return this.hourState.c();
    }

    @Override // p005g1.ug
    public void b(int i6) {
        this.selection.setValue(tg.c(i6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p005g1.ug
    public int c() {
        return ((tg) this.selection.getValue()).getValue();
    }

    @Override // p005g1.ug
    public void d(int i6) {
        this.hourState.g(i6);
    }

    @Override // p005g1.ug
    public void e(int i6) {
        this.minuteState.g(i6);
    }

    @Override // p005g1.ug
    public int f() {
        return this.minuteState.c();
    }

    @Override // p005g1.ug
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIs24hour() {
        return this.is24hour;
    }
}
