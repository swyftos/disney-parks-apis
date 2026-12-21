package p182nb;

import Ea.a;
import Ea.b;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: WriteMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lnb/L;", "", "", "begin", "end", "<init>", "(Ljava/lang/String;ICC)V", "a", "C", "b", "c", "d", "e", "f", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum L {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ a f49136h = b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final char begin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final char end;

    L(char c10, char c11) {
        this.begin = c10;
        this.end = c11;
    }

    public static a<L> b() {
        return f49136h;
    }
}
