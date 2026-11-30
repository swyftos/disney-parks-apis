package dq;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Ldq/b;", "", "", "visible", "", "i", "(Z)V", "", "title", "updateTitle", "(Ljava/lang/String;)V", "show", "showTitle", "Ldq/b$a;", "navigationAction", "w", "(Ldq/b$a;)V", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX INFO: renamed from: dq.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ldq/b$a;", "", "", "navigationIcon", "Lkotlin/Function0;", "", "navigationIconListener", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "c", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeaderNavigationAction {
        private final int navigationIcon;
        private final Function0<Unit> navigationIconListener;

        /* JADX WARN: Illegal instructions before constructor call */
        public HeaderNavigationAction() {
            Function0 function0 = null;
            this(0, function0, 3, function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b() {
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNavigationIcon() {
            return this.navigationIcon;
        }

        public final Function0<Unit> d() {
            return this.navigationIconListener;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderNavigationAction)) {
                return false;
            }
            HeaderNavigationAction headerNavigationAction = (HeaderNavigationAction) other;
            return this.navigationIcon == headerNavigationAction.navigationIcon && Intrinsics.areEqual(this.navigationIconListener, headerNavigationAction.navigationIconListener);
        }

        public int hashCode() {
            return (Integer.hashCode(this.navigationIcon) * 31) + this.navigationIconListener.hashCode();
        }

        public String toString() {
            return "HeaderNavigationAction(navigationIcon=" + this.navigationIcon + ", navigationIconListener=" + this.navigationIconListener + ")";
        }

        public HeaderNavigationAction(int i, Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "navigationIconListener");
            this.navigationIcon = i;
            this.navigationIconListener = function0;
        }

        public /* synthetic */ HeaderNavigationAction(int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? new Function0() { // from class: dq.a
                public final Object invoke() {
                    return b.HeaderNavigationAction.b();
                }
            } : function0);
        }
    }

    void i(boolean visible);

    void showTitle(boolean show);

    void updateTitle(String title);

    void w(HeaderNavigationAction navigationAction);
}
