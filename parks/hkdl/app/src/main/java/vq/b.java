package vq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lvq/b;", "", "<init>", "()V", "b", "e", "d", "a", "c", "Lvq/b$a;", "Lvq/b$b;", "Lvq/b$c;", "Lvq/b$d;", "Lvq/b$e;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvq/b$a;", "Lvq/b;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: vq.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lvq/b$b;", "Lvq/b;", "Lvq/a;", "modelWrapper", "<init>", "(Lvq/a;)V", "Lvq/a;", "a", "()Lvq/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0140b extends b {
        private final vq.a modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0140b(vq.a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "modelWrapper");
            this.modelWrapper = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final vq.a getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvq/b$c;", "Lvq/b;", "Lvq/a;", "modelWrapper", "Lvq/a;", "a", "()Lvq/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends b {
        public final vq.a a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvq/b$d;", "Lvq/b;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends b {
        public static final d INSTANCE = new d();

        private d() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lvq/b$e;", "Lvq/b;", "Lvq/a;", "notificationsModel", "<init>", "(Lvq/a;)V", "Lvq/a;", "a", "()Lvq/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends b {
        private final vq.a notificationsModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(vq.a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "notificationsModel");
            this.notificationsModel = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final vq.a getNotificationsModel() {
            return this.notificationsModel;
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
