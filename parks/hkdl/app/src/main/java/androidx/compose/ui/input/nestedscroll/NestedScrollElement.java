package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p2.b;
import p2.c;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Lw2/z0;", "Lp2/c;", "Lp2/a;", "connection", "Lp2/b;", "dispatcher", "<init>", "(Lp2/a;Lp2/b;)V", "p", "()Lp2/c;", "node", "", "s", "(Lp2/c;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "e", "Lp2/a;", "getConnection", "()Lp2/a;", "f", "Lp2/b;", "getDispatcher", "()Lp2/b;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NestedScrollElement extends z0<c> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p2.a connection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b dispatcher;

    public NestedScrollElement(p2.a aVar, b bVar) {
        this.connection = aVar;
        this.dispatcher = bVar;
    }

    public boolean equals(Object other) {
        if (!(other instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) other;
        return Intrinsics.areEqual(nestedScrollElement.connection, this.connection) && Intrinsics.areEqual(nestedScrollElement.dispatcher, this.dispatcher);
    }

    public int hashCode() {
        int iHashCode = this.connection.hashCode() * 31;
        b bVar = this.dispatcher;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    @Override // w2.z0
    public void m(y1 y1Var) {
        y1Var.d("nestedScroll");
        y1Var.getProperties().a("connection", this.connection);
        y1Var.getProperties().a("dispatcher", this.dispatcher);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c i() {
        return new c(this.connection, this.dispatcher);
    }

    @Override // w2.z0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void o(c node) {
        node.T2(this.connection, this.dispatcher);
    }
}
