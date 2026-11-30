package u2;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import w2.u1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lu2/t;", "Lw2/u1;", "Lu2/u;", "Landroidx/compose/ui/Modifier$c;", "", "layoutId", "<init>", "(Ljava/lang/Object;)V", "Lu3/d;", "parentData", "e", "(Lu3/d;Ljava/lang/Object;)Ljava/lang/Object;", "value", "a", "Ljava/lang/Object;", "C1", "()Ljava/lang/Object;", "M2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t extends Modifier.c implements u1, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Object layoutId;

    public t(Object obj) {
        this.layoutId = obj;
    }

    @Override // u2.u
    /* JADX INFO: renamed from: C1, reason: from getter */
    public Object getLayoutId() {
        return this.layoutId;
    }

    public void M2(Object obj) {
        this.layoutId = obj;
    }

    @Override // w2.u1
    public Object e(u3.d dVar, Object obj) {
        return this;
    }
}
