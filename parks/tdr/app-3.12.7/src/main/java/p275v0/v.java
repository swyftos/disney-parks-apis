package p275v0;

import Ca.i;
import Ka.p;
import Xa.InterfaceC2082x;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: Message.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lv0/v;", "T", "", "<init>", "()V", "a", "Lv0/v$a;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public abstract class v<T> {

    /* JADX INFO: compiled from: Message.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002BQ\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR3\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lv0/v$a;", "T", "Lv0/v;", "Lkotlin/Function2;", "LCa/e;", "", "transform", "LXa/x;", "ack", "Lv0/C;", "lastState", "LCa/i;", "callerContext", "<init>", "(LKa/p;LXa/x;Lv0/C;LCa/i;)V", "a", "LKa/p;", "d", "()LKa/p;", "b", "LXa/x;", "()LXa/x;", "c", "Lv0/C;", "()Lv0/C;", "LCa/i;", "()LCa/i;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a<T> extends v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p<T, Ca.e<? super T>, Object> transform;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2082x<T> ack;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final C<T> lastState;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final i callerContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super T, ? super Ca.e<? super T>, ? extends Object> transform, InterfaceC2082x<T> ack, C<T> c10, i callerContext) {
            super(null);
            C4448t.f(transform, "transform");
            C4448t.f(ack, "ack");
            C4448t.f(callerContext, "callerContext");
            this.transform = transform;
            this.ack = ack;
            this.lastState = c10;
            this.callerContext = callerContext;
        }

        public final InterfaceC2082x<T> a() {
            return this.ack;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final i getCallerContext() {
            return this.callerContext;
        }

        public C<T> c() {
            return this.lastState;
        }

        public final p<T, Ca.e<? super T>, Object> d() {
            return this.transform;
        }
    }

    public /* synthetic */ v(C4440k c4440k) {
        this();
    }

    private v() {
    }
}
