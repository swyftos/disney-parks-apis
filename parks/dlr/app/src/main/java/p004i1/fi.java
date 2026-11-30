package p004i1;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.b2;
import p008n1.e4;
import p008n1.q4;
import p008n1.z1;
import x1.c0;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0012\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR$\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0016R$\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u001d\u0010\u0016¨\u0006%"}, d2 = {"Li1/fi;", "Li1/ci;", "", "initialHour", "initialMinute", "", "is24Hour", "<init>", "(IIZ)V", "a", "Z", "g", "()Z", "set24hour", "(Z)V", "is24hour", "Li1/bi;", "<set-?>", "b", "Ln1/b2;", "c", "()I", "(I)V", "selection", "Ln1/z1;", "Ln1/z1;", "getHourState", "()Ln1/z1;", "hourState", "d", "getMinuteState", "minuteState", "value", "f", "e", "minute", "hour", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2144:1\n1#2:2145\n85#3:2146\n117#3,2:2147\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n*L\n696#1:2146\n696#1:2147,2\n*E\n"})
final class fi implements ci {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean is24hour;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 selection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 hourState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 minuteState;

    /* JADX INFO: renamed from: i1.fi$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Li1/fi$a;", "", "<init>", "()V", "Lx1/z;", "Li1/fi;", "c", "()Lx1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(d0 d0Var, fi fiVar) {
            return CollectionsKt.listOf(new Object[]{Integer.valueOf(fiVar.a()), Integer.valueOf(fiVar.f()), Boolean.valueOf(fiVar.getIs24hour())});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fi e(List list) {
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj2).intValue();
            Object obj3 = list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new fi(iIntValue, iIntValue2, ((Boolean) obj3).booleanValue());
        }

        @NotNull
        public final z<fi, ?> c() {
            return c0.e(new Function2() { // from class: i1.di
                public final Object invoke(Object obj, Object obj2) {
                    return fi.Companion.d((d0) obj, (fi) obj2);
                }
            }, new Function1() { // from class: i1.ei
                public final Object invoke(Object obj) {
                    return fi.Companion.e((List) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public fi(int i6, int i7, boolean z5) {
        if (i6 < 0 || i6 >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i7 < 0 || i7 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.is24hour = z5;
        this.selection = q4.d(bi.c(bi.INSTANCE.a()), null, 2, null);
        this.hourState = e4.a(i6);
        this.minuteState = e4.a(i7);
    }

    @Override // p004i1.ci
    public int a() {
        return this.hourState.c();
    }

    @Override // p004i1.ci
    public void b(int i6) {
        this.selection.setValue(bi.c(i6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p004i1.ci
    public int c() {
        return ((bi) this.selection.getValue()).getValue();
    }

    @Override // p004i1.ci
    public void d(int i6) {
        this.hourState.f(i6);
    }

    @Override // p004i1.ci
    public void e(int i6) {
        this.minuteState.f(i6);
    }

    @Override // p004i1.ci
    public int f() {
        return this.minuteState.c();
    }

    @Override // p004i1.ci
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getIs24hour() {
        return this.is24hour;
    }
}
