package com.coroutines.sse.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/inmobile/sse/models/Io;", "", "inputs", "", "", "outputs", "(Ljava/util/List;Ljava/util/List;)V", "getInputs", "()Ljava/util/List;", "getOutputs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Io {

    /* JADX INFO: renamed from: ѝ045Dѝѝѝѝѝ, reason: contains not printable characters */
    public static int f768045D = 1;

    /* JADX INFO: renamed from: Ѡ04600460Ѡ046004600460, reason: contains not printable characters */
    public static int f76904600460046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460046004600460, reason: contains not printable characters */
    public static int f77004600460046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ0460Ѡ046004600460, reason: contains not printable characters */
    public static int f7710460046004600460 = 24;

    @NotNull
    private final List<String> inputs;

    @NotNull
    private final List<String> outputs;

    public Io(@NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "inputs");
        Intrinsics.checkNotNullParameter(list2, "outputs");
        this.inputs = list;
        this.outputs = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Io copy$default(Io io2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f7710460046004600460;
            int i3 = f768045D;
            int i4 = i2 + i3;
            if (((i3 + i2) * i2) % f77004600460046004600460 != 0) {
                f7710460046004600460 = m124304600460046004600460();
                f76904600460046004600460 = m124304600460046004600460();
            }
            if ((i4 * i2) % f77004600460046004600460 != f76904600460046004600460) {
                f7710460046004600460 = m124304600460046004600460();
                f76904600460046004600460 = m124304600460046004600460();
            }
            list = io2.inputs;
        }
        if ((i & 2) != 0) {
            list2 = io2.outputs;
        }
        return io2.copy(list, list2);
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝѝѝѝ, reason: contains not printable characters */
    public static int m1241045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝѝ045Dѝѝѝѝ, reason: contains not printable characters */
    public static int m1242045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѠѠ04600460046004600460, reason: contains not printable characters */
    public static int m124304600460046004600460() {
        return 13;
    }

    /* JADX INFO: renamed from: ѠѠѠ0460046004600460, reason: contains not printable characters */
    public static int m12440460046004600460() {
        return 1;
    }

    @NotNull
    public final List<String> component1() {
        int i = f7710460046004600460;
        int i2 = f768045D;
        int i3 = (i + i2) * i;
        int i4 = f77004600460046004600460;
        if (i3 % i4 != f76904600460046004600460) {
            f7710460046004600460 = 83;
            f76904600460046004600460 = 67;
            if ((83 * (i2 + 83)) % i4 != 0) {
                f7710460046004600460 = m124304600460046004600460();
                f76904600460046004600460 = 26;
            }
        }
        return this.inputs;
    }

    @NotNull
    public final List<String> component2() {
        List<String> list = this.outputs;
        int i = f7710460046004600460;
        if (((f768045D + i) * i) % f77004600460046004600460 != f76904600460046004600460) {
            f7710460046004600460 = 28;
            f76904600460046004600460 = m124304600460046004600460();
        }
        return list;
    }

    @NotNull
    public final Io copy(@NotNull List<String> inputs, @NotNull List<String> outputs) {
        if (((f7710460046004600460 + m12440460046004600460()) * f7710460046004600460) % f77004600460046004600460 != m1242045D()) {
            f7710460046004600460 = m124304600460046004600460();
            f76904600460046004600460 = m124304600460046004600460();
        }
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        int i = f7710460046004600460;
        if ((i * (m12440460046004600460() + i)) % f77004600460046004600460 != 0) {
            f7710460046004600460 = 3;
            f76904600460046004600460 = 63;
        }
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        return new Io(inputs, outputs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Io)) {
            return false;
        }
        Io io2 = (Io) other;
        boolean zAreEqual = Intrinsics.areEqual(this.inputs, io2.inputs);
        int i = f7710460046004600460;
        if ((i * (f768045D + i)) % f77004600460046004600460 != 0) {
            f7710460046004600460 = m124304600460046004600460();
            f76904600460046004600460 = 56;
        }
        if (!zAreEqual) {
            return false;
        }
        int i2 = f7710460046004600460;
        if ((i2 * (f768045D + i2)) % f77004600460046004600460 != 0) {
            f7710460046004600460 = 5;
            f76904600460046004600460 = m124304600460046004600460();
        }
        return Intrinsics.areEqual(this.outputs, io2.outputs);
    }

    @NotNull
    public final List<String> getInputs() {
        if (((f7710460046004600460 + m12440460046004600460()) * f7710460046004600460) % f77004600460046004600460 != f76904600460046004600460) {
            f7710460046004600460 = 54;
            int iM124304600460046004600460 = m124304600460046004600460();
            f76904600460046004600460 = iM124304600460046004600460;
            int i = f7710460046004600460;
            if (((f768045D + i) * i) % f77004600460046004600460 != iM124304600460046004600460) {
                f7710460046004600460 = 78;
                f76904600460046004600460 = 10;
            }
        }
        return this.inputs;
    }

    @NotNull
    public final List<String> getOutputs() {
        return this.outputs;
    }

    public int hashCode() {
        int iHashCode = this.inputs.hashCode() * 31;
        int i = f7710460046004600460;
        if (((f768045D + i) * i) % m1241045D045D() != f76904600460046004600460) {
            f7710460046004600460 = 5;
            f76904600460046004600460 = m124304600460046004600460();
        }
        int iHashCode2 = this.outputs.hashCode();
        int i2 = f7710460046004600460;
        if ((i2 * (f768045D + i2)) % f77004600460046004600460 != 0) {
            f7710460046004600460 = m124304600460046004600460();
            f76904600460046004600460 = m124304600460046004600460();
        }
        return iHashCode + iHashCode2;
    }

    @NotNull
    public String toString() {
        String str = "Io(inputs=" + this.inputs + ", outputs=" + this.outputs + ")";
        int i = f7710460046004600460;
        if (((f768045D + i) * i) % f77004600460046004600460 != f76904600460046004600460) {
            f7710460046004600460 = m124304600460046004600460();
            f76904600460046004600460 = 35;
        }
        return str;
    }
}
