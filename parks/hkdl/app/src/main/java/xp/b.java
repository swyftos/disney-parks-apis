package xp;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lxp/b;", "", "<init>", "()V", "b", "c", "a", "f", "d", "e", "Lxp/b$a;", "Lxp/b$b;", "Lxp/b$c;", "Lxp/b$d;", "Lxp/b$e;", "Lxp/b$f;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxp/b$a;", "Lxp/b;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: xp.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxp/b$b;", "Lxp/b;", "Lxp/a;", "modelWrapper", "<init>", "(Lxp/a;)V", "Lxp/a;", "a", "()Lxp/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0148b extends b {
        private final xp.a modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0148b(xp.a aVar) {
            super(null);
            Intrinsics.checkNotNullParameter(aVar, "modelWrapper");
            this.modelWrapper = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final xp.a getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lxp/b$c;", "Lxp/b;", "", "subtitle", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends b {
        public final String a() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxp/b$d;", "Lxp/b;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "a", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends b {
        private final CheckInNameFloatLabelTextField.b nameType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CheckInNameFloatLabelTextField.b bVar) {
            super(null);
            Intrinsics.checkNotNullParameter(bVar, "nameType");
            this.nameType = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CheckInNameFloatLabelTextField.b getNameType() {
            return this.nameType;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lxp/b$e;", "Lxp/b;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "a", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends b {
        private final CheckInNameFloatLabelTextField.b nameType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(CheckInNameFloatLabelTextField.b bVar) {
            super(null);
            Intrinsics.checkNotNullParameter(bVar, "nameType");
            this.nameType = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CheckInNameFloatLabelTextField.b getNameType() {
            return this.nameType;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lxp/b$f;", "Lxp/b;", "", "subtitle", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends b {
        public final String a() {
            throw null;
        }
    }

    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private b() {
    }
}
