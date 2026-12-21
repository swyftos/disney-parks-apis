package p325yb;

import Eb.g;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lyb/b;", "", "LEb/g;", "name", "value", "<init>", "(LEb/g;LEb/g;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(LEb/g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "()LEb/g;", "b", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "LEb/g;", "c", "I", "hpackSize", "d", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f61015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f61016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f61017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f61018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f61019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f61020j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final g name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final g value;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int hpackSize;

    static {
        g.Companion companion = g.INSTANCE;
        f61015e = companion.c(":");
        f61016f = companion.c(":status");
        f61017g = companion.c(":method");
        f61018h = companion.c(":path");
        f61019i = companion.c(":scheme");
        f61020j = companion.c(":authority");
    }

    public b(g name, g value) {
        C4448t.f(name, "name");
        C4448t.f(value, "value");
        this.name = name;
        this.value = value;
        this.hpackSize = name.x() + 32 + value.x();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final g getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return C4448t.a(this.name, bVar.name) && C4448t.a(this.value, bVar.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return this.name.C() + ": " + this.value.C();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(String name, String value) {
        C4448t.f(name, "name");
        C4448t.f(value, "value");
        g.Companion companion = g.INSTANCE;
        this(companion.c(name), companion.c(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(g name, String value) {
        this(name, g.INSTANCE.c(value));
        C4448t.f(name, "name");
        C4448t.f(value, "value");
    }
}
